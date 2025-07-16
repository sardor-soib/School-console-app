package ua.foxminded.schoolconsoleapp.dao;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;
import ua.foxminded.schoolconsoleapp.TestcontainersConfiguration;
import ua.foxminded.schoolconsoleapp.dao.entity.GroupEntity;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
@ActiveProfiles("test")
@Transactional
@Sql(scripts = "/sql/create_tables.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_CLASS)
class JdbcGroupDaoTest {

    @Autowired
    private GroupDao groupDao;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private GroupEntity testGroup;

    @BeforeEach
    void setUp() {
        testGroup = new GroupEntity();
        testGroup.setName("TEST-01");
    }

    @Test
    @Sql("/sql/clear_tables.sql")
    void create_WithValidData_ShouldCreateNewGroup() throws DAOException {
        GroupEntity created = groupDao.create(testGroup);

        assertNotNull(created);
        assertTrue(created.getId() > 0);
        assertEquals(testGroup.getName(), created.getName());

        // Verify in database
        Optional<GroupEntity> fromDb = groupDao.getByID(created.getId());
        assertTrue(fromDb.isPresent());
        assertEquals(testGroup.getName(), fromDb.get().getName());
    }

    @Test
    @Sql("/sql/clear_tables.sql")
    void create_WithNullName_ShouldThrowDAOException() {
        testGroup.setName(null);
        assertThrows(DAOException.class, () -> groupDao.create(testGroup));
    }

    @Test
    @Sql("/sql/clear_tables.sql")
    void create_WithDuplicateName_ShouldThrowDAOException() throws DAOException {
        groupDao.create(testGroup);

        GroupEntity duplicate = new GroupEntity();
        duplicate.setName(testGroup.getName());

        assertThrows(DAOException.class, () -> groupDao.create(duplicate));
    }

    @Test
    @Sql({"/sql/clear_tables.sql", "/sql/sample_groups.sql"})
    void getByID_WithExistingId_ShouldReturnGroup() throws DAOException {
        Optional<GroupEntity> found = groupDao.getByID(1);

        assertTrue(found.isPresent());
        assertEquals("AA-01", found.get().getName());
    }

    @Test
    @Sql("/sql/clear_tables.sql")
    void getByID_WithNonexistentId_ShouldReturnEmpty() throws DAOException {
        Optional<GroupEntity> found = groupDao.getByID(999);
        assertFalse(found.isPresent());
    }

    @Test
    @Sql({"/sql/clear_tables.sql", "/sql/sample_groups.sql"})
    void findByName_WithExistingName_ShouldReturnGroups() throws DAOException {
        Optional<List<GroupEntity>> found = groupDao.findByName("AA-01");

        assertTrue(found.isPresent());
        assertFalse(found.get().isEmpty());
        assertEquals("AA-01", found.get().get(0).getName());
    }

    @Test
    @Sql("/sql/clear_tables.sql")
    void findByName_WithNonexistentName_ShouldReturnEmptyList() throws DAOException {
        Optional<List<GroupEntity>> found = groupDao.findByName("NONEXISTENT");
        assertTrue(found.isPresent());
        assertTrue(found.get().isEmpty());
    }

    @Test
    @Sql({"/sql/clear_tables.sql", "/sql/sample_groups.sql"})
    void getAll_WithExistingGroups_ShouldReturnAllGroups() throws DAOException {
        Optional<List<GroupEntity>> all = groupDao.getAll();

        assertTrue(all.isPresent());
        assertFalse(all.get().isEmpty());
    }

    @Test
    @Sql("/sql/clear_tables.sql")
    void getAll_WithNoGroups_ShouldReturnEmptyList() throws DAOException {
        Optional<List<GroupEntity>> all = groupDao.getAll();
        assertTrue(all.isPresent());
        assertTrue(all.get().isEmpty());
    }

    @Test
    @Sql({"/sql/clear_tables.sql", "/sql/sample_groups.sql"})
    void update_WithValidData_ShouldModifyExistingGroup() throws DAOException {
        GroupEntity toUpdate = new GroupEntity();
        toUpdate.setId(1);
        toUpdate.setName("UPDATED-01");

        GroupEntity updated = groupDao.update(toUpdate);

        assertNotNull(updated);
        assertEquals("UPDATED-01", updated.getName());
        assertEquals(1, updated.getId());

        // Verify in database
        Optional<GroupEntity> fromDb = groupDao.getByID(1);
        assertTrue(fromDb.isPresent());
        assertEquals("UPDATED-01", fromDb.get().getName());
    }

    @Test
    @Sql("/sql/clear_tables.sql")
    void update_NonexistentGroup_ShouldThrowDAOException() {
        GroupEntity nonexistent = new GroupEntity();
        nonexistent.setId(999);
        nonexistent.setName("Valid Name");

        assertThrows(DAOException.class, () -> groupDao.update(nonexistent));
    }

    @Test
    @Sql({"/sql/clear_tables.sql", "/sql/sample_groups.sql"})
    void delete_ExistingGroup_ShouldRemoveGroup() throws DAOException {
        GroupEntity toDelete = new GroupEntity();
        toDelete.setId(1);

        groupDao.delete(toDelete);

        Optional<GroupEntity> found = groupDao.getByID(1);
        assertFalse(found.isPresent());
    }

    @Test
    @Sql({"/sql/clear_tables.sql", "/sql/sample_groups.sql", "/sql/sample_students.sql"})
    void findGroupsByStudentCount_ShouldReturnMatchingGroups() throws DAOException {
        Optional<List<GroupEntity>> groups = groupDao.findGroupsByStudentCount(2);

        assertTrue(groups.isPresent());
        assertFalse(groups.get().isEmpty());

        // Verify each group has correct student count
        for (GroupEntity group : groups.get()) {
            Optional<Integer> studentCount = countStudentsInGroup(group.getId());
            assertTrue(studentCount.isPresent());
            assertTrue(studentCount.get() <= 2);
        }
    }

    private Optional<Integer> countStudentsInGroup(int groupId) {
        return Optional.ofNullable(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM students WHERE group_id = ?", Integer.class, groupId));
    }
}
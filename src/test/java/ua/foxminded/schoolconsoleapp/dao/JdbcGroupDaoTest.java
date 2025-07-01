package ua.foxminded.schoolconsoleapp.dao;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;
import ua.foxminded.schoolconsoleapp.service.Group;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Sql(scripts = {"classpath:clear_tables.sql",
        "classpath:group_sample_data.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
class JdbcGroupDaoTest {

    @Autowired
    private GroupDao groupDao;

    @Test
    void create_ShouldInsertAndReturnGroup() throws Exception {
        Group created = groupDao.create("CC-03");
        assertNotNull(created);
        assertEquals("CC-03", created.getName());
    }

    @Test
    void getByID_ShouldReturnCorrectGroup() throws Exception {
        Optional<Group> group = groupDao.getByID(1);
        assertEquals("AA-01", group.get().getName());
    }

    @Test
    void getByID_ShouldReturnEmptyGroup_WhenNotFound() throws Exception {
        Optional<Group> group = groupDao.getByID(999);
        assertTrue(group.isEmpty());
    }

    @Test
    void update_ShouldChangeGroupName() throws Exception {
        groupDao.update(1, "ZZ-99");
        Optional<Group> group = groupDao.getByID(1);
        assertEquals("ZZ-99", group.get().getName());
    }

    @Test
    void delete_ShouldRemoveGroup() throws Exception {
        Group toDelete = groupDao.create("DELETE-ME");
        groupDao.delete(toDelete.getId());
        Optional<Group> group = groupDao.getByID(toDelete.getId());
        assertTrue(group.isEmpty());
    }

    @Test
    void findGroupByStudentCount_ShouldReturnGroupsWithFewerOrEqualStudents() throws Exception {
        Optional<List<Group>> result = groupDao.findGroupsByStudentCount(2);
        assertFalse(result.isEmpty());
    }

    @Test
    void findByName_ShouldReturnMatchingGroups() throws Exception {
        groupDao.create("MATCH-ME");
        Optional<List<Group>> result = groupDao.findByName("MATCH-ME");
        assertFalse(result.isEmpty());
        assertEquals("MATCH-ME", result.get().get(0).getName());
    }
}

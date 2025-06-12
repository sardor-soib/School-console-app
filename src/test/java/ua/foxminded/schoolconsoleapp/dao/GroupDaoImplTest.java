package ua.foxminded.schoolconsoleapp.dao;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;
import java.util.Map;

import org.h2.jdbcx.JdbcDataSource;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ua.foxminded.schoolconsoleapp.domain.Group;

class GroupDaoImplTest {

	private GroupDaoImpl groupDao;

	@BeforeAll
	static void initDatabase() throws Exception {
		DatabaseTestHelper.setDataSource();
	}
	
	@BeforeEach
	void setup() {
	    DatabaseTestHelper.clearAllTables();
	    DatabaseTestHelper.initGroups();
	    DatabaseTestHelper.initStudents();
	    groupDao = new GroupDaoImpl();
	}

	@Test
	void create_ShouldInsertAndReturnGroup() throws Exception {
		Group created = groupDao.create("CC-03");
		assertNotNull(created);
		assertEquals("CC-03", created.getName());
	}

	@Test
	void getByID_ShouldReturnCorrectGroup() throws Exception {
		Group group = groupDao.getByID(1);
		assertEquals("AA-01", group.getName());
	}

	@Test
	void getByID_ShouldReturnEmptyGroup_WhenNotFound() throws Exception {
		Group group = groupDao.getByID(999);
		assertEquals("", group.getName());
	}

	@Test
	void update_ShouldChangeGroupName() throws Exception {
		groupDao.update(1, "ZZ-99");
		Group group = groupDao.getByID(1);
		assertEquals("ZZ-99", group.getName());
	}

	@Test
	void delete_ShouldRemoveGroup() throws Exception {
		Group toDelete = groupDao.create("DELETE-ME");
		groupDao.delete(toDelete.getId());
		Group group = groupDao.getByID(toDelete.getId());
		assertEquals("", group.getName());
	}

	@Test
	void findGroupByStudentCount_ShouldReturnGroupsWithFewerOrEqualStudents() throws Exception {
		Map<Group, Integer> result = groupDao.findGroupByStudentCount(2);
		assertFalse(result.isEmpty());
		for (Map.Entry<Group, Integer> entry : result.entrySet()) {
			assertTrue(entry.getValue() <= 2);
		}
	}

	@Test
	void findByNameCriteria_ShouldReturnMatchingGroups() throws Exception {
		Group group = groupDao.create("MATCH-ME");
		List<Group> result = groupDao.findByNameCriteria("MATCH-ME");
		assertFalse(result.isEmpty());
		assertEquals("MATCH-ME", result.get(0).getName());
	}
}

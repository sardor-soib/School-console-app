package ua.foxminded.schoolconsoleapp.dao;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;

@SpringBootTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Sql(scripts = { "classpath:clear_tables.sql", "classpath:student_sample_data.sql", "classpath:course_sample_data.sql" }, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)

class StudentCourseDaoImplTest {
	
	@Autowired
    private StudentCourseDao dao;

    @Test
    void assignToCourse_ShouldInsertRelation() throws Exception {
        dao.assignToCourse(1, 1);
        assertTrue(dao.isAssignedToCourse(1, 1));
    }

    @Test
    void assignToCourse_ShouldNotThrow_WhenReassigningSameStudentCourse() throws Exception {
        dao.assignToCourse(1, 1);
        assertDoesNotThrow(() -> dao.assignToCourse(1, 1));
    }

    @Test
    void removeFromCourse_ShouldDeleteRelation() throws Exception {
        dao.assignToCourse(1, 1);
        dao.removeFromCourse(1, 1);
        assertFalse(dao.isAssignedToCourse(1, 1));
    }

    @Test
    void isAssignedToCourse_ShouldReturnFalse_WhenNoEntry() throws Exception {
        assertFalse(dao.isAssignedToCourse(999, 999));
    }

    @Test
    void removeFromCourse_ShouldNotThrow_WhenRelationDoesNotExist() {
        assertDoesNotThrow(() -> dao.removeFromCourse(1, 2));
    }
}

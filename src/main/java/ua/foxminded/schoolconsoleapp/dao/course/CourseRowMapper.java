package ua.foxminded.schoolconsoleapp.dao.course;

import org.springframework.jdbc.core.RowMapper;
import ua.foxminded.schoolconsoleapp.service.Course;

import java.sql.ResultSet;
import java.sql.SQLException;

public class CourseRowMapper implements RowMapper<CourseEntity> {

    @Override
    public CourseEntity mapRow(ResultSet rs, int rowNum) throws SQLException {
        CourseEntity course = new CourseEntity();
        course.setId(rs.getInt("course_id"));
        course.setName(rs.getString("course_name"));
        course.setDescription(rs.getString("course_description"));
        return course;
    }

}

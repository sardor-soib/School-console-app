package ua.foxminded.schoolconsoleapp.dao.mapper;

import org.springframework.jdbc.core.RowMapper;
import ua.foxminded.schoolconsoleapp.dao.entity.CourseEntity;

import java.sql.ResultSet;
import java.sql.SQLException;

public class CourseRowMapper implements RowMapper<CourseEntity> {

    @Override
    public CourseEntity mapRow(ResultSet rs, int rowNum) throws SQLException {
        CourseEntity course = new CourseEntity();
        course.setId(rs.getLong("course_id"));
        course.setName(rs.getString("course_name"));
        course.setDescription(rs.getString("course_description"));
        return course;
    }

}

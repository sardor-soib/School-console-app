package ua.foxminded.schoolconsoleapp.dao.mapper;

import org.springframework.jdbc.core.RowMapper;
import ua.foxminded.schoolconsoleapp.dao.entity.StudentEntity;

import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentRowMapper implements RowMapper<StudentEntity> {

    @Override
    public StudentEntity mapRow(ResultSet rs, int rowNum) throws SQLException {
        StudentEntity student = new StudentEntity();
        student.setId(rs.getInt("student_id"));
        student.setFirstName(rs.getString("first_name"));
        student.setLastName(rs.getString("last_name"));
        return student;
    }

}

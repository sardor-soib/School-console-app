package ua.foxminded.schoolconsoleapp.dao.mapper;

import org.springframework.jdbc.core.RowMapper;
import ua.foxminded.schoolconsoleapp.dao.entity.GroupEntity;

import java.sql.ResultSet;
import java.sql.SQLException;

public class GroupRowMapper implements RowMapper<GroupEntity> {

    @Override
    public GroupEntity mapRow(ResultSet rs, int rowNum) throws SQLException {
        GroupEntity group = new GroupEntity();
        group.setId(rs.getLong("group_id"));
        group.setName(rs.getString("group_name"));
        return group;
    }
}

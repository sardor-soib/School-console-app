package ua.foxminded.schoolconsoleapp.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ua.foxminded.schoolconsoleapp.dao.entity.GroupEntity;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public interface GroupRepository extends JpaRepository<GroupEntity, Long> {

    Optional<List<GroupEntity>> findByName(String name) throws SQLException;

    Optional<List<GroupEntity>> findGroupsByStudentCount(int count) throws DAOException;
}

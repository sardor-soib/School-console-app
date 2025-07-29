package ua.foxminded.schoolconsoleapp.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ua.foxminded.schoolconsoleapp.dao.entity.GroupEntity;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public interface GroupRepository extends JpaRepository<GroupEntity, Long> {

    Optional<List<GroupEntity>> findByName(String name) throws SQLException;

    @Query("SELECT g, COUNT(s) as studentCount FROM GroupEntity g LEFT JOIN StudentEntity s ON g.id = s.groupId GROUP BY g HAVING COUNT(s) <= :count")
    Optional<List<GroupEntity>> findGroupsByStudentCount(@Param("count") int count);

}

package ua.foxminded.schoolconsoleapp.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ua.foxminded.schoolconsoleapp.dao.entity.CourseEntity;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<CourseEntity, Long> {

    Optional<List<CourseEntity>> findByName(String name) throws SQLException;

}

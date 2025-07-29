package ua.foxminded.schoolconsoleapp.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ua.foxminded.schoolconsoleapp.dao.entity.StudentEntity;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity, Long> {

    List<StudentEntity> findByFirstNameAndLastName(String firstName, String lastName);

    @Query("SELECT s FROM StudentEntity s JOIN s.courses c WHERE c.name = :courseName")
    Optional<List<StudentEntity>> findByCourseName(@Param("courseName") String courseName);


}

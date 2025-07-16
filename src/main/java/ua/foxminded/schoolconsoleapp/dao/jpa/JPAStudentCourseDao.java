package ua.foxminded.schoolconsoleapp.dao.jpa;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;
import ua.foxminded.schoolconsoleapp.dao.StudentCourseDao;
import ua.foxminded.schoolconsoleapp.dao.entity.CourseEntity;
import ua.foxminded.schoolconsoleapp.dao.entity.StudentEntity;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;

@Repository
public class JPAStudentCourseDao implements StudentCourseDao {

    private final EntityManager em;

    public JPAStudentCourseDao(EntityManager em) {
        this.em = em;
    }


    @Override
    public boolean isAssignedToCourse(StudentEntity student, CourseEntity course) throws DAOException {
        try {
            StudentEntity managedStudent = em.find(StudentEntity.class, student.getId());
            CourseEntity managedCourse = em.find(CourseEntity.class, course.getId());

            if (managedStudent == null || managedCourse == null) {
                return false;
            }

            return managedStudent.getCourses().stream()
                    .anyMatch(c -> c.getId() == managedCourse.getId());
        } catch (Exception e) {
            throw new DAOException(String.format("Error checking if assignment exists for studentID: %d, courseId: %d",
                    student.getId(), course.getId()), e);
        }
    }

    @Override
    @Transactional
    public void assignToCourse(StudentEntity student, CourseEntity course) throws DAOException {
        try {
            StudentEntity managedStudent = em.find(StudentEntity.class, student.getId());
            CourseEntity managedCourse = em.find(CourseEntity.class, course.getId());

            if (managedStudent == null || managedCourse == null) {
                throw new DAOException("Student or Course not found");
            }

            managedStudent.getCourses().add(managedCourse);
            em.merge(managedStudent);
        } catch (Exception e) {
            throw new DAOException(String.format("Error assigning student: %d to course %d",
                    student.getId(), course.getId()), e);
        }
    }

    @Override
    @Transactional
    public void removeFromCourse(StudentEntity student, CourseEntity course) throws DAOException {
        try {
            StudentEntity managedStudent = em.find(StudentEntity.class, student.getId());
            CourseEntity managedCourse = em.find(CourseEntity.class, course.getId());

            if (managedStudent != null && managedCourse != null) {
                managedStudent.getCourses().remove(managedCourse);
                em.merge(managedStudent);
            }
        } catch (Exception e) {
            throw new DAOException(String.format("Error removing student: %d from course: %d",
                    student.getId(), course.getId()), e);
        }
    }
}
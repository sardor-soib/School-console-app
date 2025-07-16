package ua.foxminded.schoolconsoleapp.dao.jpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import org.springframework.stereotype.Repository;
import ua.foxminded.schoolconsoleapp.dao.StudentDao;
import ua.foxminded.schoolconsoleapp.dao.entity.GroupEntity;
import ua.foxminded.schoolconsoleapp.dao.entity.StudentEntity;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;

import java.util.List;
import java.util.Optional;


@Repository
public class JPAStudentDao implements StudentDao {

    private static final String CREATE = "insert into StudentEntity (firstName, lastName) values (:firstName, :lastName)";
    private static final String FIND_BY_ID = "select s from StudentEntity s where s.id = :id";
    private static final String FIND_BY_NAME = "select s from StudentEntity s where s.firstName = :firstName and s.lastName = :lastName";
    private static final String FIND_BY_COURSE_NAME = "select s from StudentEntity s join s.courses c where c.name = :courseName";
    private static final String FIND_ALL = "select s from StudentEntity s";
    private static final String UPDATE = "update StudentEntity s set s.firstName = :firstName, s.lastName = :lastName where s.id = :id";
    private static final String DELETE = "delete from StudentEntity s where s.id = :id";
    private static final String ASSIGN_TO_GROUP = "update StudentEntity s set s.groupId = :groupId where s.id = :studentId";
    private static final String IS_ASSIGNED_TO_GROUP = "select count(s) from StudentEntity s where s.id = :studentId and s.groupId = :groupId";

    private final EntityManager em;

    public JPAStudentDao(EntityManager em) {
        this.em = em;
    }

    @Override
    public StudentEntity create(StudentEntity student) throws DAOException {
        try {
            em.persist(student);
            em.flush();
            return student;
        } catch (Exception e) {
            throw new DAOException(String.format(
                    "Error creating student with name: %s %s", student.getFirstName(), student.getLastName()), e);
        }
    }

    @Override
    public Optional<StudentEntity> getByID(long id) throws DAOException {
        try {
            return Optional.ofNullable(em.createQuery(FIND_BY_ID, StudentEntity.class)
                    .setParameter("id", id)
                    .getSingleResult());
        } catch (NoResultException e) {
            return Optional.empty();
        } catch (Exception e) {
            throw new DAOException(String.format("Error retrieving student with ID: %d", id), e);
        }
    }

    @Override
    public Optional<List<StudentEntity>> findByName(String firstName, String lastName) throws DAOException {
        try {
            return Optional.of(em.createQuery(FIND_BY_NAME, StudentEntity.class)
                    .setParameter("firstName", firstName)
                    .setParameter("lastName", lastName)
                    .getResultList());
        } catch (NoResultException e) {
            return Optional.empty();
        } catch (Exception e) {
            throw new DAOException(String.format("Error finding students by name: %s %s", firstName, lastName), e);
        }
    }

    @Override
    public Optional<List<StudentEntity>> findByCourseName(String courseName) throws DAOException {
        try {
            List<StudentEntity> students = em.createQuery(FIND_BY_COURSE_NAME, StudentEntity.class)
                    .setParameter("courseName", courseName)
                    .getResultList();

            return students.isEmpty() ? Optional.empty() : Optional.of(students);
        } catch (Exception e) {
            throw new DAOException(String.format("Error finding students by course name '%s'", courseName), e);
        }
    }

    @Override
    public Optional<List<StudentEntity>> getAll() throws DAOException {
        try {
            return Optional.of(em.createQuery(FIND_ALL, StudentEntity.class).getResultList());
        } catch (NoResultException e) {
            return Optional.empty();
        } catch (Exception e) {
            throw new DAOException("Error retrieving all students", e);
        }
    }

    @Override
    public StudentEntity update(StudentEntity student) throws DAOException {
        try {
            em.createQuery(UPDATE)
                    .setParameter("firstName", student.getFirstName())
                    .setParameter("lastName", student.getLastName())
                    .setParameter("id", student.getId())
                    .executeUpdate();
            return student;
        } catch (Exception e) {
            throw new DAOException(String.format("Error updating student with ID: %d", student.getId()), e);
        }
    }

    @Override
    public void assignToGroup(StudentEntity student, GroupEntity group) throws DAOException {
        try {
            em.createQuery(ASSIGN_TO_GROUP)
                    .setParameter("groupId", group.getId())
                    .setParameter("studentId", student.getId())
                    .executeUpdate();
        } catch (Exception e) {
            throw new DAOException(String.format("Error assigning student: %d to group: %d", student.getId(), group.getId()), e);
        }
    }

    public boolean isAssignedToGroup(StudentEntity student, GroupEntity group) throws DAOException {
        try {
            Long count = em.createQuery(IS_ASSIGNED_TO_GROUP, Long.class)
                    .setParameter("studentId", student.getId())
                    .setParameter("groupId", group.getId())
                    .getSingleResult();
            return count != null && count > 0;
        } catch (Exception e) {
            throw new DAOException(String.format("Error checking if assignment exists for studentID: %d, groupID: %d", student.getId(), group.getId()), e);
        }
    }

    @Override
    public void delete(StudentEntity student) throws DAOException {
        try {
            em.createQuery(DELETE)
                    .setParameter("id", student.getId())
                    .executeUpdate();
        } catch (Exception e) {
            throw new DAOException(String.format("Error deleting student with ID: %d", student.getId()), e);
        }
    }
}

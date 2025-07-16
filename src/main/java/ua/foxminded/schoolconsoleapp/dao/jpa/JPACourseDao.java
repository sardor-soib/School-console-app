package ua.foxminded.schoolconsoleapp.dao.jpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Repository;
import ua.foxminded.schoolconsoleapp.dao.CourseDao;
import ua.foxminded.schoolconsoleapp.dao.entity.CourseEntity;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;

import java.util.List;
import java.util.Optional;

@Qualifier("courses")
@Repository
public class JPACourseDao implements CourseDao {

    private static final String CREATE = "insert into CourseEntity (name, description) values (:name, :description)";
    private static final String FIND_BY_NAME = "select c from CourseEntity c where c.name = :name";
    private static final String GET_BY_ID = "select c from CourseEntity c where c.id = :id";
    private static final String GET_ALL = "select c from CourseEntity c";
    private static final String UPDATE = "update CourseEntity c set c.name = ?1, c.description = ?2 where c.id = ?3";
    private static final String DELETE = "delete from CourseEntity c where c.id = :id";
    private final EntityManager em;

    public JPACourseDao(EntityManager em) {
        this.em = em;
    }

    @Override
    public CourseEntity create(CourseEntity course) throws DAOException {
        try {
            em.persist(course);
            em.flush();
            return course;
        } catch (Exception e) {
            throw new DAOException(String.format("Error creating course with name: %s", course.getName()), e);
        }
    }

    @Override
    public Optional<CourseEntity> getByID(int id) throws DAOException {
        try {
            return Optional.ofNullable(em.createQuery(GET_BY_ID, CourseEntity.class)
                    .setParameter("id", id)
                    .getSingleResult());
        } catch (NoResultException e) {
            return Optional.empty();
        } catch (Exception e) {
            throw new DAOException(String.format("Error retrieving course with ID: %d", id), e);
        }
    }

    @Override
    public Optional<List<CourseEntity>> findByName(String name) throws DAOException {
        try {
            return Optional.ofNullable(em.createQuery(FIND_BY_NAME, CourseEntity.class)
                    .setParameter("name", name)
                    .getResultList());
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        } catch (Exception e) {
            throw new DAOException(String.format("Error retrieving course with name: %s", name), e);
        }
    }

    @Override
    public Optional<List<CourseEntity>> getAll() throws DAOException {
        try {
            return Optional.of(em.createQuery(GET_ALL, CourseEntity.class).getResultList());
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        } catch (Exception e) {
            throw new DAOException("Error retrieving all courses", e);
        }
    }

    @Override
    public CourseEntity update(CourseEntity course) throws DAOException {
        try {
            CourseEntity merged = em.merge(course);
            em.flush();
            return merged;
        } catch (Exception e) {
            throw new DAOException(String.format("Error updating course with ID: %d", course.getId()), e);
        }
    }

    @Override
    public void delete(CourseEntity course) throws DAOException {
        try {
            em.createQuery(DELETE).setParameter("id", course.getId()).executeUpdate();
        } catch (Exception e) {
            throw new DAOException(String.format("Error deleting course with ID: %d", course.getId()), e);
        }
    }
}

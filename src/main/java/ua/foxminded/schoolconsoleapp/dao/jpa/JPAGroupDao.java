package ua.foxminded.schoolconsoleapp.dao.jpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Repository;
import ua.foxminded.schoolconsoleapp.dao.GroupDao;
import ua.foxminded.schoolconsoleapp.dao.entity.GroupEntity;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;

import java.util.List;
import java.util.Optional;

@Repository
public class JPAGroupDao implements GroupDao {

    private static final String CREATE = "insert into GroupEntity (name) values = :name";
    private static final String FIND_BY_ID = "select g from GroupEntity g where g.id = :id";
    private static final String FIND_BY_NAME = "select g from GroupEntity g where g.name = :name";
    private static final String FIND_ALL = "select g from GroupEntity g";
    private static final String FIND_BY_STUDENT_COUNT =
            "select g from GroupEntity g " +
                    "left join StudentEntity s on g.id = s.groupId " +
                    "group by g " +
                    "having count(s) <= :count";
    private static final String UPDATE = "update GroupEntity g set g.name = ?1 where g.id = ?2";
    private static final String DELETE = "delete from GroupEntity g where g.id = :id";

    private final EntityManager em;

    public JPAGroupDao(EntityManager em) {
        this.em = em;
    }

    @Override
    public GroupEntity create(GroupEntity group) throws DAOException {
        try {
            em.persist(group);
            em.flush();
            return group;
        } catch (Exception e) {
            throw new DAOException(String.format("Error creating group with name: %s", group.getName()), e);
        }
    }

    @Override
    public Optional<GroupEntity> getByID(long id) throws DAOException {
        try {
            return Optional.ofNullable(em.createQuery(FIND_BY_ID, GroupEntity.class)
                    .setParameter("id", id).getSingleResult());
        } catch (NoResultException e) {
            return Optional.empty();
        } catch (Exception e) {
            throw new DAOException(String.format("Error retrieving group with id: %d", id), e);
        }
    }

    @Override
    public Optional<List<GroupEntity>> findByName(String name) throws DAOException {
        try {
            return Optional.of(em.createQuery(FIND_BY_NAME, GroupEntity.class)
                    .setParameter("name", name).getResultList());
        } catch (EmptyResultDataAccessException e) {
            throw new DAOException(String.format("Error finding groups by name: %s", name), e);
        }
    }

    @Override
    public Optional<List<GroupEntity>> getAll() throws DAOException {
        try {
            return Optional.of(em.createQuery(FIND_ALL, GroupEntity.class).getResultList());
        } catch (Exception e) {
            throw new DAOException("Error retrieving all groups", e);
        }
    }

    @Override
    public GroupEntity update(GroupEntity group) throws DAOException {
        try {
            GroupEntity merged = em.merge(group);
            em.flush();
            return merged;
        } catch (Exception e) {
            throw new DAOException(String.format("Error updating group with ID: %d", group.getId()), e);
        }
    }

    @Override
    public void delete(GroupEntity group) throws DAOException {
        try {
            em.createQuery(DELETE).setParameter("id", group.getId()).executeUpdate();
        } catch (DataAccessException e) {
            throw new DAOException(String.format("Error deleting group with ID: %d", group.getId()), e);
        }
    }

    @Override
    public Optional<List<GroupEntity>> findGroupsByStudentCount(int count) throws DAOException {
        try {
            return Optional.of(em.createQuery(FIND_BY_STUDENT_COUNT, GroupEntity.class)
                    .setParameter("count", count).getResultList());
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        } catch (Exception e) {
            throw new DAOException(String.format("Error finding groups by student count: %d", count), e);
        }
    }
}

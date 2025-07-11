package ua.foxminded.schoolconsoleapp.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;
import ua.foxminded.schoolconsoleapp.dao.GroupDao;
import ua.foxminded.schoolconsoleapp.dao.entity.GroupEntity;
import ua.foxminded.schoolconsoleapp.service.exception.DomainException;
import ua.foxminded.schoolconsoleapp.service.GroupService;
import ua.foxminded.schoolconsoleapp.service.mapper.GroupMapper;
import ua.foxminded.schoolconsoleapp.ui.dto.GroupDto;

import java.util.List;
import java.util.Optional;

@Service
public class GroupServiceImpl implements GroupService {

    private final GroupDao groupDao;
    private final GroupMapper groupMapper;

    @Autowired
    public GroupServiceImpl(GroupDao groupDao, GroupMapper groupMapper) {
        this.groupDao = groupDao;
        this.groupMapper = groupMapper;
    }


    @Override
    public GroupDto create(GroupDto groupDto) throws DomainException {
        try {
            GroupEntity group = groupMapper.toEntity(groupDto);
            return groupMapper.toDto(groupDao.create(group));
        } catch (DAOException e) {
            throw new DomainException("Error creating group", e);
        }
    }

    @Override
    public Optional<GroupDto> getByID(GroupDto groupDto) throws DomainException {
        try {
            return groupDao.getByID(groupDto.getId()).map(groupMapper::toDto);
        } catch (DAOException e) {
            throw new DomainException("Error retrieving group", e);
        }
    }

    @Override
    public Optional<List<GroupDto>> findGroupsByStudentCount(int studentCount) throws DomainException {
        try {
            return groupDao.findGroupsByStudentCount(studentCount).map(groupMapper::toDtoList);
        } catch (DAOException e) {
            throw new DomainException("Error retrieving groups by student count", e);
        }
    }

    @Override
    public Optional<List<GroupDto>> findByName(GroupDto groupDto) throws DomainException {
        try {
            return groupDao.findByName(groupDto.getName()).map(groupMapper::toDtoList);
        } catch (DAOException e) {
            throw new DomainException("Error finding group by name", e);
        }
    }

    @Override
    public GroupDto update(GroupDto groupDto) throws DomainException {
        try {
            GroupEntity group = groupMapper.toEntity(groupDto);
            return groupMapper.toDto(groupDao.update(group));
        } catch (DAOException e) {
            throw new DomainException("Error updating group", e);
        }

    }

    @Override
    public void delete(GroupDto groupDto) throws DomainException {
        try {
            groupDao.delete(groupMapper.toEntity(groupDto));
        } catch (DAOException e) {
            throw new DomainException("Error deleting group", e);
        }
    }

    @Override
    public Optional<List<GroupDto>> getAll() throws DomainException {
        try {
            return groupDao.getAll().map(groupMapper::toDtoList);
        } catch (DAOException e) {
            throw new DomainException("Error retrieving all groups", e);
        }
    }
}

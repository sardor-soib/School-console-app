package ua.foxminded.schoolconsoleapp.service;

import ua.foxminded.schoolconsoleapp.dao.DAOException;
import ua.foxminded.schoolconsoleapp.dao.Group;
import ua.foxminded.schoolconsoleapp.dao.GroupDao;
import ua.foxminded.schoolconsoleapp.dao.Student;
import ua.foxminded.schoolconsoleapp.ui.GroupDto;
import ua.foxminded.schoolconsoleapp.ui.StudentDto;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class GroupServiceImpl implements GroupService {

    private final GroupDao groupDao;

    public GroupServiceImpl(GroupDao groupDao) {
        this.groupDao = groupDao;
    }

    public Group getGroupEntity() {
        return new Group();
    }


    @Override
    public GroupDto create(GroupDto groupDto) throws DomainException {
        try {
            return convertToDto(groupDao.create(groupDto.getName()));
        }catch (DAOException e) {
            throw new DomainException("Error creating group", e);
        }
    }

    @Override
    public Optional<GroupDto> getByID(GroupDto groupDto) throws DomainException {
        try {
            return groupDao.getByID(groupDto.getId()).map(this::convertToDto);
        }catch (DAOException e) {
            throw new DomainException("Error retrieving group", e);
        }
    }

    @Override
    public GroupDto update(GroupDto groupDto) throws DomainException {
        try {
            return convertToDto(groupDao.update(groupDto.getId(), groupDto.getName()));
        }catch (DAOException e) {
            throw new DomainException("Error updating group", e);
        }

    }

    @Override
    public void delete(GroupDto groupDto) throws DomainException {
        try{
            groupDao.delete(groupDto.getId());
        }catch (DAOException e) {
            throw new DomainException("Error deleting group", e);
        }
    }

    @Override
    public Optional<List<GroupDto>> findByName(GroupDto groupDto) throws DomainException {
        try {
            return groupDao.findByName(groupDto.getName()).map(this::convertToDtoList);
        }catch (DAOException e){
            throw new DomainException("Error finding group by name", e);
        }
    }

    @Override
    public Optional<List<GroupDto>> getAll() throws DomainException {
        try {
            return groupDao.getAll().map(this::convertToDtoList);
        }catch (DAOException e){
            throw new DomainException("Error retrieving all groups", e);
        }
    }

    @Override
    public Optional<List<GroupDto>> findGroupsByStudentCount(int studentCount) throws DomainException{
        try{
            return groupDao.findGroupsByStudentCount(studentCount).map(this::convertToDtoList);
        }catch (DAOException e){
            throw new DomainException("Error retrieving groups by student count", e);
        }
    }

    private GroupDto convertToDto(Group entity) {
        return new GroupDto(
                entity.getId(),
                entity.getName()
        );
    }

    private List<GroupDto> convertToDtoList(List<Group> entities) {
        return entities.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
}

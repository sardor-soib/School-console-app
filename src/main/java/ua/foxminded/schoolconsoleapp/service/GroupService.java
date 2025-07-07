package ua.foxminded.schoolconsoleapp.service;

import ua.foxminded.schoolconsoleapp.dao.Group;
import ua.foxminded.schoolconsoleapp.ui.GroupDto;

import java.util.List;
import java.util.Optional;

public interface GroupService {

    GroupDto create(GroupDto groupDto) throws DomainException;
    Optional<GroupDto> getByID(GroupDto groupDto) throws DomainException;
    GroupDto update(GroupDto groupDto) throws DomainException;
    void delete(GroupDto groupDto) throws DomainException;
    Optional<List<GroupDto>> findByName(GroupDto groupDto) throws DomainException;
    Optional<List<GroupDto>> getAll() throws DomainException;
    Optional<List<GroupDto>> findGroupsByStudentCount(int studentCount) throws DomainException;
}

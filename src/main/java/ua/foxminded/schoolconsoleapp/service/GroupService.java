package ua.foxminded.schoolconsoleapp.service;

import ua.foxminded.schoolconsoleapp.service.exception.DomainException;
import ua.foxminded.schoolconsoleapp.ui.dto.GroupDto;

import java.util.List;
import java.util.Optional;

public interface GroupService {

    GroupDto save(GroupDto groupDto) throws DomainException;

    Optional<GroupDto> getByID(GroupDto groupDto) throws DomainException;

    void delete(GroupDto groupDto) throws DomainException;

    Optional<List<GroupDto>> findByName(GroupDto groupDto) throws DomainException;

    Optional<List<GroupDto>> getAll() throws DomainException;

    Optional<List<GroupDto>> findGroupsByStudentCount(int studentCount) throws DomainException;
}

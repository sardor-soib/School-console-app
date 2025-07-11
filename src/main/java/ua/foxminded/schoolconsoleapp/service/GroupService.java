package ua.foxminded.schoolconsoleapp.service;

import org.springframework.transaction.annotation.Transactional;
import ua.foxminded.schoolconsoleapp.service.exception.DomainException;
import ua.foxminded.schoolconsoleapp.ui.dto.GroupDto;

import java.util.List;
import java.util.Optional;

@Transactional(readOnly = true)
public interface GroupService {

    @Transactional
    GroupDto create(GroupDto groupDto) throws DomainException;

    Optional<GroupDto> getByID(GroupDto groupDto) throws DomainException;

    @Transactional
    GroupDto update(GroupDto groupDto) throws DomainException;

    @Transactional
    void delete(GroupDto groupDto) throws DomainException;

    @Transactional
    Optional<List<GroupDto>> findByName(GroupDto groupDto) throws DomainException;

    Optional<List<GroupDto>> getAll() throws DomainException;

    Optional<List<GroupDto>> findGroupsByStudentCount(int studentCount) throws DomainException;
}

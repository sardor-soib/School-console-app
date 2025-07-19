package ua.foxminded.schoolconsoleapp.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.foxminded.schoolconsoleapp.dao.GroupRepository;
import ua.foxminded.schoolconsoleapp.dao.entity.GroupEntity;
import ua.foxminded.schoolconsoleapp.service.GroupService;
import ua.foxminded.schoolconsoleapp.service.exception.DomainException;
import ua.foxminded.schoolconsoleapp.service.mapper.GroupMapper;
import ua.foxminded.schoolconsoleapp.ui.dto.GroupDto;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Service
public class GroupServiceImpl implements GroupService {

    private final GroupRepository groupRepository;
    private final GroupMapper groupMapper;

    @Autowired
    public GroupServiceImpl(GroupRepository groupRepository, GroupMapper groupMapper) {
        this.groupRepository = groupRepository;
        this.groupMapper = groupMapper;
    }


    @Override
    public GroupDto save(GroupDto groupDto) {
        GroupEntity group = groupMapper.toEntity(groupDto);
        return groupMapper.toDto(groupRepository.save(group));
    }

    @Override
    public Optional<GroupDto> getByID(GroupDto groupDto) {
        return groupRepository.findById(groupDto.id()).map(groupMapper::toDto);
    }

    @Override
    public Optional<List<GroupDto>> findGroupsByStudentCount(int studentCount) {
        return groupRepository.findGroupsByStudentCount(studentCount).map(groupMapper::toDtoList);
    }

    @Override
    public Optional<List<GroupDto>> findByName(GroupDto groupDto) throws DomainException {
        try {
            return groupRepository.findByName(groupDto.name()).map(groupMapper::toDtoList);
        } catch (SQLException e) {
            throw new DomainException("Error finding group by name", e);
        }
    }

    @Override
    public void delete(GroupDto groupDto) throws DomainException {
        groupRepository.delete(groupMapper.toEntity(groupDto));
    }

    @Override
    public Optional<List<GroupDto>> getAll() throws DomainException {
        return Optional.of(groupMapper.toDtoList(groupRepository.findAll()));
    }
}

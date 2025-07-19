package ua.foxminded.schoolconsoleapp.service.mapper;

import org.springframework.stereotype.Component;
import ua.foxminded.schoolconsoleapp.dao.entity.GroupEntity;
import ua.foxminded.schoolconsoleapp.service.EntityDtoMapper;
import ua.foxminded.schoolconsoleapp.ui.dto.GroupDto;

import java.util.List;

@Component
public class GroupMapper implements EntityDtoMapper<GroupEntity, GroupDto> {

    @Override
    public GroupDto toDto(GroupEntity entity) {
        return GroupDto.builder()
                .id(entity.getId())
                .name(entity.getName()).build();
    }

    @Override
    public GroupEntity toEntity(GroupDto dto) {
        return new GroupEntity(dto.id(), dto.name());
    }

    @Override
    public List<GroupDto> toDtoList(List<GroupEntity> entities) {
        return entities.stream()
                .map(this::toDto).toList();
    }

    @Override
    public List<GroupEntity> toEntityList(List<GroupDto> dtos) {
        return dtos.stream()
                .map(this::toEntity).toList();
    }
}


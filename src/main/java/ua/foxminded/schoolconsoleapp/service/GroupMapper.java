package ua.foxminded.schoolconsoleapp.service;

import org.springframework.stereotype.Component;
import ua.foxminded.schoolconsoleapp.dao.GroupEntity;
import ua.foxminded.schoolconsoleapp.ui.GroupDto;

@Component
public class GroupMapper implements EntityDtoMapper<GroupEntity, GroupDto> {

    @Override
    public GroupDto toDto(GroupEntity entity) {
        return GroupDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .build();
    }

    @Override
    public GroupEntity toEntity(GroupDto dto) {
        return new GroupEntity(dto.getId(), dto.getName());
    }
}


package ua.foxminded.schoolconsoleapp.service.mapper;

import org.springframework.stereotype.Component;
import ua.foxminded.schoolconsoleapp.dao.entity.CourseEntity;
import ua.foxminded.schoolconsoleapp.service.EntityDtoMapper;
import ua.foxminded.schoolconsoleapp.ui.dto.CourseDto;

@Component
public class CourseMapper implements EntityDtoMapper<CourseEntity, CourseDto> {

    @Override
    public CourseDto toDto(CourseEntity entity) {
        return CourseDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .build();
    }

    @Override
    public CourseEntity toEntity(CourseDto dto) {
        CourseEntity entity = new CourseEntity();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setDescription(dto.getDescription());
        return entity;
    }
}


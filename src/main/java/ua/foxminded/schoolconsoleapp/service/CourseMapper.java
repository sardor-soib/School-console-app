package ua.foxminded.schoolconsoleapp.service;

import org.springframework.stereotype.Component;
import ua.foxminded.schoolconsoleapp.dao.CourseEntity;
import ua.foxminded.schoolconsoleapp.ui.CourseDto;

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


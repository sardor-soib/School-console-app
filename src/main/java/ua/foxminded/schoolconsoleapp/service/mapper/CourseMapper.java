package ua.foxminded.schoolconsoleapp.service.mapper;

import org.springframework.stereotype.Component;
import ua.foxminded.schoolconsoleapp.dao.entity.CourseEntity;
import ua.foxminded.schoolconsoleapp.service.EntityDtoMapper;
import ua.foxminded.schoolconsoleapp.ui.dto.CourseDto;

import java.util.List;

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

    @Override
    public List<CourseDto> toDtoList(List<CourseEntity> entities) {
        return entities.stream()
                .map(this::toDto).toList();
    }

    @Override
    public List<CourseEntity> toEntityList(List<CourseDto> dtos) {
        return dtos.stream()
                .map(this::toEntity).toList();
    }
}


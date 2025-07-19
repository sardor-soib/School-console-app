package ua.foxminded.schoolconsoleapp.service.mapper;

import org.springframework.stereotype.Component;
import ua.foxminded.schoolconsoleapp.dao.entity.StudentEntity;
import ua.foxminded.schoolconsoleapp.service.EntityDtoMapper;
import ua.foxminded.schoolconsoleapp.ui.dto.StudentDto;

import java.util.List;

@Component
public class StudentMapper implements EntityDtoMapper<StudentEntity, StudentDto> {

    @Override
    public StudentDto toDto(StudentEntity entity) {
        return StudentDto.builder()
                .id(entity.getId())
                .firstName(entity.getFirstName())
                .lastName(entity.getLastName())
                .groupId(entity.getGroupId())
                .build();
    }

    @Override
    public StudentEntity toEntity(StudentDto dto) {
        StudentEntity entity = new StudentEntity();
        entity.setFirstName(dto.firstName());
        entity.setLastName(dto.lastName());
        entity.setGroupId(dto.groupId());
        return entity;
    }

    @Override
    public List<StudentDto> toDtoList(List<StudentEntity> entities) {
        return entities.stream()
                .map(this::toDto).toList();
    }

    @Override
    public List<StudentEntity> toEntityList(List<StudentDto> dtos) {
        return dtos.stream()
                .map(this::toEntity).toList();
    }
}

package ua.foxminded.schoolconsoleapp.service.student;

import org.springframework.stereotype.Component;
import ua.foxminded.schoolconsoleapp.dao.student.StudentEntity;
import ua.foxminded.schoolconsoleapp.service.EntityDtoMapper;
import ua.foxminded.schoolconsoleapp.ui.StudentDto;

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
        entity.setId(dto.getId());
        entity.setFirstName(dto.getFirstName());
        entity.setLastName(dto.getLastName());
        entity.setGroupId(dto.getGroupId());
        return entity;
    }
}

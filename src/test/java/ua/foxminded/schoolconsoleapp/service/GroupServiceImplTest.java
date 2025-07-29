package ua.foxminded.schoolconsoleapp.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import ua.foxminded.schoolconsoleapp.dao.GroupRepository;
import ua.foxminded.schoolconsoleapp.dao.entity.GroupEntity;
import ua.foxminded.schoolconsoleapp.service.exception.DomainException;
import ua.foxminded.schoolconsoleapp.service.impl.GroupServiceImpl;
import ua.foxminded.schoolconsoleapp.service.mapper.GroupMapper;
import ua.foxminded.schoolconsoleapp.ui.dto.GroupDto;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


@SpringBootTest(classes = {GroupServiceImpl.class})
@ExtendWith(MockitoExtension.class)
class GroupServiceImplTest {

    @MockitoBean
    GroupRepository groupRepository;

    @MockitoBean
    GroupMapper groupMapper;

    @Autowired
    GroupServiceImpl groupService;

    private GroupEntity groupEntity;

    private GroupDto groupDto;

    @BeforeEach
    void setUp() {
        groupEntity = new GroupEntity(1L, "AA-01");
        groupDto = GroupDto.builder().id(1L).name("AA-01").build();

        when(groupMapper.toEntity(any(GroupDto.class))).thenReturn(groupEntity);
        when(groupMapper.toDto(any(GroupEntity.class))).thenReturn(groupDto);
        when(groupMapper.toDtoList(anyList())).thenReturn(List.of(groupDto));
    }

    @Test
    void create_ShouldCreateAndReturnGroup() {
        when(groupRepository.save(any(GroupEntity.class))).thenReturn(groupEntity);

        GroupDto result = groupService.save(groupDto);

        assertNotNull(result);
        assertEquals(groupDto.name(), result.name());
        verify(groupRepository).save(any(GroupEntity.class));
    }

    @Test
    void getById_ShouldReturnGroup_WhenExists() {
        when(groupRepository.findById(1L)).thenReturn(Optional.of(groupEntity));

        Optional<GroupDto> result = groupService.getByID(groupDto);

        assertTrue(result.isPresent());
        assertEquals(groupDto.name(), result.get().name());
        verify(groupRepository).findById(1L);
    }

    @Test
    void getById_ShouldReturnEmpty_WhenNotExists() {
        when(groupRepository.findById(1L)).thenReturn(Optional.empty());

        Optional<GroupDto> result = groupService.getByID(groupDto);

        assertTrue(result.isEmpty());
        verify(groupRepository).findById(1L);
    }

    @Test
    void findByName_ShouldReturnGroups_WhenFound() throws DomainException, SQLException {
        List<GroupEntity> groups = List.of(groupEntity);
        when(groupRepository.findByName("AA-01")).thenReturn(Optional.of(groups));

        Optional<List<GroupDto>> result = groupService.findByName(groupDto);

        assertTrue(result.isPresent());
        assertEquals(1, result.get().size());
        assertEquals(groupDto.name(), result.get().get(0).name());
        verify(groupRepository).findByName("AA-01");
    }

    @Test
    void findByName_ShouldReturnEmpty_WhenNotFound() throws DomainException, SQLException {
        when(groupRepository.findByName("AA-01")).thenReturn(Optional.empty());

        Optional<List<GroupDto>> result = groupService.findByName(groupDto);

        assertTrue(result.isEmpty());
        verify(groupRepository).findByName("AA-01");
    }

    @Test
    void delete_ShouldDeleteGroup() {
        doNothing().when(groupRepository).delete(any(GroupEntity.class));

        assertDoesNotThrow(() -> groupService.delete(groupDto));
        verify(groupRepository).delete(any(GroupEntity.class));
    }

    @Test
    void getAll_ShouldReturnAllGroups() throws DomainException {
        List<GroupEntity> groups = List.of(groupEntity);
        when(groupRepository.findAll()).thenReturn(groups);

        Optional<List<GroupDto>> result = groupService.getAll();

        assertTrue(result.isPresent());
        assertEquals(1, result.get().size());
        assertEquals(groupDto.name(), result.get().get(0).name());
        verify(groupRepository).findAll();
    }

    @Test
    void getAll_ShouldReturnEmpty_WhenNoGroups() throws DomainException {
        when(groupRepository.findAll()).thenReturn(new ArrayList<>());
        when(groupMapper.toDtoList(new ArrayList<>())).thenReturn(new ArrayList<>());

        Optional<List<GroupDto>> result = groupService.getAll();

        assertTrue(result.isPresent());
        assertTrue(result.get().isEmpty());
        verify(groupRepository).findAll();
    }

    @Test
    void findGroupsByStudentCount_ShouldReturnGroups_WhenFound() {
        List<GroupEntity> groups = List.of(groupEntity);
        when(groupRepository.findGroupsByStudentCount(10)).thenReturn(Optional.of(groups));

        Optional<List<GroupDto>> result = groupService.findGroupsByStudentCount(10);

        assertTrue(result.isPresent());
        assertEquals(1, result.get().size());
        assertEquals(groupDto.name(), result.get().get(0).name());
        verify(groupRepository).findGroupsByStudentCount(10);
    }

    @Test
    void findGroupsByStudentCount_ShouldReturnEmpty_WhenNotFound() {
        when(groupRepository.findGroupsByStudentCount(10)).thenReturn(Optional.empty());

        Optional<List<GroupDto>> result = groupService.findGroupsByStudentCount(10);

        assertTrue(result.isEmpty());
        verify(groupRepository).findGroupsByStudentCount(10);
    }
}
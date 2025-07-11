package ua.foxminded.schoolconsoleapp.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import ua.foxminded.schoolconsoleapp.dao.exception.DAOException;
import ua.foxminded.schoolconsoleapp.dao.GroupDao;
import ua.foxminded.schoolconsoleapp.dao.entity.GroupEntity;
import ua.foxminded.schoolconsoleapp.service.exception.DomainException;
import ua.foxminded.schoolconsoleapp.service.mapper.GroupMapper;
import ua.foxminded.schoolconsoleapp.service.impl.GroupServiceImpl;
import ua.foxminded.schoolconsoleapp.ui.dto.GroupDto;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.*;


@SpringBootTest(classes = {GroupServiceImpl.class})
@ExtendWith(MockitoExtension.class)
class GroupServiceImplTest {

    @MockitoBean
    GroupDao groupDao;

    @MockitoBean
    GroupMapper groupMapper;

    @Autowired
    GroupServiceImpl groupService;

    private GroupEntity groupEntity;
    private GroupDto groupDto;

    @BeforeEach
    void setUp() {
        groupEntity = new GroupEntity(1, "AA-01");
        groupDto = GroupDto.builder().id(1).name("AA-01").build();

        when(groupMapper.toEntity(any(GroupDto.class))).thenReturn(groupEntity);
        when(groupMapper.toDto(any(GroupEntity.class))).thenReturn(groupDto);
        when(groupMapper.toDtoList(anyList())).thenReturn(List.of(groupDto));
    }

    @Test
    void create_ShouldCreateAndReturnGroup() throws DomainException, DAOException {
        when(groupDao.create(any(GroupEntity.class))).thenReturn(groupEntity);

        GroupDto result = groupService.create(groupDto);

        assertNotNull(result);
        assertEquals(groupDto.getName(), result.getName());
        verify(groupDao).create(any(GroupEntity.class));
    }

    @Test
    void create_ShouldThrowDomainException_WhenDaoFails() throws DAOException {
        when(groupDao.create(any(GroupEntity.class)))
                .thenThrow(new DAOException("Database error"));

        assertThrows(DomainException.class, () -> groupService.create(groupDto));
    }

    @Test
    void getById_ShouldReturnGroup_WhenExists() throws DomainException, DAOException {
        when(groupDao.getByID(1)).thenReturn(Optional.of(groupEntity));

        Optional<GroupDto> result = groupService.getByID(groupDto);

        assertTrue(result.isPresent());
        assertEquals(groupDto.getName(), result.get().getName());
        verify(groupDao).getByID(1);
    }

    @Test
    void getById_ShouldReturnEmpty_WhenNotExists() throws DomainException, DAOException {
        when(groupDao.getByID(1)).thenReturn(Optional.empty());

        Optional<GroupDto> result = groupService.getByID(groupDto);

        assertTrue(result.isEmpty());
        verify(groupDao).getByID(1);
    }

    @Test
    void findByName_ShouldReturnGroups_WhenFound() throws DomainException, DAOException {
        List<GroupEntity> groups = List.of(groupEntity);
        when(groupDao.findByName("AA-01")).thenReturn(Optional.of(groups));

        Optional<List<GroupDto>> result = groupService.findByName(groupDto);

        assertTrue(result.isPresent());
        assertEquals(1, result.get().size());
        assertEquals(groupDto.getName(), result.get().get(0).getName());
        verify(groupDao).findByName("AA-01");
    }

    @Test
    void findByName_ShouldReturnEmpty_WhenNotFound() throws DomainException, DAOException {
        when(groupDao.findByName("AA-01")).thenReturn(Optional.empty());

        Optional<List<GroupDto>> result = groupService.findByName(groupDto);

        assertTrue(result.isEmpty());
        verify(groupDao).findByName("AA-01");
    }

    @Test
    void update_ShouldUpdateAndReturnGroup() throws DomainException, DAOException {
        when(groupDao.update(any(GroupEntity.class))).thenReturn(groupEntity);

        GroupDto result = groupService.update(groupDto);

        assertNotNull(result);
        assertEquals(groupDto.getName(), result.getName());
        verify(groupDao).update(any(GroupEntity.class));
    }

    @Test
    void update_ShouldThrowDomainException_WhenDaoFails() throws DAOException {
        when(groupDao.update(any(GroupEntity.class)))
                .thenThrow(new DAOException("Database error"));

        assertThrows(DomainException.class, () -> groupService.update(groupDto));
    }

    @Test
    void delete_ShouldDeleteGroup() throws DAOException {
        doNothing().when(groupDao).delete(any(GroupEntity.class));

        assertDoesNotThrow(() -> groupService.delete(groupDto));
        verify(groupDao).delete(any(GroupEntity.class));
    }

    @Test
    void delete_ShouldThrowDomainException_WhenDaoFails() throws DAOException {
        doThrow(new DAOException("Database error"))
                .when(groupDao).delete(any(GroupEntity.class));

        assertThrows(DomainException.class, () -> groupService.delete(groupDto));
    }

    @Test
    void getAll_ShouldReturnAllGroups() throws DomainException, DAOException {
        List<GroupEntity> groups = List.of(groupEntity);
        when(groupDao.getAll()).thenReturn(Optional.of(groups));

        Optional<List<GroupDto>> result = groupService.getAll();

        assertTrue(result.isPresent());
        assertEquals(1, result.get().size());
        assertEquals(groupDto.getName(), result.get().get(0).getName());
        verify(groupDao).getAll();
    }

    @Test
    void getAll_ShouldReturnEmpty_WhenNoGroups() throws DomainException, DAOException {
        when(groupDao.getAll()).thenReturn(Optional.empty());

        Optional<List<GroupDto>> result = groupService.getAll();

        assertTrue(result.isEmpty());
        verify(groupDao).getAll();
    }

    @Test
    void findGroupsByStudentCount_ShouldReturnGroups_WhenFound() throws DomainException, DAOException {
        List<GroupEntity> groups = List.of(groupEntity);
        when(groupDao.findGroupsByStudentCount(10)).thenReturn(Optional.of(groups));

        Optional<List<GroupDto>> result = groupService.findGroupsByStudentCount(10);

        assertTrue(result.isPresent());
        assertEquals(1, result.get().size());
        assertEquals(groupDto.getName(), result.get().get(0).getName());
        verify(groupDao).findGroupsByStudentCount(10);
    }

    @Test
    void findGroupsByStudentCount_ShouldReturnEmpty_WhenNotFound() throws DomainException, DAOException {
        when(groupDao.findGroupsByStudentCount(10)).thenReturn(Optional.empty());

        Optional<List<GroupDto>> result = groupService.findGroupsByStudentCount(10);

        assertTrue(result.isEmpty());
        verify(groupDao).findGroupsByStudentCount(10);
    }
}
package ua.foxminded.schoolconsoleapp.service;

import ua.foxminded.schoolconsoleapp.dao.DAOException;
import ua.foxminded.schoolconsoleapp.dao.StudentDao;

public class StudentService {

    private final StudentDao studentDao;

    public StudentService(StudentDao studentDao) {
        this.studentDao = studentDao;
    }

    public void assignStudentToGroup(Student student, Group group) throws DAOException {
        try {
            student.setGroupId(group.getId());
            studentDao.assignToGroup(student.getId(), group.getId());
        } catch (Exception e) {
            throw new DAOException("Error while assigning student to group", e);
        }
    }
}

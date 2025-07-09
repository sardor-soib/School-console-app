package ua.foxminded.schoolconsoleapp.dao.student;

public class StudentEntity {

    private int id;
    private String firstName;
    private String lastName;
    private int groupId;

    public StudentEntity() {
    }

    public StudentEntity(int id, String fristName, String lastName) {
        this.id = id;
        this.firstName = fristName;
        this.lastName = lastName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getGroupId() {
        return groupId;
    }

    public void setGroupId(int groupId) {
        this.groupId = groupId;
    }
}

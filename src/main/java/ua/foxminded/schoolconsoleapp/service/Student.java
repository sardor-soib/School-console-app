package ua.foxminded.schoolconsoleapp.service;

public class Student {

	private int id;
	private String firstName;
	private String lastName;
	private int groupId;
	
    public Student() {
    }

	public Student(int id, String fristName, String lastName) {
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

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public void setGroupId(int groupId) {
		this.groupId = groupId;
	}

	public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public int getGroupId() {
		return groupId;
	}
}

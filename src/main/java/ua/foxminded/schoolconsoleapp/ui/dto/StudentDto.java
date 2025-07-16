package ua.foxminded.schoolconsoleapp.ui.dto;

import ua.foxminded.schoolconsoleapp.dao.entity.StudentEntity;

/**
 * DTO for {@link StudentEntity}
 */
public class StudentDto {
    private final int id;
    private final String firstName;
    private final String lastName;
    private final int groupId;

    public StudentDto(Builder builder) {
        this.id = builder.id;
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.groupId = builder.groupId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public int getId() {
        return id;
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

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" +
                "id = " + id + ", " +
                "firstName = " + firstName + ", " +
                "lastName = " + lastName + ", " +
                "groupId = " + groupId + ")";
    }

    public static class Builder {
        private int id;
        private String firstName;
        private String lastName;
        private int groupId;

        public Builder id(int id) {
            this.id = id;
            return this;
        }

        public Builder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public Builder lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public Builder groupId(int groupId) {
            this.groupId = groupId;
            return this;
        }

        public StudentDto build() {
            return new StudentDto(this);
        }
    }
}
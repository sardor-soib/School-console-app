package ua.foxminded.schoolconsoleapp.ui.dto;

import ua.foxminded.schoolconsoleapp.dao.entity.StudentEntity;

/**
 * DTO for {@link StudentEntity}
 */
public class StudentDto {
    private final long id;
    private final String firstName;
    private final String lastName;
    private final long groupId;

    public StudentDto(Builder builder) {
        this.id = builder.id;
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.groupId = builder.groupId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public long getGroupId() {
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
        private long id;
        private String firstName;
        private String lastName;
        private long groupId;

        public Builder id(long id) {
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

        public Builder groupId(long groupId) {
            this.groupId = groupId;
            return this;
        }

        public StudentDto build() {
            return new StudentDto(this);
        }
    }
}
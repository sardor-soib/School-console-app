package ua.foxminded.schoolconsoleapp.ui.dto;

public record StudentDto(
        Long id,
        String firstName,
        String lastName,
        Long groupId
) {
    public StudentDto() {
        this(null, null, null, null);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Long id;
        private String firstName;
        private String lastName;
        private Long groupId;

        public Builder id(Long id) {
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

        public Builder groupId(Long groupId) {
            this.groupId = groupId;
            return this;
        }

        public StudentDto build() {
            return new StudentDto(id, firstName, lastName, groupId);
        }
    }
}
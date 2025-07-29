package ua.foxminded.schoolconsoleapp.ui.dto;

public record CourseDto(
        Long id,
        String name,
        String description

) {
    public CourseDto() {
        this(null, null, null);
    }

    public static Builder builder() {
        return new Builder();
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public static class Builder {
        private Long id;
        private String name;
        private String description;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public CourseDto build() {
            return new CourseDto(id, name, description);
        }
    }
}
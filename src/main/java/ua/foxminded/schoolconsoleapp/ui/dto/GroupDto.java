package ua.foxminded.schoolconsoleapp.ui.dto;

public record GroupDto(
        Long id,
        String name
) {
    public GroupDto() {
        this(null, null);
    }

    public static GroupDto.Builder builder() {
        return new GroupDto.Builder();
    }

    public static class Builder {
        private Long id;
        private String name;

        public GroupDto.Builder id(Long id) {
            this.id = id;
            return this;
        }

        public GroupDto.Builder name(String name) {
            this.name = name;
            return this;
        }

        public GroupDto build() {
            return new GroupDto(id, name);
        }
    }
}
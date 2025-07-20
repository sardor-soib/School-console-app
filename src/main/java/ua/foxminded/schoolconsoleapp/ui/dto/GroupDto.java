package ua.foxminded.schoolconsoleapp.ui.dto;

import ua.foxminded.schoolconsoleapp.dao.entity.GroupEntity;

/**
 * DTO for {@link GroupEntity}
 */
public class GroupDto {
    private final long id;
    private final String name;

    public GroupDto(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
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

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" +
                "id = " + id + ", " +
                "name = " + name + ")";
    }

    public static class Builder {
        private long id;
        private String name;

        public Builder id(long id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public GroupDto build() {
            return new GroupDto(this);
        }
    }
}
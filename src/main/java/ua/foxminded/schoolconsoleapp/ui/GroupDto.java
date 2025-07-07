package ua.foxminded.schoolconsoleapp.ui;

/**
 * DTO for {@link ua.foxminded.schoolconsoleapp.dao.Group}
 */
public class GroupDto {
    private final int id;
    private final String name;

    public GroupDto(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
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
}
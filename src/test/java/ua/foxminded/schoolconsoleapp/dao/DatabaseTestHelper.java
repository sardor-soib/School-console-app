package ua.foxminded.schoolconsoleapp.dao;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.Reader;
import java.io.StringReader;
import java.sql.Connection;

import org.apache.ibatis.jdbc.ScriptRunner;
import org.h2.jdbcx.JdbcDataSource;

public class DatabaseTestHelper {

    private DatabaseTestHelper() {
        throw new IllegalStateException("Utility class");
    }
    
    public static void setDataSource() {
    	
    	JdbcDataSource testDataSource = new JdbcDataSource();
		testDataSource.setURL("jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1");
		testDataSource.setUser("sa");
		testDataSource.setPassword("");
		
		DatabaseManager.setDataSource(testDataSource);
	}

    public static void runSqlScript(String sql) {
        try (Connection connection = DaoFactory.getConnection();
             Reader reader = new StringReader(sql)) {

            ScriptRunner scriptRunner = new ScriptRunner(connection);
            scriptRunner.setLogWriter(null);
            scriptRunner.setSendFullScript(true); 
            scriptRunner.runScript(reader);

        } catch (Exception e) {
            throw new RuntimeException("Error running SQL script", e);
        }
    }

    public static void runSqlFile(String path) {
        try (Connection connection = DaoFactory.getConnection();
             BufferedReader reader = new BufferedReader(new FileReader(path))) {

            ScriptRunner scriptRunner = new ScriptRunner(connection);
            scriptRunner.setLogWriter(null);
            scriptRunner.runScript(reader);

        } catch (Exception e) {
            throw new RuntimeException("Error running SQL file: " + path, e);
        }
    }

    public static void clearAllTables() {
        String sql = String.join("\n",
            "DROP TABLE IF EXISTS students_courses;",
            "DROP TABLE IF EXISTS students;",
            "DROP TABLE IF EXISTS courses;",
            "DROP TABLE IF EXISTS groups;",
            "DROP SEQUENCE IF EXISTS courses_course_id_seq;",
            "DROP SEQUENCE IF EXISTS students_student_id_seq;",
            "DROP SEQUENCE IF EXISTS groups_group_id_seq;"
        );
        runSqlScript(sql);
    }

    public static void initCourses() {
    	String sql = String.join("\n",
    		    "CREATE TABLE courses (",
    		    "  course_id INT AUTO_INCREMENT PRIMARY KEY,",
    		    "  course_name VARCHAR(100),",
    		    "  course_description VARCHAR(255)",
    		    ");",
    		    "INSERT INTO courses (course_name, course_description) VALUES",
    		    "  ('Math', 'Mathematics Course'),",
    		    "  ('History', 'History Course');"
    		);
        runSqlScript(sql);
    }

    public static void initGroups() {
        String sql = String.join("\n",
            "CREATE TABLE IF NOT EXISTS groups (",
            "  group_id INT AUTO_INCREMENT PRIMARY KEY,",
            "  group_name VARCHAR(50)",
            ");",
            "INSERT INTO groups (group_name) VALUES ('AB-12'), ('CD-34');"
        );
        runSqlScript(sql);
    }

    public static void initStudents() {
        String sql = String.join("\n",
            "CREATE TABLE IF NOT EXISTS students (",
            "  student_id INT AUTO_INCREMENT PRIMARY KEY,",
            "  first_name VARCHAR(50),",
            "  last_name VARCHAR(50)",
            ");",
            "INSERT INTO students (first_name, last_name) VALUES",
            "  ('Alice', 'Smith'),",
            "  ('Bob', 'Johnson');"
        );
        runSqlScript(sql);
    }

    public static void initStudentsCourses() {
        String sql = String.join("\n",
            "CREATE TABLE IF NOT EXISTS students_courses (",
            "  student_id INT,",
            "  course_id INT,",
            "  PRIMARY KEY (student_id, course_id)",
            ");",
            "INSERT INTO students_courses (student_id, course_id) VALUES (1, 1), (2, 2);"
        );
        runSqlScript(sql);
    }


    public static void initAll() {
        clearAllTables();
        initCourses();
        initGroups();
        initStudents();
        initStudentsCourses();
    }
}

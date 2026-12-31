package software.ulpgc.katas.infraestructure;

import software.ulpgc.katas.architecture.Person;
import software.ulpgc.katas.architecture.PersonStore;
import software.ulpgc.katas.infraestructure.dialects.MySqlDialect;
import software.ulpgc.katas.infraestructure.dialects.SqliteDialect;

import java.sql.*;
import java.time.Instant;
import java.util.List;

public class Main {
    static void main() throws Exception {
        try (
                PersonStore source = new SqlPersonStore("jdbc:sqlite:db/sqlite/people.db", new SqliteDialect());
                PersonStore target = new SqlPersonStore("jdbc:mysql://localhost:3307/people?user=" +
                        System.getenv("MYSQL_USER") + "&password=" + System.getenv("MYSQL_PASSWORD"), new MySqlDialect());
        ) {
            target.write(source.read());
            List<Person> people = target.read();
            people.forEach(System.out::println);
        }
    }
}

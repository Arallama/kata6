package software.ulpgc.katas.infraestructure;

import software.ulpgc.katas.architecture.Person;
import software.ulpgc.katas.architecture.PersonStore;

import java.sql.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class SqlPersonStore implements PersonStore {
    private final Connection connection;
    private final Statement statement;
    private final PreparedStatement preparedStatement;
    private final SqlDialect sqlDialect;

    public SqlPersonStore(String connection, SqlDialect sqlDialect) throws SQLException {
        this.connection = DriverManager.getConnection(connection);
        this.connection.setAutoCommit(false);
        this.sqlDialect = sqlDialect;
        this.statement = this.connection.createStatement();
        this.preparedStatement = this.connection.prepareStatement(sqlDialect.updateRecord());
        this.initTables();
    }

    private void initTables() throws SQLException {
        this.statement.execute(sqlDialect.createTable());
    }

    @Override
    public Person read(int id) {
        try {
            return loadFrom(statement.executeQuery(sqlDialect.readRecord(id)));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private Person loadFrom(ResultSet resultSet) throws SQLException {
        return new Person(
                resultSet.getInt("id"),
                resultSet.getString("name"),
                Instant.ofEpochMilli(resultSet.getLong("birthday"))
        );
    }

    @Override
    public List<Person> read() {
        try {
            List<Person> list = new ArrayList<>();
            ResultSet resultSet = statement.executeQuery(sqlDialect.readRecords());
            while (resultSet.next())
                list.add(loadFrom(resultSet));
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void write(Person person) {
        try {
            save(person);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void save(Person person) throws SQLException {
        this.preparedStatement.setInt(1,person.id());
        this.preparedStatement.setString(2, person.name());
        this.preparedStatement.setLong(3,person.birthday().toEpochMilli());
        this.preparedStatement.execute();
    }

    @Override
    public void write(List<Person> people) {
        try {
            for (Person person: people) save(person);
            connection.commit();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(int id) {
        try {
            statement.execute(sqlDialect.deleteRecord(id));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void close() throws Exception {
        try {
            connection.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

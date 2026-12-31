package software.ulpgc.katas.infraestructure;

public interface SqlDialect {

    String createTable();

    String updateRecord();

    String deleteRecord(int id);

    default String readRecords() {
        return "SELECT * FROM PEOPLE";
    }

    default String readRecord(int id) {
        return readRecords() + " WHERE ID = " + id;
    }
}

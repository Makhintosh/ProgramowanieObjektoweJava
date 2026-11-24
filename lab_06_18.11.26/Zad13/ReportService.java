package Zad13;

public class ReportService {
    private Database database;

    public ReportService(Database database) {
        this.database = database;
    }

    public void generateReport() {
        String report = "Raport";
        database.save(report);
    }
}

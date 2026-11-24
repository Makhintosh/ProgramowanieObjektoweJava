package Zad14;

public class ReportService {
    private Storage storage;

    public ReportService(Storage storage) {
        this.storage = storage;
    }

    public void generateReport() {
        String report = "Raport";
        storage.save(report);
    }
}

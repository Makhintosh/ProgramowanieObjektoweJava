package Zad14;

public class Main {
    static void main(String[] args) {
        ReportService dbReportService = new ReportService(new DatabaseStorage());
        dbReportService.generateReport();

        ReportService fileReportService = new ReportService(new FileStorage());
        fileReportService.generateReport();

        ReportService consoleReportService = new ReportService(new ConsoleStorage());
        consoleReportService.generateReport();
    }
}

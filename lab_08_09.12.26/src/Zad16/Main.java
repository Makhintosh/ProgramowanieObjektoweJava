package Zad16;

public class Main {
    public static void main(String[] args) {
        ReservationService service = new ReservationService(5);
        int[] seatNumbers = {2, 2, 10};

        for (int seatNumber : seatNumbers) {
            try {
                service.reserve(seatNumber);
            } catch (InvalidSeatException | SeatAlreadyReservedException e) {
                System.out.println("Błąd: " + e.getMessage());
            }
        }

        // SeatAlreadyReservedException to przewidywalny błąd. Numer miejsca jest poprawny, ale stan systemu uniemożliwia rezerwację
    }
}

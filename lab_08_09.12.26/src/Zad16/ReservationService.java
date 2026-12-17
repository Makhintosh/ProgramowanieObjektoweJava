package Zad16;

public class ReservationService {
    private final Seat[] seats;

    public ReservationService(int numberOfSeats) {
        seats = new Seat[numberOfSeats];
        for (int i = 0; i < numberOfSeats; i++) {
            seats[i] = new Seat(i + 1);
        }
    }

    public void reserve(int seatNumber) throws SeatAlreadyReservedException {
        if (seatNumber < 1 || seatNumber > seats.length) {
            throw new InvalidSeatException("Niepoprawny numer miejsca: " + seatNumber);
        }

        Seat seat = seats[seatNumber - 1];
        if (seat.isReserved()) {
            throw new SeatAlreadyReservedException("Miejsce nr " + seatNumber + " jest już zajęte.");
        }

        seat.reserve();
        System.out.println("Zarezerwowano miejsce nr " + seatNumber + ".");
    }
}

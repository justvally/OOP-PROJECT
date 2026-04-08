package other;
public class Showtime {
    private static int showtimeCounter = 0;
    private int showtimeID;
    private Movie movie;
    private String date;
    private String start_Time;
    private String end_Time;
    private int hallNumber;
    private int available_Seats;

    public Showtime(String date, Movie movie, int hallNumber, String start_Time, String end_Time) {
        this.showtimeID = ++showtimeCounter;
        this.movie = movie;
        this.date = date;
        this.hallNumber = hallNumber;
        this.start_Time = start_Time;
        this.end_Time = end_Time;
        this.available_Seats = 50;
    }

    @Override
    public String toString() {
        return "Showtime ID: " + showtimeID + "\n" +
               "Date: " + date + "\n" +
               "Movie: " + movie.getTitle() + "\n" +
               "Hall: " + hallNumber + "\n" +
               "Start Time: " + start_Time + "\n" +
               "End Time: " + end_Time;
    }
    
    public int getShowtimeID() {
        return showtimeID;
    }

    public Movie getMovie() {
        return movie;
    }

    public String getDate() {
        return date;
    }

    public String getStartTime() {
        return start_Time;
    }

    public String getEndTime() {
        return end_Time;
    }

    public int getHallNumber() {
        return hallNumber;
    }

    public int getAvailableSeats() {
        return available_Seats;
    }

    public static int getShowtimeCounter() {
        return showtimeCounter;
    }

    public void setDate(String date) {
        if (date == null || date.trim().isEmpty()) {
            System.out.println("Date cannot be empty.");
            return;
        }
        this.date = date.trim();
    }   

    public void setStartTime(String start_Time) {
        if (start_Time == null || start_Time.trim().isEmpty()) {
            System.out.println("Start time cannot be empty.");
            return;
        }
        this.start_Time = start_Time.trim();
    }

    public void setEndTime(String end_Time) {
        if (end_Time == null || end_Time.trim().isEmpty()) {
            System.out.println("End time cannot be empty.");
            return;
        }
        this.end_Time = end_Time.trim();
    }

    public void setHallNumber(int hallNumber) {
        if (hallNumber <= 0) {
            System.out.println("Hall number must be a positive number.");
            return;
        }
        this.hallNumber = hallNumber;
    }

    public void setAvailableSeats(int available_Seats) {
        if (available_Seats < 0 || available_Seats > 50) {
            System.out.println("Available seats must be between 0 and 50.");
            return;
        }
        this.available_Seats = available_Seats;
    }

    public void setMovie(Movie movie) {
        if (movie == null) {
            System.out.println("Movie cannot be null.");
            return;
        }
        this.movie = movie;
    }

    public void book_Seat(int numberOfSeats) {
        if (available_Seats >= numberOfSeats) {
            available_Seats -= numberOfSeats;
            System.out.println(numberOfSeats + " seat(s) booked successfully! Remaining seats: " + getAvailableSeats());
        } else {
            System.out.println("No seats available for this showtime.");
        }
    }

    public void cancel_Booked_Seat() {
        if (available_Seats < 50) {
            available_Seats++;
            System.out.println("1 booked seat cancelled successfully! Remaining seats: " + getAvailableSeats());
        } else {
            System.out.println("No seat is booked for this showtime.");
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        
        Showtime other = (Showtime) obj;
        return this.showtimeID == other.showtimeID;
    }
}

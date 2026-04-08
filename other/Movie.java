package other;

public class Movie {
    private static int movieCounter = 0;
    private int movieID;
    private String title;
    private String genre;  
    private int duration;
    private double rating;
    private String director;

    public Movie(String title, String genre, int duration, double rating, String director) {
        this.movieID = ++movieCounter;
        this.title = title;
        this.genre = genre;
        this.duration = duration;
        this.rating = rating;
        this.director = director;
    }

    @Override
    public String toString() {
        return "--- Movie ID: " + movieID + " ---\n" +
               "Title: " + title + "\n" +
               "Genre: " + genre + "\n" +
               "Duration: " + duration + " minutes\n" +
               "Rating: " + rating + "/10\n" +
               "Director: " + director + "\n" +
               "--------------------" + "\n";
    }

    public int getMovieID() {
        return movieID;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public int getDuration() {
        return duration;
    }

    public double getRating() {
        return rating;
    }

    public String getDirector() {
        return director;
    }
    
    public static int getMovieCounter() {
        return movieCounter;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            System.out.println("Title cannot be empty.");
            return;
        }
        this.title = title;
    }

    public void setDuration(int duration) {
        if (duration <= 0) {
            System.out.println("Duration must be a positive number.");
            return;
        }
        this.duration = duration;
    }

    public void setRating(double rating) {
        if (rating < 0 || rating > 10) {
            System.out.println("Rating must be between 0 and 10.");
            return;
        }
        this.rating = rating;
    }

    public void setDirector(String director) {
        this.director = director;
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
        
        Movie other = (Movie) obj;
        return this.movieID == other.movieID;
    }
}



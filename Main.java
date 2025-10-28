public class Main {
    public static void main(String[] args) {
        Movie movie = new Movie();
        movie.setTitle("Harry Potter");
        movie.setReleaseYear(2001);
        
        System.out.println("Movie Info: " + movie.getMovieInfo());
    }
}
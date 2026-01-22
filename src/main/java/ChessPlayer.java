public class ChessPlayer extends Person {
    private int rating;

    public ChessPlayer(String firstName, String lastName, String phoneNumber, int rating) {
        super(firstName, lastName, phoneNumber);
        this.rating = rating;
    }

    public int getRating() {
        return rating;
    }

    public String toString() {
        return super.toString() + " Chess Rating: " + rating;
    }
}

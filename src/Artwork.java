public class Artwork {
    private String title;
    private int year;
    private double price;
    private Artist artist;

    public Artwork(String title, int year, double price, Artist artist) {
        this.title = title;
        this.year = year;
        this.price = price;
        this.artist = artist;
    }

    public double getPrice() {
        return price;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return "Artwork{title='" + title + "', year=" + year +
                ", price=" + price + ", artist=" + artist.getName() + "}";
    }
}

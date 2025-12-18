public class Main {
    public static void main(String[] args) {


        Artist artist1 = new Artist("Pablo Picasso", "Spanish", 1881);
        Artist artist2 = new Artist("Vincent van Gogh", "Dutch", 1853);

        Artwork artwork1 = new Artwork("Guernica", 1937, 2000000, artist1);
        Artwork artwork2 = new Artwork("Starry Night", 1889, 3000000, artist2);

        Gallery gallery = new Gallery("Modern Art Gallery", "Paris", 500);

        System.out.println(artist1);
        System.out.println(artist2);
        System.out.println(artwork1);
        System.out.println(artwork2);
        System.out.println(gallery);

        if (artwork1.getPrice() > artwork2.getPrice()) {
            System.out.println(artwork1.getTitle() + " is more expensive.");
        } else {
            System.out.println(artwork2.getTitle() + " is more expensive.");
        }
    }
}

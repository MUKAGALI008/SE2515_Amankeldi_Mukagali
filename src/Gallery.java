public class Gallery {
    private String name;
    private String location;
    private int capacity;

    public Gallery(String name, String location, int capacity) {
        this.name = name;
        this.location = location;
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return "Gallery{name='" + name + "', location='" + location +
                "', capacity=" + capacity + "}";
    }
}

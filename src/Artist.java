public class Artist {
    private String name;
    private String nationality;
    private int birthYear;

    public Artist(String name, String nationality, int birthYear) {
        this.name = name;
        this.nationality = nationality;
        this.birthYear = birthYear;
    }

    public String getName() {
        return name;
    }

    public String getNationality() {
        return nationality;
    }

    public int getBirthYear() {
        return birthYear;
    }

    @Override
    public String toString() {
        return "Artist{name='" + name + "', nationality='" + nationality +
                "', birthYear=" + birthYear + "}";
    }
}

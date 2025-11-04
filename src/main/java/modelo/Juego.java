package modelo;

public class Juego {
    private int id;
    private String title;
    private String developer;
    private String publisher;
    private String europe;
    private String japan;
    private String northAmerica;

    public Juego(int id, String title, String developer, String publisher, String europe, String japan, String northAmerica) {
        this.id = id;
        this.title = title;
        this.developer = developer;
        this.publisher = publisher;
        this.europe = europe;
        this.japan = japan;
        this.northAmerica = northAmerica;
    }

    public Juego(String title, String developer, String publisher, String europe, String japan, String northAmerica) {
        this.title = title;
        this.developer = developer;
        this.publisher = publisher;
        this.europe = europe;
        this.japan = japan;
        this.northAmerica = northAmerica;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDeveloper() { return developer; }
    public String getPublisher() { return publisher; }
    public String getEurope() { return europe; }
    public String getJapan() { return japan; }
    public String getNorthAmerica() { return northAmerica; }
}

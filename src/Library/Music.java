package Library;

public class Music extends Mediaitem {

    String album;
    String duration;
    int year;

    public String toString() {
        return "Title: " + title + "Author: " + author + "Album: " + album + "Year: " + year + "Duration: " + duration;
    }

    public Music(String title, String author, String album, int year, String duration) {
        super(title, author);
        this.album = album;
        this.year = year;
        this.duration = duration;

    }
}

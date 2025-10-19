package Library;

import java.util.GregorianCalendar;

public class Video extends Mediaitem {
    String resolution;
    String type;
    String duration;
    GregorianCalendar date;
    

    public String toString() {
        return "Title: " + title + " Author: " + author + " Resolution: " + resolution + " Type: " + type + " Duration "
                + duration;

    }

    public Video(String title, String author, String resolution, String type, String duration) {
        super(title, author);
        this.resolution = resolution;
        this.type = type;
        this.duration = duration;

    }

}

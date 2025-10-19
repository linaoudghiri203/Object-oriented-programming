


package Library;

public class Image extends Mediaitem {
    String location;
   
    String resolution;

    public String toString() {
        return "Title: " + title + "Author: " + author + "Location: " + location + "Resolution: " + resolution;
    }

    public Image(String title,String author, String location, String resolution) {
        super(title, author);
        this.location = location;
        this.resolution = resolution;
    }

}

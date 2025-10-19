package Library;

public class Text_documents extends Mediaitem {

    int pages;
    int edition;
    String type;

    public String toString() {
        return "Title: " + title + "Author: " + author + "Pages: " + pages + "Edition: " + edition + "Type: " + type;

    }

    public Text_documents(String title, String author, int pages, int edition, String type) {
        super(title, author);
        this.pages = pages;
        this.edition = edition;
        this.type = type;
    }

}
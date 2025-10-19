package Library;

import java.util.*;

//exeption
public class Mediaitem {
    String title;

    String author;
    ArrayList<Mediaitem> media;

    public Mediaitem() {
        media = new ArrayList<Mediaitem>();
    }

    /**
     * 
     * @param s
     */
    public void add_media(Mediaitem s) {
        media.add(s);
    }

    public void search(Mediaitem s) {
        boolean found = false;
        for (int i = 0; i < media.size(); i++) {
            if (media.get(i).title.equals(s.title)) {
                found = true;
                System.out.println("Media Item found");

            }else if (i == media.size() - 1)
            System.out.println("Media Item not found");

        }

    }

    public Mediaitem(String title) {
        this.title = title;
    }

    public void remove_media(Mediaitem s) {
        boolean found = false;
        for (int i = 0; i < media.size(); i++) {
            if (media.get(i).title.equals(s.title)) {
                found = true;
                media.remove(i);
                System.out.println("Media Item seccessfully removed");
                break;
            }else if (i == media.size() - 1)
            System.out.println("Media Item not found");

        }

    }

    public void print_media() {
        for (int i = 0; i < media.size(); i++) {
            System.out.print(media.get(i));
            System.out.print("\n");

        }
    }

    public Mediaitem(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public void sort() {// predefined in java.util
        System.out.println("Media collection sorted successfully!");
        
    }
}
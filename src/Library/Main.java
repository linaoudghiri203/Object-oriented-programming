package Library;

import java.util.InputMismatchException;

import java.util.*;

import Library.Enumuration.type;
import Person.Creator;
import Person.NormalUser;
import Person.Person;
import Person.Staff;

public class Main {

    /**
     * This code organizes a library for normal users who can check the mediadata
     * available, and give creators the ability to add or remove metadata while
     * staff can organize the metadat
     * 
     * @author Group 4
     */
    public static void main(String[] args) {

        type vid = type.VIDEOS;
        type mc = type.MUSICS;
        type td = type.TEXTDOCUMENTS;
        type img = type.IMAGES;
        Person normalUser = new Person();
        Mediaitem videoCollection = new Mediaitem();
        Mediaitem musicCollection = new Mediaitem();
        Mediaitem textdocCollection = new Mediaitem();
        Mediaitem imageCollection = new Mediaitem();
        Person Creator = new Person();
        Person staff = new Person();
        Scanner sc = new Scanner(System.in);
        int choice1;
        int choice4;
        int choice2, choice3 = 0;
        int choice5 = 0;
        int choice7;
        int choice8;
        int choice6, choice10;

        do {

            System.out.println("Welcome\nAre you\n1.User\n2.Staff\n3.Creator\n4.Exit");

            choice1 = sc.nextInt();

            do {

                if (choice1 == 1) {
                    System.out.println("Do you want to:\n1.Sign in\n2.Log in\n3.Exit");

                    choice5 = sc.nextInt();

                    if (choice5 == 1) {
                        System.out.println("ID: ");
                        int ID = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Username: ");
                        String username = sc.nextLine();
                        System.out.println("password: ");
                        String password = sc.nextLine();

                        Person u = new NormalUser(username, password);

                        normalUser.add_user(u);
                        System.out.println("User " + username + " was registerd successfully!");

                        System.out.println("1.log in\n2.exit");
                    }

                    choice2 = sc.nextInt();
                    if (choice2 == 1 || choice5 == 2) {
                        System.out.println("Username");
                        sc.nextLine();
                        String Username = sc.nextLine();
                        System.out.println("password:");
                        String password = sc.nextLine();
                        Person s = new NormalUser(Username, password);
                        boolean found = normalUser.log_in(s);

                        do {
                            if (found) {
                                System.out
                                        .println(
                                                "\n----Menu----\n1.Videos\n2.Music\n3.Text documents\n4.Image\n5.Exit");

                                choice3 = sc.nextInt();

                                if (choice3 == 1) {

                                    System.out.println("-------" + vid + "-------");

                                    Mediaitem data1 = new Video("Javatutoriel", "codetocode", "1400HD",
                                            "Tutoriel video", "20:30");
                                    Mediaitem data2 = new Video("Cookies recipe", "Thechef", "1400HD", "Cooking video",
                                            "20:30");

                                    videoCollection.add_media(data1);
                                    GregorianCalendar gc1 = new GregorianCalendar(2015, 11, 30);
                                    System.out.println("Date: " + gc1.getTime());
                                    videoCollection.add_media(data2);
                                    GregorianCalendar gc2 = new GregorianCalendar(2001, 01, 14);
                                    System.out.println("Date: " + gc2.getTime());
                                    videoCollection.print_media();

                                } else if (choice3 == 2) {

                                    System.out.println("-------" + mc + "-------");

                                    Mediaitem myMusic1 = new Music("7ARI", "vvs", "Omerta", 2023, "3:00");
                                    Mediaitem myMusic2 = new Music("Freeze Corleone", "scellé pt2", "LMF", 2020,
                                            "2:00");
                                    Mediaitem myMusic3 = new Music("Travis Scott", "Sicko mode", "Astroworld", 2018,
                                            "1:50");
                                    Mediaitem myMusic4 = new Music("Michael Jackson", "Beat it", "Thriller", 1982,
                                            "3:00");
                                    musicCollection.add_media(myMusic1);
                                    musicCollection.add_media(myMusic2);
                                    musicCollection.add_media(myMusic3);
                                    musicCollection.add_media(myMusic4);
                                    musicCollection.print_media();

                                } else if (choice3 == 3) {

                                    System.out.println("-------" + td + "-------");

                                    Mediaitem myDocument1 = new Text_documents("The Fault On Our Stars", "John Green",
                                            200,
                                            2, "Book");
                                    Mediaitem myDocument2 = new Text_documents(
                                            "Soccer: The Majesty of the Beautiful Game",
                                            "Hamza Idhammou", 3, 1, "Essay");
                                    Mediaitem myDocument3 = new Text_documents("Stop Telling Employees to Be Resilient",
                                            "Liz Fosslien and Mollie West Duffy", 23, 3, "Article");
                                    Mediaitem myDocument4 = new Text_documents("Oxford ", "Oxford", 960, 4,
                                            "Dictionnary");
                                    textdocCollection.add_media(myDocument1);
                                    textdocCollection.add_media(myDocument2);
                                    textdocCollection.add_media(myDocument3);
                                    textdocCollection.add_media(myDocument4);
                                    textdocCollection.print_media();

                                } else if (choice3 == 4) {

                                    System.out.println("-------" + img + "-------");

                                    Mediaitem myImage1 = new Image("Ethereal Sunset", "Jessica Waters",
                                            "Big Sur, California", "5184x3456");
                                    Mediaitem myImage2 = new Image("Run for Cover", "Future Noise",
                                            "Rotterdam,Netherlands",
                                            "1920x1080");
                                    Mediaitem myImage3 = new Image("The Omega", "Sefa Vlaarkamp", "Antwerp,Belgium",
                                            "6000x4000");
                                    Mediaitem myImage4 = new Image("Reflections", "Jorrit Popkema",
                                            "Scottish Highlands",
                                            "1920x1080");
                                    imageCollection.add_media(myImage1);
                                    imageCollection.add_media(myImage2);
                                    imageCollection.add_media(myImage3);
                                    imageCollection.add_media(myImage4);
                                    imageCollection.print_media();
                                }
                            }

                        } while (choice3 != 5);

                    }
                } else if (choice1 == 2) {
                    Person staff1 = new Staff("hamza bennani", "hamza1234");
                    Person staff2 = new Staff("reda benseddik", "reda123");
                    Person staff3 = new Staff("aymen hamid", "aymen123");
                    staff.add_user(staff1);
                    staff.add_user(staff2);
                    staff.add_user(staff3);
                    System.out.println("Username");
                    sc.nextLine();
                    String Username = sc.nextLine();
                    System.out.println("password:");
                    String password = sc.nextLine();
                    Person stf = new Staff(Username, password);
                    boolean found = Creator.log_in(stf);
                    if (found) {
                        do {
                            System.out.println("Do you want to:\n1.Search for media\n2.Organize media\n3.EXIT");
                            choice10 = sc.nextInt();
                            if (choice10 == 1) {
                                System.out.println(
                                        "What type of media you want to search for:\n1." + vid + "\n2." + mc + "\n3."
                                                + td + "\n4." + img);
                                try{
                                int choice11 = sc.nextInt();
                                switch (choice11) {
                                    case 1:
                                        System.out.println("Enter the title of the video you want to find");
                                        sc.nextLine();
                                        String title = sc.nextLine();

                                        Mediaitem videotoremove = new Mediaitem(title);
                                        videoCollection.search(videotoremove);

                                        videoCollection.print_media();

                                        break;
                                    case 2:
                                        System.out.println("Enter the title of the music you want to find");
                                        sc.nextLine();
                                        String title2 = sc.nextLine();

                                        Mediaitem musictoremove = new Mediaitem(title2);
                                        musicCollection.search(musictoremove);

                                        musicCollection.print_media();

                                        break;
                                    case 3:
                                        System.out.println("Enter the title of the text document you want to find");
                                        sc.nextLine();
                                        String title3 = sc.nextLine();


                                        Mediaitem texttoremove = new Mediaitem(title3);
                                        textdocCollection.search(texttoremove);
                                        textdocCollection.print_media();

                                        break;
                                    case 4:
                                        System.out.println("Enter the title of the image you want to find");
                                        sc.nextLine();
                                        String title4 = sc.nextLine();

                                        Mediaitem imagetoremove = new Mediaitem(title4);
                                        imageCollection.search(imagetoremove);
                                        imageCollection.print_media();

                                        break;
                                    default:
                                        System.out.println("Unvalid choice!");
                                }
                            }catch(InputMismatchException e) {
                                System.out.println("Please enter a valid integer.");
                                sc.nextLine();
                            }

                            }
                            if (choice10 == 2) {
                                System.out.println(
                                        "What type of media you want to organize:\n1." + vid + "\n2." + mc + "\n3."
                                                + td + "\n4." + img);
                                                try{
                                int choice9 = sc.nextInt();
                                switch (choice9) {
                                    case 1:
                                        videoCollection.sort();
                                        videoCollection.print_media();
                                        break;
                                    case 2:
                                        musicCollection.sort();
                                        musicCollection.print_media();
                                        break;
                                    case 3:
                                        textdocCollection.sort();
                                        textdocCollection.print_media();
                                        break;
                                    case 4:
                                        imageCollection.sort();
                                        imageCollection.print_media();
                                        break;
                                    default:
                                        System.out.println("Unvalid choice!");
                                }
                            }catch(InputMismatchException e) {
                                System.out.println("Please enter a valid integer.");
                                sc.nextLine();
                            }
                            }
                        } while (choice10 != 3);

                    }

                } else if (choice1 == 3) {

                    Person crt1 = new Creator("lina oudghiri", "lina1234");
                    Person crt2 = new Creator("Saad abdellaoui", "saad1234");
                    Person crt3 = new Creator("Hamza idhammou", "hamza1234");
                    Person crt4 = new Creator("Hamza singri", "hamza123");
                    Creator.add_user(crt1);
                    Creator.add_user(crt2);
                    Creator.add_user(crt3);
                    Creator.add_user(crt4);
                    System.out.println("Username");
                    sc.nextLine();
                    String Username = sc.nextLine();
                    System.out.println("password:");
                    String password = sc.nextLine();
                    Person crt = new Creator(Username, password);
                    boolean found = Creator.log_in(crt);
                    if (found) {
                        do {
                            System.out.println("Do you want to:\n1.Add mediaitem\n2.Remove mediaitem\n3.EXIT");

                            choice6 = sc.nextInt();
                            if (choice6 == 1) {
                                System.out.println("What type of media you want to add:\n1." + vid + "\n2." + mc
                                        + "\n3." + td + "\n4." + img);
                                try {
                                    choice7 = sc.nextInt();

                                    switch (choice7) {
                                        case 1:
                                            System.out.println("Enter the Title of the new video");
                                            sc.nextLine();
                                            String title1 = sc.nextLine();
                                            System.out.println("Enter the Author of the new video");
                                            String author1 = sc.nextLine();
                                            System.out.println("Enter the the resolution of your choice");
                                            String resolution = sc.nextLine();
                                            System.out.println("Enter the type of your video");
                                            String type = sc.nextLine();
                                            System.out.println("Enter the duration of the new video (minutes:seconds)");
                                            String duration1 = sc.nextLine();
                                            Mediaitem vd = new Video(title1, author1, resolution, type, duration1);
                                            videoCollection.add_media(vd);
                                            videoCollection.print_media();
                                            break;
                                        case 2:
                                            System.out.println("Enter the Title of the new music");
                                            sc.nextLine();
                                            String title2 = sc.nextLine();
                                            System.out.println("Enter the Author of the new music");
                                            String author2 = sc.nextLine();
                                            System.out.println("Enter the Album where you want to add your music");
                                            String album = sc.nextLine();
                                            System.out.println("Enter the year");
                                            int year = sc.nextInt();
                                            System.out.println("Entre the duration of the new music (minutes:seconds)");
                                            String duration2 = sc.nextLine();
                                            Mediaitem music = new Music(title2, author2, album, year, duration2);
                                            musicCollection.add_media(music);
                                            musicCollection.print_media();

                                            break;
                                        case 3:
                                            System.out.println("Enter the Title of your text");
                                            sc.nextLine();
                                            String title3 = sc.nextLine();
                                            System.out.println("Enter the Author of the new music");
                                            String author3 = sc.nextLine();
                                            System.out.println("How many pages are on the text document");
                                            int pages = sc.nextInt();
                                            System.out.println("Enter the edition");
                                            int edition = sc.nextInt();
                                            System.out.println("Entre the type of the text document)");
                                            String text_type = sc.nextLine();
                                            Mediaitem text = new Text_documents(title3, author3, pages, edition,
                                                    text_type);
                                            textdocCollection.add_media(text);
                                            textdocCollection.print_media();
                                            break;
                                        case 4:
                                            System.out.println("Enter the Title of the image");
                                            sc.nextLine();
                                            String title4 = sc.nextLine();
                                            System.out.println("Enter the name of the photographer");
                                            String author4 = sc.nextLine();
                                            System.out.println("Enter the location where the image was taken");
                                            String location = sc.nextLine();

                                            System.out.println("Enter the resolution of your choice");
                                            String image_resolution = sc.nextLine();
                                            Mediaitem imge = new Image(title4, author4, location, image_resolution);
                                            imageCollection.add_media(imge);
                                            imageCollection.print_media();
                                            break;
                                        default:
                                            System.out.println("unvalid choice!");

                                    }
                                } catch (InputMismatchException e) {
                                    System.out.println("Please enter a valid integer.");
                                    sc.nextLine();
                                }

                            } else if (choice6 == 2) {
                                
                                System.out.println("What type of media you want to remove:\n1." + vid + "\n2." + mc
                                        + "\n3." + td + "\n4." + img);
                                try{
                                choice8 = sc.nextInt();
                                switch (choice8) {
                                    case 1:
                                        System.out.println("Enter the title of the video you want to remove");
                                        sc.nextLine();
                                        String title = sc.nextLine();

                                        Mediaitem videotoremove = new Mediaitem(title);
                                        videoCollection.remove_media(videotoremove);

                                        videoCollection.print_media();
                                        break;
                                    case 2:
                                        System.out.println("Enter the title of the music you want to remove");
                                        sc.nextLine();
                                        String title2 = sc.nextLine();

                                        Mediaitem musictoremove = new Mediaitem(title2);
                                        musicCollection.remove_media(musictoremove);

                                        musicCollection.print_media();

                                        break;
                                    case 3:
                                        System.out.println("Enter the title of the text document you want to remove");
                                        sc.nextLine();
                                        String title3 = sc.nextLine();

                                        Mediaitem texttoremove = new Mediaitem(title3);
                                        textdocCollection.remove_media(texttoremove);
                                        textdocCollection.print_media();

                                        break;
                                    case 4:
                                        System.out.println("Enter the title of the image you want to remove");
                                        sc.nextLine();
                                        String title4 = sc.nextLine();

                                        Mediaitem imagetoremove = new Mediaitem(title4);
                                        imageCollection.remove_media(imagetoremove);
                                        imageCollection.print_media();

                                        break;
                                    default:
                                        System.out.println("Unvalid choice!");
                                }
                            }catch(InputMismatchException e) {
                                System.out.println("Please enter a valid integer.");
                                sc.nextLine();
                            }

                            }
                        } while (choice6 != 3);

                    }

                }

            } while (choice5 != 3 && choice3 != 5);
        } while (choice1 != 4);

        sc.close();
    }
}

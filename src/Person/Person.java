
package Person;

import java.util.*;

public class Person {
    String Username;
    int ID;
    String Password;
    static ArrayList<Person> UList;

    static ArrayList<String> usernames = new ArrayList<String>();

    public Person() {
        UList = new ArrayList<Person>();
    }

    public String getUsername() {
        return Username;
    }

    public void setUsername(String username) {
        Username = username;
    }

    public int getID() {
        return ID;
    }

    public void setID(int iD) {
        ID = iD;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String password) {
        Password = password;
    }

    public Person(String username, int iD, String password) {
        Username = username;
        ID = iD;
        Password = password;
    }

    public Person(String username, String password) {
        Username = username;
        Password = password;
    }

    public void add_user(Person s) {
        UList.add(s);
        usernames.add(s.getUsername());
    }

    public boolean log_in(Person s) {
        boolean found = false;
        

        for (int i = 0; i < UList.size(); i++) {
            if (UList.get(i).Username.equals(s.Username) && UList.get(i).Password.equals(s.Password)) {
                found = true;
                System.out.println("Login successful!");
                break;
            } else if (i == UList.size() - 1)
                System.out.println("Login failed. Invalid data or user not registered");

        }

        return found;

    }
}
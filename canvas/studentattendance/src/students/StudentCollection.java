/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package students;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

/**
 *
 * @author User
 */
public class StudentCollection {

    //data structure
    private static List<Student> students;

    public StudentCollection() {
        students = new LinkedList<>();
    }

    public ListIterator<Student> getStudents() {
        return students.listIterator();
    }

    public boolean addStudent(Student stud) {
        if (!students.contains(stud)) {
            students.add(stud);
            return true;
        }
        return false;
    }

    public void removeStudent(String name) {
        Student stud = new Student(name);
        students.remove(stud);
    }

    public void editStudent(String name, Student new_stud) {
        ListIterator<Student> iter = students.listIterator();
        while (iter.hasNext()) {
            Student stud = iter.next();
            if (stud.getName().equals(name)) {
                iter.set(new_stud);
            }
        }
    }

    public List<Student> search(double gpa) {
        ListIterator<Student> iter = students.listIterator();
        List<Student> results = new ArrayList<>();

        while (iter.hasNext()) {
            Student stud = iter.next();
            if (stud.getGpa() >= gpa) {
                results.add(stud);

            }
        }
        return results;
    }

    //natural ordering
    public void sortStudents() {
        Collections.sort(students);
    }

    public void sortStudentsDescending() {
        Collections.sort(students, Collections.reverseOrder());
    }

    public void sortStudents(Comparator<Student> comp) {
        Collections.sort(students, comp);

    }

    public boolean findStudent(Student stud) {
        Collections.sort(students);
        int index = Collections.binarySearch(students, stud);
        if (index >= 0) {
            return true;
        }
        return false;

    }

    public void findStudent(Student stud, Comparator<Student> comp) {
        Collections.sort(students, comp);
        int index = Collections.binarySearch(students, stud, comp);
        if (index >= 0) {
            System.out.println("found");
        } else {
            System.out.println("not found");
        }

    }

    public String toString() {
        String str = "";
        ListIterator<Student> iter = students.listIterator();
        while (iter.hasNext()) {
            Student stud = iter.next();
            str += stud.toString();
            str += "\n";
        }

        return str;
    }

    public static void main(String args[]) {
        StudentCollection coll = new StudentCollection();
        Student stud0 = new Student("toto", 4.0);
        Student stud1 = new Student("riri", 4.0);
        Student stud2 = new Student("foo", 3.0);
        Student stud3 = new Student("zulu", 3.9);
        coll.addStudent(stud0);
        coll.addStudent(stud1);
        coll.addStudent(stud2);
        coll.addStudent(stud3);
        System.out.println(coll.toString());

        coll.sortStudents(new StudentGPAComparator());
        coll.sortStudents(new StudentNameComparator());
        System.out.println(coll.toString());

    }

}

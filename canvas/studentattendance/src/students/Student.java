/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package students;

/**
 *
 * @author mourhir
 */
public class Student implements Comparable<Student> {

    private String name;
    private double gpa;

    public Student(String name) {
        this.name = name;
    }

    public Student(String name, double gpa) {
        this(name);
        this.gpa = gpa;
    }

    /**
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return the gpa
     */
    public double getGpa() {
        return gpa;
    }

    /**
     * @param gpa the gpa to set
     */
    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    @Override
    public boolean equals(Object obj) {
        return (obj != null
                && obj instanceof Student
                && ((Student) obj).getName().equals(this.getName()));
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

    @Override
    public String toString() {
        return name + ", " + gpa;
    }

    @Override
    public int compareTo(Student stud) {
        return (this.name.compareTo(stud.name));
    }

//    @Override
//    public int compareTo(Student stud) {
//        if (this.gpa < stud.getGpa()) {
//            return -1;
//        }
//        if (this.gpa > stud.getGpa()) {
//            return 1;
//        }
//        return 0;
//    }
}

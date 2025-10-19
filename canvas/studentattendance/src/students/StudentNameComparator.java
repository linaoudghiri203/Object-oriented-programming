/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package students;

import java.util.Comparator;

/**
 *
 * @author User
 */
public class StudentNameComparator implements Comparator<Student> {

    public int compare(Student stud1, Student stud2) {
        return (stud1.getName().compareTo(stud2.getName()));
    }
}

package practice5;

import java.util.Comparator;

//реализация Comparator для сортировки по GPA
public class SortingStudentsByGPA implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        //по убыванию
        if (s1.getGpa() < s2.getGpa()) return 1;
        else if (s1.getGpa() > s2.getGpa()) return -1;
        else return 0;
    }
}
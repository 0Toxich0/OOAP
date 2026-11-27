package practice5;

//реализация Comparable
public class Student implements Comparable<Student> {
    private String name;
    private int idNumber;
    private double gpa;

    public Student(String name, int idNumber, double gpa) {
        this.name = name;
        this.idNumber = idNumber;
        this.gpa = gpa;
    }

    public int getIdNumber() { return idNumber; }
    public double getGpa() { return gpa; }
    public String getName() { return name; }

    //сортировка по ID
    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.idNumber, other.idNumber);
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', id=" + idNumber + ", gpa=" + gpa + "}";
    }
}
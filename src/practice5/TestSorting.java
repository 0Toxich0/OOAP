package practice5;

public class TestSorting {
    public static void main(String[] args) {
        //массив студентов
        Student[] students = {
                new Student("Иванов", 3, 4.5),
                new Student("Петров", 1, 3.8),
                new Student("Сидоров", 4, 5.0),
                new Student("Смирнов", 2, 4.2)
        };

        System.out.println("Исходный массив:");
        printArray(students);

        //1
        Sorting.insertionSort(students);
        System.out.println("\nСортировка вставками (по ID):");
        printArray(students);

        //2
        SortingStudentsByGPA gpaComparator = new SortingStudentsByGPA();
        Sorting.quickSort(students, 0, students.length - 1, gpaComparator);
        System.out.println("\nБыстрая сортировка (по GPA, по убыванию):");
        printArray(students);

        //3
        Student[] list1 = { new Student("A", 10, 4.0), new Student("C", 30, 3.5) };
        Student[] list2 = { new Student("B", 20, 4.8), new Student("D", 40, 3.9) };

        //объединение в один массив
        Student[] combined = new Student[list1.length + list2.length];
        System.arraycopy(list1, 0, combined, 0, list1.length);
        System.arraycopy(list2, 0, combined, list1.length, list2.length);

        //сортировка слиянием
        Sorting.mergeSort(combined, 0, combined.length - 1);
        System.out.println("\nСортировка слиянием (объединенный список по ID):");
        printArray(combined);
    }

    private static void printArray(Student[] arr) {
        for (Student s : arr) {
            System.out.println(s);
        }
    }
}
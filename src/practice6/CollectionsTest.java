package practice6;

import java.util.ArrayList;
import java.util.LinkedList;

public class CollectionsTest {
    public static void main(String[] args) {
        //1
        System.out.println("--- Тест ArrayList ---");
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("Германия");
        arrayList.add("Франция");
        arrayList.add(1, "Италия");

        System.out.println("Элемент по индексу 1: " + arrayList.get(1));
        arrayList.set(1, "Дания");
        System.out.println("Размер списка: " + arrayList.size());
        for (String s : arrayList) {
            System.out.println(s);
        }
        arrayList.remove("Германия");

        //2
        System.out.println("\n--- Тест LinkedList ---");
        LinkedList<String> linkedList = new LinkedList<>();
        linkedList.add("Германия");
        linkedList.add("Франция");
        linkedList.addFirst("Испания"); // Добавляем в начало
        linkedList.addLast("Великобритания"); // Добавляем в конец

        System.out.println("Первый элемент: " + linkedList.getFirst());
        System.out.println("Последний элемент: " + linkedList.getLast());

        linkedList.removeFirst();
        linkedList.removeLast();
        System.out.println("После удаления первого и последнего:");
        for (String s : linkedList) {
            System.out.println(s);
        }
    }
}
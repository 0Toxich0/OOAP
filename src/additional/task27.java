package additional;

import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Random;
import java.util.Set;

public class task27 {
    //размер таблицы (простое число) и множитель для полиномиального хеша
    private static final int HASHTAB_SIZE = 71;
    private static final int HASHTAB_MUL = 31;

    //узел односвязного списка для разрешения методом цепочек
    private static class ListNode {
        String key;
        int value;
        ListNode next;

        ListNode(String key, int value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    private ListNode[] table;

    //инициализация пустого массива бакетов
    public void hashtabInit() {
        table = new ListNode[HASHTAB_SIZE];
        for (int i = 0; i < HASHTAB_SIZE; i++) {
            table[i] = null;
        }
    }

    //хеш-индекс для строкового ключа
    public int hashtabHash(String key) {
        int h = 0;
        for (int i = 0; i < key.length(); i++) {
            h = h * HASHTAB_MUL + (int) key.charAt(i);
        }
        return Math.abs(h) % HASHTAB_SIZE;
    }

    //добавление пары (ключ значение) в таблицу
    public void hashtabAdd(String key, int value) {
        int index = hashtabHash(key);

        //если ключ есть в цепочке то перезапись значения
        for (ListNode node = table[index]; node != null; node = node.next) {
            if (node.key.equals(key)) {
                node.value = value;
                return;
            }
        }

        //если ключа нет вставляем новый узел в начало списка
        ListNode newNode = new ListNode(key, value);
        newNode.next = table[index];
        table[index] = newNode;
    }

    //поиск значения по ключу если не нашлось null
    public Integer hashtabLookup(String key) {
        int index = hashtabHash(key);
        for (ListNode node = table[index]; node != null; node = node.next) {
            if (node.key.equals(key)) {
                return node.value;
            }
        }
        return null;
    }

    //удаляем узел из цепочки по ключу
    public void hashtabDelete(String key) {
        int index = hashtabHash(key);
        ListNode prev = null;

        for (ListNode p = table[index]; p != null; p = p.next) {
            if (p.key.equals(key)) {
                if (prev == null) {
                    table[index] = p.next; //удаление первого элемента в ячейке
                } else {
                    prev.next = p.next;    //ссылка через удаляемый узел
                }
                return;
            }
            prev = p;
        }
    }

    public static void main(String[] args) {
        //задания 1-3 проверка работы хеш-таблицы на 10 элементах
        task27 ht = new task27();
        ht.hashtabInit();

        String[] keys = {
                "red", "blue", "green", "yellow", "black",
                "white", "pink", "gray", "orange", "brown"
        };
        for (int i = 0; i < keys.length; i++) {
            ht.hashtabAdd(keys[i], i + 1);
        }

        System.out.println("Поиск 'green': " + ht.hashtabLookup("green"));
        ht.hashtabDelete("green");
        System.out.println("Поиск 'green' после удаления: " + ht.hashtabLookup("green"));

        //задание 4 набор 10 уникальных чисел через set и перекладываем в priorityqueue
        Set<Integer> set = new HashSet<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        Random random = new Random();

        while (set.size() < 10) {
            int num = random.nextInt(50);
            if (set.add(num)) {
                pq.add(num);
            }
        }

        System.out.println("Очередь с приоритетом: " + pq);
        //достает 4 элемента с наивысшим приоритетом (самые маленькие числа)
        for (int i = 0; i < 4; i++) {
            System.out.println("Извлечено: " + pq.poll());
        }
    }
}

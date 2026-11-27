package additional;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class task28 {

    //задание 1 переводим hashset в treeset (элементы автоматически отсортируются)
    public static Set<String> convertToTreeSet(Set<String> hashSet) {
        return new TreeSet<>(hashSet);
    }

    //задание 2 словарь на 10 записей (фамилия имя)
    public static Map<String, String> createMap() {
        Map<String, String> map = new HashMap<>();
        map.put("Иванов", "Иван");
        map.put("Петров", "Петр");
        map.put("Сидоров", "Иван");
        map.put("Смирнов", "Алексей");
        map.put("Кузнецов", "Дмитрий");
        map.put("Попов", "Иван");
        map.put("Васильев", "Сергей");
        map.put("Соколов", "Алексей");
        map.put("Михайлов", "Андрей");
        map.put("Новиков", "Максим");
        return map;
    }

    //сколько людей в словаре имеют указанное имя
    public static int getSameFirstNameCount(Map<String, String> map, String name) {
        int count = 0;
        for (String value : map.values()) {
            if (value.equals(name)) {
                count++;
            }
        }
        return count;
    }

    //сколько людей в словаре имеют указанную фамилию
    public static int getSameLastNameCount(Map<String, String> map, String lastName) {
        int count = 0;
        for (String key : map.keySet()) {
            if (key.equals(lastName)) {
                count++;
            }
        }
        return count;
    }

    //задание 3 хеш-таблица с вещественными ключами (double)
    static class DoubleHashTable {
        private static final int TABLE_SIZE = 31;

        private static class Entry {
            double key;
            String value;
            Entry next;

            Entry(double key, String value) {
                this.key = key;
                this.value = value;
            }
        }

        private final Entry[] table = new Entry[TABLE_SIZE];

        //хеш-функция для вещественного числа по методу деления (по Седжвику)
        private int hash(double key) {
            return Math.abs(Double.hashCode(key)) % TABLE_SIZE;
        }

        public void put(double key, String value) {
            int idx = hash(key);
            for (Entry e = table[idx]; e != null; e = e.next) {
                if (Double.compare(e.key, key) == 0) {
                    e.value = value;
                    return;
                }
            }
            Entry newEntry = new Entry(key, value);
            newEntry.next = table[idx];
            table[idx] = newEntry;
        }

        public String get(double key) {
            int idx = hash(key);
            for (Entry e = table[idx]; e != null; e = e.next) {
                if (Double.compare(e.key, key) == 0) {
                    return e.value;
                }
            }
            return null;
        }
    }

    public static void main(String[] args) {
        //проверка задание 1
        Set<String> hashSet = new HashSet<>();
        hashSet.add("Banana");
        hashSet.add("Apple");
        hashSet.add("Orange");
        Set<String> treeSet = convertToTreeSet(hashSet);

        //проверка задание 2 (по методички вывод на экран и ввод с клавиатуры отключены)
        Map<String, String> map = createMap();
        int sameFirst = getSameFirstNameCount(map, "Иван");
        int sameLast = getSameLastNameCount(map, "Иванов");

        //проверка задание 3
        DoubleHashTable dht = new DoubleHashTable();
        dht.put(3.14, "Pi");
        dht.put(2.71, "Euler");
        String val = dht.get(3.14);
    }
}

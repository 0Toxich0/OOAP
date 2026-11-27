package practice6;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileTasks {
    public static void main(String[] args) {
        String fileName = "test.txt";
        Scanner scanner = new Scanner(System.in);

        // 1
        System.out.println("Задание 1: Введите текст для записи в файл:");
        String input1 = scanner.nextLine();
        try (FileWriter writer = new FileWriter(fileName, false)) {
            writer.write(input1);
            writer.flush();
            System.out.println("Запись выполнена.");
        } catch (IOException e) {
            System.out.println("Ошибка записи: " + e.getMessage());
        }

        // 2
        System.out.println("\nЗадание 2: Содержимое файла:");
        try (FileReader reader = new FileReader(fileName)) {
            int c;
            while ((c = reader.read()) != -1) {
                System.out.print((char) c);
            }
            System.out.println();
        } catch (IOException e) {
            System.out.println("Ошибка чтения: " + e.getMessage());
        }

        // 3
        System.out.println("\nЗадание 3: Введите новый текст для замены:");
        String input3 = scanner.nextLine();
        try (FileWriter writer = new FileWriter(fileName, false)) {
            writer.write(input3);
            System.out.println("Файл перезаписан.");
        } catch (IOException e) {
            System.out.println("Ошибка записи: " + e.getMessage());
        }

        // 4
        System.out.println("\nЗадание 4: Введите текст для добавления в конец:");
        String input4 = scanner.nextLine();
        try (FileWriter writer = new FileWriter(fileName, true)) {
            writer.write("\n" + input4);
            System.out.println("Текст добавлен.");
        } catch (IOException e) {
            System.out.println("Ошибка записи: " + e.getMessage());
        }

        scanner.close();
    }
}

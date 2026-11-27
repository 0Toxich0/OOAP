package additional;

import java.util.Scanner;

public class task29 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            return;
        }

        int n = scanner.nextInt();
        int roadsCount = 0;

        //матрица смежности размером nxn
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int cell = scanner.nextInt();
                //граф неориентированный поэтому только элементы выше главной диагонали
                if (j > i && cell == 1) {
                    roadsCount++;
                }
            }
        }

        System.out.println(roadsCount);
        scanner.close();
    }
}

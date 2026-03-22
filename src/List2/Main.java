package List2;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        test6();
    }

    public static void test1() {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        int k = 3;
        Task1<Integer> task1 = new Task1<>(list.iterator(), k);

        while(task1.hasNext()) {
            System.out.println(task1.next());
        }
    }

    public static void test2() {
        Task2 task2 = new Task2(6, 68);
        while(task2.hasNext()) {
            System.out.println(task2.next());
        }
    }

    public static void test3() {
        Task3 task3 = new Task3(100);
        while(task3.hasNext()) {
            System.out.println(task3.next());
        }
    }

    public static void test4() {
        Task4 task4 = new Task4(Arrays.asList(1, 2, 3, 4, 5, 11, 12).iterator(), Arrays.asList(6, 7, 8, 9, 10).iterator());
        while(task4.hasNext()) {
            System.out.println(task4.next());
        }
    }

    public static void test5() {
        Task5 task5 = new Task5(100);
        while(task5.hasNext()) {
            System.out.println(task5.next());
        }
    }

    public static void test6() {
        Integer[] tablica = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        Task6<Integer> task6 = new Task6<>(tablica);
        while(task6.hasNext()) {
            Integer val = task6.next();
            if(val == 4) {
                task6.remove();
            } else {
                System.out.println(val);
            }
        }
        for (int i = 0; i < tablica.length; i++) {
            System.out.print(tablica[i] + " ");
        }
    }

    public static void test7() {
        Integer[][] tablica = {{1, 2, 3}, {7, 8, 9, 1, 2, 3}, {}, {4, 5, 6}};
        Task7a<Integer> task7 = new Task7a<>(tablica);
        while(task7.hasNext()) {
            System.out.println(task7.next());
        }
    }

    public static void test7b() {
        Integer[][] tablica = {{1, 2, 3}, {7, 8, 9, 1, 2, 3}, {}, {4, 5, 6}};
        Task7b<Integer> task7 = new Task7b<>(tablica);
        while(task7.hasNext()) {
            System.out.println(task7.next());
        }
    }
}

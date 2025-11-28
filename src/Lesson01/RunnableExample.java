package Lesson01;

import java.util.List;

public class RunnableExample {
    public static void main(String[] args) {
        Runnable task1 = new CounterTask("Задача-A", 5);
        Runnable task2 = new CounterTask("Задача-Б", 3);

        Thread thread1 = new Thread(task1);
        Thread thread2 = new Thread(task2);

        thread1.setName("Рабочий-1");
        thread2.setName("Рабочий-2");

        thread1.start();
        thread2.start();

        Thread thread3 = new Thread(task1);
        thread3.setName("Рабочий-3");
        thread3.start();

    }
}

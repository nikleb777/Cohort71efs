package Lesson01;

public class ThreadExample {
    public static void main(String[] args) {
        System.out.println("Главный поток начинает работу");

        MyThread thread1 = new MyThread("Поток-1");
        MyThread thread2 = new MyThread("Поток-2");

        thread1.start();
        thread2.start();

        System.out.println("Главный поток продолжает свою работу");
    }

}

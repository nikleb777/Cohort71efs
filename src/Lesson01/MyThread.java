package Lesson01;

import javax.swing.plaf.TableHeaderUI;

public class MyThread extends Thread {
    private String threadName;

    public MyThread(String threadName) {
        this.threadName = threadName;
        setName(threadName);
    }

    @Override
    public void run() {
        System.out.println(threadName + "начал работу");

        for (int i = 0; i < 5; i++) {
            System.out.println(threadName + ":счетчик=" + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(threadName + "был прерван");
                e.printStackTrace();
            }
        }
        System.out.println(threadName + "завершил работу");
    }
}

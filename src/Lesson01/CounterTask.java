package Lesson01;

public class CounterTask implements Runnable {

    private String taskName;
    private int countTo;

    public CounterTask(String taskName, int countTo) {
        this.taskName = taskName;
        this.countTo = countTo;
    }

    @Override
    public void run() {
        System.out.println(taskName + "запущено в поток:" +
                Thread.currentThread().getName());

        for (int i = 0; i <= countTo; i++) {
            System.out.println(taskName + ":" + i + "/" + countTo);

            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                System.out.println(taskName + "прервана");
                Thread.currentThread().interrupt();
                return;
            }
        }
        System.out.println(taskName + "завершена");
    }
}

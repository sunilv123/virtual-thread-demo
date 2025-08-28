package legacy_thread.before_java21;

public class CustomRunnable implements Runnable{


    public static void main(String[] args) {
//        Runnable task = () -> System.out.println("Thread via Runnable");
//        new Thread(task).start();

        CustomRunnable customTask = new CustomRunnable();
        Thread thread = new Thread(customTask);
        thread.start();

    }

    @Override
    public void run() {
        System.out.println("Thread via Runnable");
    }
}

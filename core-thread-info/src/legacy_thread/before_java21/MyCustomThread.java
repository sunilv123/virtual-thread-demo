package legacy_thread.before_java21;

class MyCustomThread extends Thread {
    public void run() {
        System.out.println("Custom Thread via Thread class");
    }

    public static void main(String[] args) {
        new MyCustomThread().start();
    }
}
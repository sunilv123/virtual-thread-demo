package virtualthread;

public class VirtualThreadByThread {

    public static void main(String[] args) throws InterruptedException {

        Thread.Builder.OfVirtual vBuilder = Thread.ofVirtual().name("user_thread", 0);

        Thread thread1 = vBuilder.start(VirtualThreadByThread::handleUserRequest);
        Thread thread2 = vBuilder.start(VirtualThreadByThread::handleUserRequest);

        thread1.join();
        thread2.join();
        System.out.println("Ending thread...");
    }

    public static void handleUserRequest(){

        System.out.println("Starting thread..."+Thread.currentThread());

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Ending thread..."+Thread.currentThread());
    }

}

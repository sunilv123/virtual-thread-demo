package virtualthread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

public class VirtualThreadExecutor {

    public static void main(String[] args) throws InterruptedException {

        System.out.println("Starting main...");
        ThreadFactory factory = Thread.ofVirtual().name("user_thread", 0).factory();
       try(ExecutorService srv = Executors.newThreadPerTaskExecutor(factory)){
           srv.submit(VirtualThreadExecutor::handleUserRequest);
           srv.submit(VirtualThreadExecutor::handleUserRequest);
       }
        System.out.println("Ending main...");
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

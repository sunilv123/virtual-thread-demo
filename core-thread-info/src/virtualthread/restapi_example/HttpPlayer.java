package virtualthread.restapi_example;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.stream.IntStream;

public class HttpPlayer {

    private static final int NUM_USERS = 500;
    public static void main(String[] args) {
        long maxHeap = Runtime.getRuntime().maxMemory();
        long totalHeap = Runtime.getRuntime().totalMemory();

        System.out.println("Max Heap (-Xmx): " + (maxHeap / (1024 * 1024)) + " MB");
        System.out.println("Initial Heap (-Xms): " + (totalHeap / (1024 * 1024)) + " MB");

        ThreadFactory factory = Thread.ofVirtual().name("request-handler-", 0).factory();
      //  ThreadFactory factory = Thread.ofPlatform().name("request-handler-", 0).factory();

        try(ExecutorService service = Executors.newThreadPerTaskExecutor(factory)){
            IntStream.range(0, NUM_USERS).forEach(j-> {
             service.submit(new UserRequestHandler());
            });
        }catch (Exception e){
            e.printStackTrace();
        }

    }
}

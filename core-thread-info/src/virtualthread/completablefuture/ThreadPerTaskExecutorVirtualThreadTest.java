package virtualthread.completablefuture;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.stream.IntStream;

public class ThreadPerTaskExecutorVirtualThreadTest {

    private static final int NUM_USERS = 1;
    public static void main(String[] args) {

         ThreadFactory factory = Thread.ofVirtual().name("req-handler-", 0).factory();
         try(ExecutorService executor = Executors.newThreadPerTaskExecutor(factory)){

             IntStream.range(0, NUM_USERS).forEach(_ ->{
                 executor.submit(new UserRequestHandler());
             });
         }
    }

}

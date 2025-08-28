package virtualthread.restapi_example;

import jdk.jshell.spi.ExecutionControl;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

public class NetworkCaller {

    private final String callName;

    public NetworkCaller(String callName){
        this.callName = callName;
    }

    public String makeCall(int waitSec){
        System.out.println(callName +" BEG call "+Thread.currentThread());
        try {
//            URI uri = new URI("http://httpbin.org/delay/" + waitSec);
//            try(InputStream stream = uri.toURL().openStream()) {
//                return new String(stream.readAllBytes());
//            } catch (IOException e) {
//                throw new RuntimeException(e);
//            }
            Thread.sleep(Duration.ofSeconds(waitSec));
           return callName;
        }  catch (InterruptedException e) {
            throw new RuntimeException(e);
        }catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            System.out.println(callName + " END call " + Thread.currentThread());
        }

    }
}

Build spring boot
./gradlew clean build -x test   

Run best price book store
java -Xmx1024M --enable-preview \
-Dcom.sun.management.jmxremote \
-Dcom.sun.management.jmxremote.port=9010 \
-Dcom.sun.management.jmxremote.rmi.port=9010 \
-Dcom.sun.management.jmxremote.authenticate=false \
-Dcom.sun.management.jmxremote.ssl=false \
-Dcom.sun.management.jmxremote.local.only=false \
-Djava.rmi.server.hostname=127.0.0.1 \
-jar build/libs/bestpricebookstore-0.0.1-SNAPSHOT.jar

Run WONDER book store
nohup java -Xmx1024M --enable-preview -Dspring.profiles.active=mascot -jar build/libs/bookstore-0.0.1-SNAPSHOT.jar &

Run MASCOT book store
nohup java -Xmx1024M --enable-preview -Dspring.profiles.active=wonder -jar build/libs/bookstore-0.0.1-SNAPSHOT.jar &

check and kill port
lsof -i :8081
kill -9 <PID>

http://localhost:9090/api/v1/demo
VirtualThread[#157,tomcat-handler-106]/runnable@ForkJoinPool-1-worker-7

Project: Best Price Book Store

Create Rest API for the WONDER and MASCOT Book Stores
 Virtual Thread

Test this with Apache Benchmark (ab) tool
Create REST for the Best Price Book Store
  Virtual Thread
  StructuredTaskScope

Add timing info using scoped values

Test with apache benchmark(ab) tool:


Apapche benchmarking
brew services start httpd

ab -n 100000 -c 5000 -s 300 -r -l 'http://localhost:9090/virtualstore/book?name=The%20Poet'
-n → total number of requests

-c → concurrent requests (simulated users hitting at the same time)

-s Timeout in seconds for each request
-r Don’t exit on socket receive errors
-l Don’t calculate 95/99% confidence intervals

Increase limit of concurrent user
ulimit -n
ulimit -n 65535
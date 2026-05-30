import java.util.ArrayList;
import java.util.List;

public class VirtualThreadDemo {

    public static void main(String[] args)
            throws InterruptedException {

        long startTime =
                System.currentTimeMillis();

        List<Thread> threads =
                new ArrayList<>();

        for(int i = 1; i <= 100000; i++) {

            int threadNumber = i;

            Thread vt =
                    Thread.startVirtualThread(() -> {

                        System.out.println(
                                "Virtual Thread "
                                + threadNumber);

                    });

            threads.add(vt);
        }

        for(Thread t : threads) {

            t.join();

        }

        long endTime =
                System.currentTimeMillis();

        System.out.println(
                "\nTime Taken: "
                + (endTime - startTime)
                + " ms");
    }
}
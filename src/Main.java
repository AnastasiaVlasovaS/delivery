import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static final Map<Integer, Integer> sizeToFreq = new HashMap<>();
    private static final Object lock = new Object();

    public static void main(String[] args) {
        int numberOfRouters = 1000;
        ExecutorService executor = Executors.newFixedThreadPool(numberOfRouters);

        for (int i = 0; i < numberOfRouters; i++) {
            executor.submit(() -> {
                String route = generateRoute("RLRFM", 100);
                int countR = countOccurrences(route, 'R');
                updateFrequency(countR);
            });
        }

        executor.shutdown();
        while (!executor.isTerminated()) {

        }
        printResults();
    }

    public static String generateRoute(String letters, int length) {
        Random random = new Random();
        StringBuilder route = new StringBuilder();
        for (int i = 0; i < length; i++) {
            route.append(letters.charAt(random.nextInt(letters.length())));
        }
        return route.toString();
    }

    public static int countOccurrences(String str, char ch) {
        int count = 0;
        for (char c : str.toCharArray()) {
            if (c == ch) {
                count++;
            }
        }
            return count;
    }

    public static void updateFrequency(int count) {
        synchronized (lock) {
            sizeToFreq.put(count, sizeToFreq.getOrDefault(count, 0) + 1);
        }
    }

    public static void printResults() {
        int mostFrequentCount = -1;
        int mostFrequentSize = -1;

        for (Map.Entry<Integer, Integer> entry : sizeToFreq.entrySet()) {
            if (mostFrequentCount == -1 || entry.getValue() > mostFrequentCount) {
                mostFrequentCount = entry.getValue();
                mostFrequentSize = entry.getKey();
            }
        }
        System.out.println("Самое частое количество повторений" + mostFrequentSize
                + " (встретилось " + mostFrequentCount + " раз)");
        System.out.println("Другие размеры: ");

        for (Map.Entry<Integer, Integer> entry : sizeToFreq.entrySet()) {
            if (entry.getKey() != mostFrequentSize) {
                System.out.println(" - " + entry.getKey() + " (" + entry.getValue() + " раз");
            }
        }
    }
}
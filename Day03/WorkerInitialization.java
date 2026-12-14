import java.util.Arrays;

public class WorkerInitialization {

    public static void initWorkerIds(String[] workerIds, String prefix) {

        if (workerIds.length < 10000) {

            Arrays.setAll(workerIds,
                    i -> prefix + String.format("%03d", i));

        } else {

            Arrays.parallelSetAll(workerIds,
                    i -> prefix + String.format("%03d", i));
        }
    }

    public static void main(String[] args) {

        String[] workerIds = new String[10];

        initWorkerIds(workerIds, "worker-");

        System.out.println(Arrays.toString(workerIds));
    }
}
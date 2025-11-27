import java.util.Scanner;
import java.util.concurrent.CountDownLatch;

public class TarakansRace {

    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Put Number of Tarakans: ");
        int numTarakan = scanner.nextInt();

        System.out.print("Put Number of Iterations: ");
        int iteration = scanner.nextInt();

        CountDownLatch latch = new CountDownLatch(numTarakan);

        Tarakan[] tarakans = new Tarakan[numTarakan];

        for (int i = 0; i < numTarakan; i ++){
            tarakans[i] = new Tarakan(i + 1, iteration, latch);
            tarakans[i].start();
        }

        latch.await();

        for (Tarakan tarakan : tarakans){
            if (tarakan.isFinished()){
                System.out.println("Winner is Tarakan #" + tarakan.getNumber());
                break;
            }
        }
        scanner.close();
    }
}

import java.util.Random;
import java.util.concurrent.CountDownLatch;

public class Tarakan extends Thread{
    private final int number;
    private final int iteration;
    private boolean finished = false;
    private final CountDownLatch latch;

    public Tarakan(int number, int iteration, CountDownLatch latch) {
        this.number = number;
        this.iteration = iteration;
        this.latch = latch;
    }

    @Override
    public void run() {
        Random random = new Random();

        for (int i = 1; i < iteration; i++){
            System.out.println("Tarakan #" + number + " - Iteration " + i);
            try {
                Thread.sleep((2000)+ 3000);
            } catch (InterruptedException e){
                e.printStackTrace();
            }
        }
        finished = true;
        latch.countDown();
    }
    public boolean isFinished(){
        return finished;
    }
    public int getNumber(){
        return number;
    }
}

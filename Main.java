package Threads.Basicsofthreads;

public class main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("The creation of thread");
        Mythreads t = new Mythreads();
        t.start();
        for (int i = 1; i <= 3; i++) {
            t.join();
            System.out.println(i);
        }
    }
}
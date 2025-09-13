package Files_threads;

public class Deadlock{
    private final Object lock1 = new Object();
    private final Object lock2 = new Object();

    public void method1() {
        synchronized (lock1) {
            System.out.println(Thread.currentThread().getName() + " a acquis lock1");
            
            try {
                Thread.sleep(100); // Pause pour simuler un traitement
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            
            synchronized (lock2) {
                System.out.println(Thread.currentThread().getName() + " a acquis lock2");
                // Traitement avec les deux verrous
            }
        }
    }

    public void method2() {
        synchronized (lock2) {
            System.out.println(Thread.currentThread().getName() + " a acquis lock2");
            
            try {
                Thread.sleep(100); // Pause pour simuler un traitement
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            
            synchronized (lock1) {
                System.out.println(Thread.currentThread().getName() + " a acquis lock1");
                // Traitement avec les deux verrous
            }
        }
    }

    public static void main(String[] args) {
        Deadlock example = new Deadlock();
        
        Thread thread1 = new Thread(() -> {
            while (true) {
                example.method1();
            }
        }, "Thread-1");
        
        Thread thread2 = new Thread(() -> {
            while (true) {
                example.method2();
            }
        }, "Thread-2");
        
        thread1.start();
        thread2.start();
        
        System.out.println("Les threads ont été démarrés, un deadlock peut se produire...");
    }
}
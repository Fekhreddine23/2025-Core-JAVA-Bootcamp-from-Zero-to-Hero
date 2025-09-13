package Files_threads;

// Ressource partagée entre les threads
class SharedResource {
    private int data;
    private boolean available = false;

    // Producteur met une donnée
    public synchronized void produce(int value) {
        while (available) {
            try { wait(); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }
        data = value;
        available = true;
        System.out.println("Producteur a produit : " + data);
        notifyAll();
    }

    // Consommateur récupère la donnée
    public synchronized int consume() {
        while (!available) {
            try { wait(); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }
        System.out.println("Consommateur a consommé : " + data);
        available = false;
        notifyAll();
        return data;
    }
}

// Thread producteur
class Producer implements Runnable {
    private final SharedResource resource;

    public Producer(SharedResource resource) {
        this.resource = resource;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            resource.produce(i);
            try { Thread.sleep(500); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }
    }
}

// Thread consommateur
class Consumer implements Runnable {
    private final SharedResource resource;

    public Consumer(SharedResource resource) {
        this.resource = resource;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            resource.consume();
            try { Thread.sleep(800); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }
    }
}

public class interThreadCommunication {

    public static void main(String[] args) {
        final SharedResource sharedResource = new SharedResource();

        Thread producer = new Thread(new Producer(sharedResource));
        Thread consumer = new Thread(new Consumer(sharedResource));

        producer.start();
        consumer.start();
    }
}

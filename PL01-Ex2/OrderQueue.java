import java.util.concurrent.ConcurrentLinkedQueue;

public class OrderQueue {

    private final ConcurrentLinkedQueue<Order> queue = new ConcurrentLinkedQueue<>();

    public void addOrder(Order order) {
        queue.offer(order);
        System.out.println("Queue: Adicionado " + order + " | Tamanho da Queue: " + queue.size());
    }

    public Order removeOrder() throws InterruptedException {
        Order order;
        while ((order = queue.poll()) == null) {
            if (Thread.currentThread().isInterrupted()) {
                throw new InterruptedException();
            }
            Thread.sleep(50);
        }
        return order;
    }
}

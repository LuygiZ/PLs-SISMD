import java.util.LinkedList;

public class OrderQueue {
  
    private final LinkedList<Order> queue = new LinkedList<>();

    public synchronized void addOrder(Order order){
        queue.add(order);
        System.out.println("Queue: Adicionado " + order + " | Tamanho da Queue: " + queue.size());
        notify();
    }

    public synchronized Order removeOrder() throws InterruptedException{
        while (queue.isEmpty()) {
            wait();
        }
        return queue.removeFirst();
    }
}

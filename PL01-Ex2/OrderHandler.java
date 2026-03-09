public class OrderHandler implements Runnable{

    private final String name;
    private final OrderQueue queue;

    public OrderHandler(String name, OrderQueue queue){
        this.name = name;
        this.queue = queue;
    }

    @Override
    public void run(){
        while(!Thread.currentThread().isInterrupted()) {
            try {
                Order order = queue.removeOrder();
                System.out.println("[" + name + "] está com " + order);
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("[" + name + "] Acabou!");
    }   
}

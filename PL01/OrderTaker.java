public class OrderTaker implements Runnable{

    private final String name;
    private final OrderQueue queue;
    private final int ordersToCreate;

    private static int nextOrderId = 1;

    public OrderTaker(String name, OrderQueue queue, int ordersToCreate) {
        this.name = name;
        this.queue = queue;
        this.ordersToCreate = ordersToCreate;
    }

    @Override
    public void run() {
        for (int i = 0; i < ordersToCreate; i++) {
            int id;
            synchronized (OrderTaker.class) {
                id = nextOrderId++;
            }

            Order order = new Order(id);
            System.out.println("[" + name + "] A criar " + order);
            queue.addOrder(order);

            try {
                Thread.sleep(200); 
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("[" + name + "] Acabou de criar orders");
    }
    
}

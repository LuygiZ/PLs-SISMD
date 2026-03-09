package OrderQueue;

public class OrderTaker extends Thread{
    
    public static int orderNumber = 1;
    
    private int count=0;
    private int maxOrders;
    private OrderQueue orderQueue;
    
    public OrderTaker(int orderCount,OrderQueue orderQueue)
    {
        this.maxOrders = orderCount;
        this.orderQueue = orderQueue;
    }
    
    public void run()
    {
        Order order;
        while(count < maxOrders)
        {
            order = new Order(getOrderNumber());
            orderQueue.pushOrder(order);
            System.out.println(order.toString()+" criada por "+this.getName());
            count++;
            try
            {
                Thread.sleep(1000);
            }
            catch (InterruptedException e){}
        }
    }
    private static synchronized int getOrderNumber()
    {
        return orderNumber++;
        }
            
    }

public class Main {

    public static void main(String[] args) {
        final int TAKER_COUNT   = 3;
        final int ORDER_COUNT   = 3;
        final int HANDLER_COUNT = 2;

        OrderQueue queue = new OrderQueue();

        System.out.println("Inicializando...");
        System.out.println("Começando " + TAKER_COUNT + " threads de produção, " +
                "cada uma produzindo " + ORDER_COUNT + " pedidos.");
        for (int i = 0; i < TAKER_COUNT; i++) {
            Thread t = new Thread(new OrderTaker("Taker-" + (i + 1), queue, ORDER_COUNT));
            t.start();
        }

        System.out.println("Começando " + HANDLER_COUNT + " threads de tratamento.");
        for (int i = 0; i < HANDLER_COUNT; i++) {
            Thread h = new Thread(new OrderHandler("Handler-" + (i + 1), queue));
            h.start();
        }
    }
}

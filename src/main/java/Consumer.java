public class Consumer implements Runnable {

    private final ShoeWarehouse warehouse;

    private final int ordersToProcess;

    public Consumer(
            ShoeWarehouse warehouse,
            int ordersToProcess
    ) {

        this.warehouse = warehouse;
        this.ordersToProcess = ordersToProcess;
    }

    @Override
    public void run() {

        try {

            for (int i = 0; i < ordersToProcess; i++) {

                // Получаем заказ со склада
                Order order = warehouse.fulfillOrder();

                System.out.println(
                        Thread.currentThread().getName()
                                + " обработал заказ № "
                                + order.id()
                );
            }

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

        }
    }
}
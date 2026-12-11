import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ShoeWarehouse {

    public static final List<String> SHOE_TYPES = List.of(
            "Nike",
            "Adidas",
            "Puma",
            "Reebok",
            "New Balance"
    );

    private static final int CAPACITY = 3;

    // Реализация для задания № 2
    private final Queue<Order> orders = new ArrayDeque<>();

    // Реализация для задания № 3
    private final BlockingQueue<Order> executorOrders =
            new ArrayBlockingQueue<>(CAPACITY);

    private static final Order STOP =
            new Order(-1, "STOP", 0);

    private final ExecutorService processingExecutor =
            Executors.newSingleThreadExecutor();

    // Задание № 2: добавление заказа
    public synchronized void receiveOrder(Order order)
            throws InterruptedException {

        while (orders.size() >= CAPACITY) {
            wait();
        }

        orders.add(order);

        System.out.println("Заказ добавлен: " + order);

        notifyAll();
    }

    // Задание № 2: получение заказа
    public synchronized Order fulfillOrder()
            throws InterruptedException {

        while (orders.isEmpty()) {
            wait();
        }

        Order order = orders.remove();

        notifyAll();

        return order;
    }

    // Задание № 3: запуск обработки через ExecutorService
    public void startExecutorProcessing() {

        processingExecutor.submit(() -> {

            try {

                while (true) {

                    Order order = executorOrders.take();

                    if (order.id() == -1) {
                        break;
                    }

                    System.out.println(
                            "Обрабатывается заказ № " + order.id()
                    );

                    System.out.println(
                            "Тип обуви: " + order.shoeType()
                    );

                    System.out.println(
                            "Количество: " + order.quantity()
                    );

                    System.out.println(
                            "Заказ успешно обработан!"
                    );
                }

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

            }
        });
    }

    // Задание № 3: отправка заказа
    public void receiveOrderWithExecutor(Order order)
            throws InterruptedException {

        executorOrders.put(order);

        System.out.println(
                "Заказ отправлен на склад: " + order
        );
    }

    // Задание № 3: завершение пула
    public void shutdownExecutor()
            throws InterruptedException {

        executorOrders.put(STOP);

        processingExecutor.shutdown();

        if (!processingExecutor.awaitTermination(
                1, TimeUnit.MINUTES
        )) {

            processingExecutor.shutdownNow();
        }
    }
}
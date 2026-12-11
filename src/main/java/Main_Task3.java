import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main_Task3 {

    public static void main(String[] args)
            throws InterruptedException {

        // Создаём склад
        ShoeWarehouse warehouse = new ShoeWarehouse();


        // Запускаем обработку заказов
        warehouse.startExecutorProcessing();

        // Создаём пул производителя
        ExecutorService producerExecutor =
                Executors.newSingleThreadExecutor();

        // Количество заказов
        int orderCount = 10;

        // Создаём и отправляем заказы
        for (int i = 1; i <= orderCount; i++) {

            String shoeType =
                    ShoeWarehouse.SHOE_TYPES.get(
                            (i - 1) %
                                    ShoeWarehouse.SHOE_TYPES.size()
                    );

            Order order = new Order(
                    i,
                    shoeType,
                    10
            );

            // Отправляем задачу в пул производителя
            producerExecutor.submit(() -> {

                try {

                    warehouse.receiveOrderWithExecutor(order);

                } catch (InterruptedException e) {

                    Thread.currentThread().interrupt();

                }

            });
        }

        // Завершаем приём задач производителем
        producerExecutor.shutdown();

        // Ожидаем завершения производителя
        if (!producerExecutor.awaitTermination(
                1, TimeUnit.MINUTES
        )) {

            producerExecutor.shutdownNow();

            throw new IllegalStateException(
                    "Производитель не завершил работу"
            );
        }

        // Завершаем обработку заказов на складе
        warehouse.shutdownExecutor();

        System.out.println(
                "Все заказы успешно обработаны!"
        );
    }
}
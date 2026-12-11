public class Main_Task2 {

    public static void main(String[] args)
            throws InterruptedException {

        // Создаём склад
        ShoeWarehouse warehouse = new ShoeWarehouse();

        // Общее количество заказов
        int orderCount = 10;

        // Создаём производителя
        Thread producer = new Thread(
                new Producer(warehouse, orderCount),
                "Producer"
        );

        // Создаём первого потребителя
        Thread consumer1 = new Thread(
                new Consumer(warehouse, 5),
                "Consumer-1"
        );

        // Создаём второго потребителя
        Thread consumer2 = new Thread(
                new Consumer(warehouse, 5),
                "Consumer-2"
        );

        // Запускаем потребителей
        consumer1.start();
        consumer2.start();

        // Запускаем производителя
        producer.start();

        // Ожидаем завершения производителя
        producer.join();

        // Ожидаем завершения потребителей
        consumer1.join();
        consumer2.join();

        System.out.println(
                "Все заказы обработаны!"
        );
    }
}
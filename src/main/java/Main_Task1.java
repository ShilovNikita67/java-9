public class Main_Task1 {

    public static void main(String[] args) {

        // Создаём поток для чётных чисел
        Thread evenThread = new EvenThread();

        // Создаём поток для нечётных чисел
        Thread oddThread = new Thread(
                new OddRunnable()
        );

        // Запускаем первый поток
        evenThread.start();

        // Запускаем второй поток
        oddThread.start();

    }
}
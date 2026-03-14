public class DebugAnimals {
    public static void printThreadInfo(Animals animal) {
        System.out.println("Информация о потоке:");
        System.out.println("Имя животного: " + animal.getName());
        System.out.println("Приоритет: " + animal.getPriority());
        System.out.println("Состояние: " + animal.getState());
    }
    public static void monitorRace(Animals a1, Animals a2) {
        System.out.println("Начало мониторинга гонки");
        while (a1.isAlive() || a2.isAlive()) {
            System.out.println(a1.getName() + " состояние: " + a1.getState());

            System.out.println(a2.getName() + " состояние: " + a1.getState());

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println("Ошибка мониторинга");
            }
            System.out.println("Гонка завершена");
        }
    }
}

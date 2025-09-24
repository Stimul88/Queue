import java.util.List;
import java.util.PriorityQueue;


public class Main {
    public static void main(String[] args) throws InterruptedException {
        List<String> firstClients = List.of("Anya", "Sveta", "Olya", "Alexandra", "Ruslana", "Olesya", "Vika");

        PriorityQueue<String> firstClientsQueue = new PriorityQueue<>();

        firstClientsQueue.addAll(firstClients);


        while (!firstClientsQueue.isEmpty()) {
            String client = firstClientsQueue.poll();
            if (Math.random() < 0.5) { // проверка условия, которое срабатывает с 50% вероятностью
                firstClientsQueue.offer("a friend of " + client);

            } else {
                System.out.println("Друг " +  client + " не записался");
            }
//            Thread.sleep(1000);
            System.out.println(client + " сделал новый маникюр");
        }

    }
}

package vyuka.oop.adts;

public class QueuePractice {
    public static void main(String[] args) {
        StringQueue queue = new StringQueue();
        queue.enqueue("Test");
        queue.enqueue("Další");
        queue.enqueue();
        System.out.println(queue.peek());

        StringQueue roulette = new StringQueue();

        roulette.enqueue("Alice");
        roulette.enqueue("Bob");
        roulette.enqueue("Cecil");
        roulette.enqueue("Derek");
        roulette.enqueue("Elise");
        roulette.enqueue("Tobias");


        String onTurn;
        while (roulette.getSize() > 1) {
            //Ten kdo hraje, jde z fronty ven

            if (Math.random()>0.16) {
                roulette.enqueue(onTurn);
            }
        }
    }
}

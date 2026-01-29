package Lab5_QueueSystem;

public class Main {

    public static void main(String[] args) {
        ArrayQueueImpl<String> aQueue = new ArrayQueueImpl<String>();

        aQueue.enqueue("ali");
        aQueue.enqueue("mohmmmed");
        aQueue.enqueue("saleh");

        System.out.println("the front is :" + aQueue.front());

        while (!aQueue.isEmpty()) {
            System.out.println("element removed=" + aQueue.dequeue());
        }
    }
}

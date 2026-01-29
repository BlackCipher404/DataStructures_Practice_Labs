package Lab5_QueueSystem;
import Lab4_DoublyList.DoublyLinkedList;

public class DLinkedQueueImpl<E> implements QueueInterface<E> {
    DoublyLinkedList<E> dlist = new DoublyLinkedList<E>();

    @Override
    public boolean isEmpty() {
        return dlist.isEmpty();
    }

    @Override
    public int size() {
        return dlist.size();
    }

    @Override
    public void enqueue(E data) {
        dlist.addLast(data);
    }

    @Override
    public E front() {
        return dlist.getFirst();
    }

    @Override
    public E dequeue() {
        return dlist.removeFirst();
    }
}
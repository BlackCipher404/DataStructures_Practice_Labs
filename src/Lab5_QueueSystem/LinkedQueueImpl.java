package Lab5_QueueSystem;
// تأكدي من عمل import للحزم السابقة إذا كانت في مجلدات مختلفة
import Lab3_CircularList.*;

public class LinkedQueueImpl<E> implements QueueInterface<E> {
    // استخدمنا هنا نفس المنطق البرمجي الخاص بك
    CircularLinkedList<E> slist = new CircularLinkedList<E>();

    @Override
    public boolean isEmpty() {
        return slist.isEmpty();
    }

    @Override
    public int size() {
        return slist.size();
    }

    @Override
    public void enqueue(E data) {
        slist.addlast(data);
    }

    @Override
    public E front() {
        return slist.getFirst();
    }

    @Override
    public E dequeue() {
        return slist.removeFirst();
    }
}
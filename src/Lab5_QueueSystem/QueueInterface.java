package Lab5_QueueSystem;

public interface QueueInterface<E> {
    public boolean isEmpty();
    public int size();
    public void enqueue(E data);
    public E front();
    public E dequeue();
}
package Lab5_QueueSystem;

public class ArrayQueueImpl<E> implements QueueInterface<E> {
    private E arr[];
    private static final int CAPACITY = 1000;
    private int f = 0;
    private int size = 0;

    public ArrayQueueImpl() {
        this(CAPACITY);
    }

    public ArrayQueueImpl(int c) {
        arr = (E[]) new Object[c];
    }

    @Override
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public void enqueue(E data) {
        if (size() == arr.length) {
            System.out.println("Queue is full");
        } else {
            int av = (f + size) % arr.length;
            arr[av] = data;
            size++;
        }
    }

    @Override
    public E front() {
        if (isEmpty()) return null;
        return arr[f];
    }

    @Override
    public E dequeue() {
        if (isEmpty()) return null;
        E delete = arr[f];
        arr[f] = null;
        f = (f + 1) % arr.length; // تعديل بسيط لضمان الدوران الصحيح
        size--;
        return delete;
    }
}
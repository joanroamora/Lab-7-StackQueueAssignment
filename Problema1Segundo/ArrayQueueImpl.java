package Problema1Segundo;
public class ArrayQueueImpl {
    private final int DEFAULT_CAPACITY = 10;
    private int size;
    private Integer[] arr;
    private int front;
    private int rear;

    //

    public ArrayQueueImpl() {
        arr = new Integer[DEFAULT_CAPACITY];
        size = 0;
        front = 0;
        rear = 0;
    }

    //Getters and Setters

    public int getDEFAULT_CAPACITY() {
        return DEFAULT_CAPACITY;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public Integer[] getArr() {
        return arr;
    }

    public void setArr(Integer[] arr) {
        this.arr = arr;
    }

    public int getFront() {
        return front;
    }

    public void setFront(int front) {
        this.front = front;
    }

    public int getRear() {
        return rear;
    }

    public void setRear(int rear) {
        this.rear = rear;
    }

    // Add Constructors, Default and Parameterized to initialize instance fields
    public Integer peek() {
        return arr[front];

    }

    public void enqueue(int obj){
        if(size > arr.length){
            resize();
        }
        arr[rear] = obj;
        rear = (rear + 1) % arr.length;
        size++;
    }

    public Integer dequeue() {
        int salida = arr[front];
        arr[front]=null;
        front++;
        size--;
        System.out.println("Dequeue succesful. ");
        return salida;
    }

    public boolean isEmpty(){
        for(int a = 0; a<arr.length;a++){
            if(arr[a] != null){
                return false;
            }
        }
        return true;
    }

    public int size(){
        System.out.println("Printing Size...");
        return getSize();
    }

    private void resize() {
        int capacity = arr.length * 2;
        Integer[] output = new Integer[capacity];

        for (int i = 0; i < size; i++) {

            output[i] = arr[(front + i) % arr.length];
        }

        arr = output;
        front = 0;
        rear = size;
    }

    public String toString() {
        if (isEmpty()) return "[]";

        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            Integer element = arr[(front + i) % arr.length];
            sb.append(element);

            if (i < size - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}

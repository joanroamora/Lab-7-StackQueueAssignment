package Problema1Segundo;

public class Main {
    public static void main() {
        System.out.println("haiosd");

        ArrayQueueImpl ob= new ArrayQueueImpl();
        ob.enqueue(15);
        ob.enqueue(22);
        ob.enqueue(30);
        ob.enqueue(45);
        ob.enqueue(75);
        ob.enqueue(21);
        ob.enqueue(34);
        ob.enqueue(14);

        for(int a = 0; a<ob.getArr().length; a++){
            System.out.println(ob.getArr()[a]);
        }
        ob.dequeue();
        //ob.dequeue();

        System.out.println("---------------------------------");
        for(int a = 0; a<ob.getArr().length; a++){
            System.out.println(ob.getArr()[a]);
        }

        System.out.println(ob.size());
        System.out.println(ob.isEmpty());

        System.out.println(ob.toString());
        ob.dequeue();
        ob.enqueue(621);
        System.out.println(ob.toString());
        System.out.println(ob.peek());

    }
}

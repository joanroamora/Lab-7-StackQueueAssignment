package Problema2Segundo;

public class LinkedStack {


    private class Node {
        Integer data;
        Node next;

        Node(Integer data) {
            this.data = data;
        }
    }

    private Node top = null;
    private int size = 0;

    public void push(Integer x) {
        if (x == null) return;

        Node newNode = new Node(x);

        newNode.next = top;

        top = newNode;
        size++;
    }

    public Integer peek() {

        return (top == null) ? null : top.data;
    }

    public Integer pop() {
        if (isEmpty()) return null;

        Integer ret = top.data;
        top = top.next;
        size--;
        return ret;
    }

    public boolean isEmpty() {
        return (top == null);
    }

    public int size() {
        return size;
    }

    @Override
    public String toString() {
        if (isEmpty()) return "<empty>";

        StringBuilder sb = new StringBuilder();
        Node current = top;

        while (current != null) {
            sb.append(current.data).append(" ");
            current = current.next;
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        LinkedStack st = new LinkedStack();
        st.push(1);
        st.push(2);
        System.out.println("Stack: " + st);
        System.out.println("Size = " + st.size());
        System.out.println("Is Empty? " + st.isEmpty());

        System.out.println("Popping: " + st.pop());
        System.out.println("Stack: " + st);

        st.pop();
        System.out.println("Stack: " + st);
    }
}
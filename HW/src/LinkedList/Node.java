package LinkedList;

public class Node {
    private Node next;
    private int val;


    public Node(int value) {
        this.val = value;
    }

    public void setVal(int val) {
        this.val = val;
    }
    public int getVal() {
        return val;
    }
    public void setNext(Node next) {
        this.next = next;
    }
    public Node getNext() {
        return next;
    }

    @Override
    public String toString() {
        return String.valueOf(val);
    }










}

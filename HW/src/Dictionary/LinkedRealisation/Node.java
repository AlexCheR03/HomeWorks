package Dictionary.LinkedRealisation;


import Dictionary.Interfaces.IEntry;

public class Node {
    private IEntry value;
    private Node next;

    public Node(IEntry value) {
        this.value = value;
    }

    public void setNext(Node next) {
        this.next = next;
    }

    public IEntry getValue() {
        return value;
    }

    public void setValue(IEntry pair) {
        this.value = pair;
    }

    public Node getNext() {
        return next;
    }

}

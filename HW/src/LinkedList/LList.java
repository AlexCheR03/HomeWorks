package LinkedList;

public class LList implements ILinkedList {
    private Node head;
    private Node tail;
    private int size;

    public LList() {
        size = 0;
    }

    @Override
    //добавление в конец
    public void add(int val) {
        Node newNode = new Node(val);
        if (head == null) {
            head = newNode;
            tail = head;
        } else {
             tail.setNext(newNode);
             tail = newNode;
        }
        size++;
    }

    @Override
    //добавление по индексу (Пусть индексирование Node будет с нуля)
    public void add(int val, int index) {
        if (index >= size) {
            throw new IndexOutOfBoundsException("Невозможно добавить элемент в позицию " + index);
        }
        Node cur = head;
        Node newNode = new Node(val);
        if (index == 0) {
            head = newNode;
            head.setNext(cur);
        } else {
            int i = 0;
            while (i < index - 1) {  //до ind - 1 так как хотим вызвать у элемента, предшествующего ind, next  в него сунуть новую ноду
                cur = cur.getNext();
                i++;
            }
            Node remains = cur.getNext();   //остатки, что нужно будет добавить
            cur.setNext(newNode);
            cur = cur.getNext();
            cur.setNext(remains);
        }
        size++;
    }

    @Override
    //удаление по индексу
    public void delete(int index) {
        if (index >= size) {
            throw new IndexOutOfBoundsException("Невозможно удалить элемент на позиции " + index);
        }
        Node cur = head;
        if (index == 0) {
            head = head.getNext();
        } else {
            int i = 0;
            while (i < index - 1) {  //до ind - 1 так как хотим вызвать у элемента, предшествующего ind, next  в него сунуть новую ноду
                cur = cur.getNext();
                i++;
            }
            Node remains = cur.getNext().getNext();
            cur.setNext(remains);
        }
        size--;
    }

    @Override
    public String toString() {
        String res = "[";

        Node cur = head;
        while (cur != null) {
            res += cur;
            if (cur.getNext() == null) {
                res += "]";
            } else {
                res += ", ";
            }
            cur = cur.getNext();
        }
        return res;
    }

    @Override
    //возвращаем размер списка
    public int size() {
        return size;
    }

    @Override
    //возвращаем элемент по индекксу
    public int get(int index) {
        if (index >= size) {
            throw new IndexOutOfBoundsException("Невозможно по индексу " + index + " получить элемент");
        }
        int i = 0;
        Node cur = head;
        while (i < index) {  //до ind - 1 так как хотим вызвать у элемента, предшествующего ind, next  в него сунуть новую ноду
            cur = cur.getNext();
            i++;
        }
        return cur.getVal();
    }

}

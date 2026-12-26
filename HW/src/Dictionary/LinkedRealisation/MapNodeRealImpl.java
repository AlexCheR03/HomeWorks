package Dictionary.LinkedRealisation;

import Dictionary.EntryImpl;
import Dictionary.Exeptions.KeyNotFoundException;
import Dictionary.Interfaces.IEntry;
import Dictionary.Interfaces.IMap;

public class MapNodeRealImpl implements IMap {
    ///NODE REALISATION
    private Node first;
    private int size;

    private void add(IEntry pair) {
        Node newNode = new Node(pair);
        if (first == null) {
            first = newNode;
        } else {
            Node cur = first;
            while (cur.getNext() != null) {
                cur = cur.getNext();
            }
            cur.setNext(newNode);
        }
        size++;

    }

    private Node findNodeByKey(int key) {
        if (first == null) {
            return null;
        }
        Node cur = first;
        while (cur != null) {
            if (cur.getValue().getKey() == key) {
                return cur;
            }
            cur = cur.getNext();
        }
        return null;

    }


    @Override
    public void put(int key, String value) {
        Node cur = findNodeByKey(key);
        if (cur == null) {
            //adding a new node
            add(new EntryImpl(key, value));
        } else {
            //we save the key and add new value (Entry, pair)
            cur.setValue(new EntryImpl(key, value));
        }
    }

    @Override
    public String get(int key) throws KeyNotFoundException {
        Node cur = findNodeByKey(key);
        if (cur != null) {
            return cur.getValue().getValue();
        } else {
            throw new KeyNotFoundException("Значение по ключу " + key + " не найдено");
        }
    }

    @Override
    public String delete(int key) throws KeyNotFoundException {
        if (first == null) {
            throw new KeyNotFoundException("Структура пустая");
        }
        Node prev = null;
        String value;
        if (first.getValue().getKey() == key) {
            value = first.getValue().getValue();
            first = first.getNext();
            size--;
            return value;
        }
        Node cur = first;
        while (cur.getNext() != null) {
            prev = cur;
            cur = cur.getNext();
            if (cur.getValue().getKey() == key) {
                value = cur.getValue().getValue();
                prev.setNext(cur.getNext());
                size--;
                return value;
            }
        }
        throw new KeyNotFoundException("Не удалось удалить запись по ключу");
    }

    @Override
    public String toString() {
        Node cur = first;
        String res = "";
        for (int i = 0; i < size - 1; i++) {
            res += cur.getValue() + ", ";
            cur = cur.getNext();
        }
        res += cur.getValue();
        return res;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public int[] keys() {
        int[] keys = new int[size];
        Node cur = first;
        for (int i = 0; i < size; i++) {
            keys[i] = cur.getValue().getKey();
            cur = cur.getNext();
        }
        return keys;
    }


    @Override
    public String[] values() {
        String[] values = new String[size];
        Node cur = first;
        for (int i = 0; i < size; i++) {
            values[i] = cur.getValue().getValue();
            cur = cur.getNext();
        }
        return values;
    }



}

package LinkedList;

public class Main {
    public static void main(String[] args) {
        LList list = new LList();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        System.out.println(list);
        list.add(100, 0);
        System.out.println(list);
        list.delete(0);
        System.out.println(list);
        System.out.println(list.get(1));
        list.add(1, 100);


    }


    //перевернть Node
//    public static Node reverseNode(Node head) {
//        Node indicateTo = null;
//
//        Node cur = head;
//        Node cutPiece;
//        while (cur != null) {
//            cutPiece = cur.getNext();
//            cur.setNext(indicateTo);
//            indicateTo = cur;
//            cur = cutPiece;
//        }
//        return indicateTo;
//    }

}

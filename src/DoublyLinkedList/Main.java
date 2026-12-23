package DoublyLinkedList;

public class Main {
    public static void main(String[] args) {
        DoublyLinkedList<Integer> dlist=new DoublyLinkedList<Integer>();
        dlist.addFirst(1);
        dlist.addFirst(2);
        dlist.addFirst(3);
        dlist.addLast(4);
        dlist.addLast(5);
        dlist.removeFirst();
        dlist.removeLast(); //       2 1 4
        System.out.println(dlist.getFirst());  //2
        System.out.println(dlist.getLast()); //4
        dlist.display(); // null<--header<-->2<->-->1<-->4<-->trailer-->null


    }
}

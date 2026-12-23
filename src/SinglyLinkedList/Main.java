package SinglyLinkedList;

public class Main {
    public static void main(String[] args) {
        SinglyLinkedList<String> slist=new SinglyLinkedList<String>();
        slist.addFirst("a");   //    a c
        //b
        //d
        slist.addFirst("b");
        slist.addLast("c");
        slist.addLast("d");
        System.out.println(slist.getFirst());
        System.out.println(slist.getLast());
        slist.removeLast();
        slist.removeFirst();
        slist.display();

    }
}
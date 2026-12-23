package CirularLinkedList;

public class Main {
    public static void main(String[] args) {
        CircularLinkedList<Integer> clist=new CircularLinkedList<Integer>();
        clist.addFirst(1);//     2 1 6
        clist.addFirst(2);
        clist.addFirst(3);
        clist.addLast(6);
        clist.addLast(5);
        clist.removeFirst();
        clist.removeLast();
        System.out.println(clist.getFirst());//2
        System.out.println(clist.getLast());//6
        clist.display(); //2--> 1---> 6--> fo first 2
        clist.rotate();
        clist.display();// 1---> 6-->2--> fo first 1



    }
}

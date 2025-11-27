package dsa;


public class Main {

    public static void main(String[] args) {

        LinkedList myLinkedList = new LinkedList(2);
        myLinkedList.append(3);

        System.out.println("\nLinked List:");
        myLinkedList.printList();

        myLinkedList.prepend(1);
        System.out.println("\nLinked List:");
        myLinkedList.printList();

//        myLinkedList.getHead();
//        myLinkedList.getTail();
//        myLinkedList.getLength();

//        System.out.println("\nLinked List:");
//        myLinkedList.printList();
//
//        myLinkedList.removeLast();
//        System.out.println("\nLinked List:");
//        myLinkedList.printList();
//
//        myLinkedList.removeLast();
//        System.out.println("\nLinked List:");
//        myLinkedList.printList();
//
//        myLinkedList.removeLast();
//        System.out.println("\nLinked List:");
//        myLinkedList.printList();
        /*
            EXPECTED OUTPUT:
            ----------------
            Head: 4
            Tail: 4
            Length: 1

            Linked List:
            4

        */

    }

}

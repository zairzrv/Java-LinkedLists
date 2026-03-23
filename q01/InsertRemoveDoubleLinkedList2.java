package q01;

import org.w3c.dom.Node;

public class InsertRemoveDoubleLinkedList2 {
    public static void main(String[] args) {
        System.out.println("Name: Zair Ruiz Velazquez");
        System.out.println("Assignment 04: q01(b):");
        System.out.println("---------------------------------------------------");

        // Create the nodes
        Node<String> tom = new Node<>("Tom");
		Node<String> jerry = new Node<>("Dick");
		Node<String> harry = new Node<>("Harry");
		Node<String> sam = new Node<>("Sam");

		tom.next = jerry;
		jerry.prev = tom;
		jerry.next = harry;
		harry.prev = jerry;
		harry.next = sam;
		sam.prev = harry;

        Node<String> bill = new Node<>("Bill");
        tom.prev = bill;
        bill.next = tom;

        Node<String> sue = new Node<>("Sue");
        harry.next = sue;
        sue.prev = harry;
        sue.next = sam;
        sam.prev = sue;

		Node<String> node = bill;
		System.out.print("Forward Navigation: ");
		while(node.next != null) {
			System.out.print(node.data + " -> ");
			node = node.next;
		}
		System.out.print(node.data); // Print the last node

		System.out.print("\nBackward Navigation: ");
		while(node.prev != null) {		
			System.out.print(node.data + " -> ");
			node = node.prev;
		}
		System.out.print(node.data); // Print the first node

        System.out.println("\n---------------------------------------------------");
    }

    private static class Node<E> {
        private E data;
        private Node<E> next;
        private Node<E> prev;

        public Node(E data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

}

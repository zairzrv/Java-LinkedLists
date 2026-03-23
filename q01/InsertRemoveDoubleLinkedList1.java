package q01;

public class InsertRemoveDoubleLinkedList1 {
	public static void main(String[] args) {
		System.out.println("Name: Zair Ruiz Velazquez");
		System.out.println("Assignment 04: q01(a):");
		System.out.println("---------------------------------------------------");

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

		Node<String> node = tom;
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

        // Create the nodes
        // Add your code here
		System.out.println("\n---------------------------------------------------\n");
	}

	/** A Node is the building block for a double‐linked list. */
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
        
	


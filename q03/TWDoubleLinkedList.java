package q03;

import java.util.NoSuchElementException;

public class TWDoubleLinkedList<E>{
    
    private Node<E> head;
    private Node<E> tail;
    private int size;
    
    //constructor
    public TWDoubleLinkedList() {
        this.size = 0;
        this.head = null;
        this.tail = null;
    }

    // this method checks if the linked list is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // this method returns the number of nodes in the linked list
    public int getSize() {
        return size;
    }

    // this method adds element at the beginning of the linked list
    public void addFirst(E data) {
        Node<E> tmp = new Node<>(data, head, null);
        if (head != null) {
            head.prev = tmp;
        }

        head = tmp;
        if (tail == null) {
            tail = tmp;
        }

        size++;
    }

    // adds element at the end of the linked list
    public void addLast(E data) {

        Node<E> tmp = new Node<>(data, null, tail);
        if (tail != null) {
            tail.next = tmp;
        }
        tail = tmp;

        if (head == null) {
            head = tmp;
        }
        size++;
    }

    // this method removes element from the beginning of the linked list
    public E removeFirst() {
        if (size == 0) {
            throw new NoSuchElementException();
        }

        Node<E> tmp = head;
        head = head.next;
        head.prev = null;

        size--;
        System.out.println("Removing node with index 0: " + tmp.data);

        return tmp.data;
    }

    // this method removes element from the end of the linked list
    public E removeLast() {
        if (size == 0)
            throw new NoSuchElementException();

        Node<E> tmp = tail;
        tail = tail.prev;
        tail.next = null;

        size--;
        System.out.println("Removing node with index " + (size) + ": " + tmp.data);

        return tmp.data;
    }

    // this method walks forward through the linked list
    public void iterateForward() {

        Node<E> tmp = head;

        while (tmp != null) {
            System.out.println(tmp.data);
            tmp = tmp.next;
        }
    }

    // this method walks backward through the linked list
    public void iterateBackward() {


        Node<E> tmp = tail;
        while (tmp != null) {
            System.out.println(tmp.data);
            tmp = tmp.prev;
        }
    }

    // this method returns the node at the specified index
    private Node<E> getIndexNode(int index) {
		Node<E> node = this.head;
		for (int i = 0; i < index && node != null; i++) {
			node = node.next;
		}
		return node;
	}

    // this method returns the data of the node at the specified index
    public E getIndexNodeData(int index) {
        if(index < 0 || index >= size){
            System.out.println("Index " + index + " is out of the list range");
            return null;
        }
        else{
		Node<E> node = this.head;
		for (int i = 0; i < index && node != null; i++) {
			node = node.next;
		}
		return node.data;
    }
	}

    // this method adds a node at the specified index
    public void addNodeAtIndex(int index, E item){
        if(index < 0 || index >= size){
            System.out.println("Index " + index + " is out of the list range");
        }
        else{
        if(index == 0){
            if (head == null) {
			head = new Node<>(item, null, null);
		} else {
			head = new Node<>(item, head, null);
		}
		size++;
        }
        else{
            Node<E> node = getIndexNode(index - 1);
            Node<E> newNode = new Node<>(item, node.next, node);
            if (node.next != null) {
                node.next.prev = newNode;
            }
            node.next = newNode;
            size++;
        }
    }
    }

    // this method removes a node at the specified index 
    public E removeNodeAtIndex(int index) {
        if (size == 0) {
            System.out.println("The list is empty, cannot remove an item.");
            return null;
        }
        if(index < 0 || index >= size){
            System.out.println("Index " + index + " is out of the list range");
            return null;
        }
        if(index == 0){
            return removeFirst();
        }
        else if(index == size - 1){
            return removeLast();
        }
        else{
            Node<E> node = getIndexNode(index);
            node.next.prev = node.prev;
            node.prev.next = node.next;
            node.next = null;
            node.prev = null;

            size--;
            System.out.println("Removing node with index " + index + ": " + node.data);

            return node.data;
        }
    }

    private static class Node<E> {
        E data;
        Node<E> next;
        Node<E> prev;

        public Node(E data, Node<E> next, Node<E> prev) {
            this.data = data;
            this.next = next;
            this.prev = prev;
        }
    }
}

/**
 * Ahmad Raofi
 * CSC 258 - Data Structures
 * Week 7 Assignment
 *
 * Generic Doubly Linked List (DLL)
 * This class can be used as a base structure for a stack, queue, or deque.
 */

public class DLL<E> {

    /**
     * Node class for the doubly linked list
     */
    private static class Node<E> {
        E data;
        Node<E> next;
        Node<E> prev;

        public Node(E data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    private Node<E> head;
    private Node<E> tail;
    private int size;

    /**
     * Constructor
     */
    public DLL() {
        head = null;
        tail = null;
        size = 0;
    }

    /**
     * Returns the number of elements in the list
     */
    public int size() {
        return size;
    }

    /**
     * Returns true if the list is empty
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Returns the first element without removing it
     */
    public E first() {
        if (isEmpty()) {
            return null;
        }
        return head.data;
    }

    /**
     * Returns the last element without removing it
     */
    public E last() {
        if (isEmpty()) {
            return null;
        }
        return tail.data;
    }

    /**
     * Adds an element to the front of the list
     */
    public void addFirst(E element) {
        Node<E> newNode = new Node<>(element);

        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }

        size++;
    }

    /**
     * Adds an element to the end of the list
     */
    public void addLast(E element) {
        Node<E> newNode = new Node<>(element);

        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }

        size++;
    }

    /**
     * Removes and returns the first element
     */
    public E removeFirst() {
        if (isEmpty()) {
            return null;
        }

        E answer = head.data;

        if (size == 1) {
            head = null;
            tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }

        size--;
        return answer;
    }

    /**
     * Removes and returns the last element
     */
    public E removeLast() {
        if (isEmpty()) {
            return null;
        }

        E answer = tail.data;

        if (size == 1) {
            head = null;
            tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
        }

        size--;
        return answer;
    }

    /**
     * Returns a string representation of the list
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node<E> current = head;

        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }

        sb.append("]");
        return sb.toString();
    }
}
/**
 * Ahmad Raofi
 * CSC 258 - Data Structures
 * Week 7 Assignment
 *
 * Generic Singly Linked List (SLL)
 * Good base structure for a stack or queue.
 */

public class SLL<E> {

    /**
     * Node class
     */
    private static class Node<E> {
        E data;
        Node<E> next;

        public Node(E data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node<E> head;
    private Node<E> tail;
    private int size;

    /**
     * Constructor
     */
    public SLL() {
        head = null;
        tail = null;
        size = 0;
    }

    /**
     * Returns number of elements
     */
    public int size() {
        return size;
    }

    /**
     * Returns true if list is empty
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Returns first element without removing it
     */
    public E first() {
        if (isEmpty()) {
            return null;
        }
        return head.data;
    }

    /**
     * Returns last element without removing it
     */
    public E last() {
        if (isEmpty()) {
            return null;
        }
        return tail.data;
    }

    /**
     * Adds element to front of list
     */
    public void addFirst(E element) {
        Node<E> newNode = new Node<>(element);
        newNode.next = head;
        head = newNode;

        if (size == 0) {
            tail = head;
        }

        size++;
    }

    /**
     * Adds element to end of list
     */
    public void addLast(E element) {
        Node<E> newNode = new Node<>(element);

        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }

        size++;
    }

    /**
     * Removes and returns first element
     */
    public E removeFirst() {
        if (isEmpty()) {
            return null;
        }

        E answer = head.data;
        head = head.next;
        size--;

        if (size == 0) {
            tail = null;
        }

        return answer;
    }

    /**
     * String version of list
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
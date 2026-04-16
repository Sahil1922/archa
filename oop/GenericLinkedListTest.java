import java.util.*;

// Generic Node class
class Node<T> {
    T data;
    Node<T> next;

    Node(T data) {
        this.data = data;
        this.next = null;
    }
}

// Generic Singly Linked List
class LinkedList<T extends Comparable<T>> {

    private Node<T> head;
    private int size = 0;

    // insertFirst
    public void insertFirst(T data) {
        Node<T> node = new Node<>(data);
        node.next = head;
        head = node;
        size++;
    }

    // insertLast
    public void insertLast(T data) {
        Node<T> node = new Node<>(data);

        if (head == null) {
            head = node;
        } else {
            Node<T> temp = head;
            while (temp.next != null)
                temp = temp.next;
            temp.next = node;
        }
        size++;
    }

    // insertAtIndex
    public void insertAtIndex(int index, T data) {
        if (index < 0 || index > size)
            throw new IndexOutOfBoundsException();

        if (index == 0) {
            insertFirst(data);
            return;
        }

        Node<T> temp = head;
        for (int i = 0; i < index - 1; i++)
            temp = temp.next;

        Node<T> node = new Node<>(data);
        node.next = temp.next;
        temp.next = node;
        size++;
    }

    // removeFirst
    public T removeFirst() {
        if (head == null)
            throw new NoSuchElementException();

        T val = head.data;
        head = head.next;
        size--;
        return val;
    }

    // removeLast
    public T removeLast() {
        if (head == null)
            throw new NoSuchElementException();

        if (head.next == null) {
            return removeFirst();
        }

        Node<T> temp = head;
        while (temp.next.next != null)
            temp = temp.next;

        T val = temp.next.data;
        temp.next = null;
        size--;
        return val;
    }

    // removeAtIndex
    public T removeAtIndex(int index) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException();

        if (index == 0)
            return removeFirst();

        Node<T> temp = head;
        for (int i = 0; i < index - 1; i++)
            temp = temp.next;

        T val = temp.next.data;
        temp.next = temp.next.next;
        size--;
        return val;
    }

    // display list
    public void display() {
        Node<T> temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    // number of elements
    public int size() {
        return size;
    }

    // maximum element
    public T max() {
        if (head == null)
            throw new NoSuchElementException();

        T max = head.data;
        Node<T> temp = head.next;

        while (temp != null) {
            if (temp.data.compareTo(max) > 0) {
                max = temp.data;
            }
            temp = temp.next;
        }
        return max;
    }
}

// Test Class (Menu Driven)
public class GenericLinkedListTest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LinkedList<Integer> list = new LinkedList<>();

        while (true) {
            int choice = sc.nextInt();

            try {
                if (choice == -1) {
                    break;
                }

                switch (choice) {

                    case 1: // insertFirst
                        int e1 = sc.nextInt();
                        list.insertFirst(e1);
                        break;

                    case 2: // insertLast
                        int e2 = sc.nextInt();
                        list.insertLast(e2);
                        break;

                    case 3: // insertAtIndex
                        int i = sc.nextInt();
                        int e3 = sc.nextInt();
                        list.insertAtIndex(i, e3);
                        break;

                    case 4: // removeFirst
                        System.out.println(list.removeFirst());
                        break;

                    case 5: // removeLast
                        System.out.println(list.removeLast());
                        break;

                    case 6: // removeAtIndex
                        int ri = sc.nextInt();
                        System.out.println(list.removeAtIndex(ri));
                        break;

                    case 7: // display
                        list.display();
                        break;

                    case 8: // size
                        System.out.println(list.size());
                        break;

                    case 9: // max
                        System.out.println(list.max());
                        break;

                    default:
                        System.out.println("INVALID INPUT");
                        return;
                }

            } catch (NoSuchElementException e) {
                System.out.println("LE"); // List Empty
                return;
            } catch (Exception e) {
                System.out.println("INVALID INPUT");
                return;
            }
        }
    }
}
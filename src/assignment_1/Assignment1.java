package assignment_1;

import java.util.Arrays;

public class Assignment1 {

    // Node class for Singly Linked List
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Node class for Doubly Linked List
    static class DNode {
        int data;
        DNode next;
        DNode prev;

        DNode(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    // Node class for Circular Linked List
    static class CNode {
        int data;
        CNode next;

        CNode(int data) {
            this.data = data;
            this.next = null;
        }
    }


    // Helper function: Add node to Singly Linked List
    static Node addNode(Node head, int data) {
        Node newNode = new Node(data);

        if (head == null) {
            return newNode;
        }

        Node current = head;

        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;

        return head;
    }


    // Helper function: Print Singly Linked List
    static void printList(Node head) {
        Node current = head;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }

        System.out.println("null");
    }


    // Question 5: Concatenate two linked lists
    static Node concatenate(Node first, Node second) {

        if (first == null) {
            return second;
        }

        Node current = first;

        while (current.next != null) {
            current = current.next;
        }

        current.next = second;

        return first;
    }


    // Question 7: Search for an element in singly linked list
    // and return its position
    static int searchSingly(Node head, int value) {

        Node current = head;
        int position = 1;

        while (current != null) {

            if (current.data == value) {
                return position;
            }

            current = current.next;
            position++;
        }

        return -1;
    }


    // Question 9: Remove at specific position
    // from singly linked list
    static Node removeAtPosition(Node head, int position) {

        if (head == null || position < 1) {
            return head;
        }

        if (position == 1) {
            return head.next;
        }

        Node current = head;

        for (int i = 1; i < position - 1; i++) {

            if (current.next == null) {
                return head;
            }

            current = current.next;
        }

        if (current.next != null) {
            current.next = current.next.next;
        }

        return head;
    }


    // Helper function: Add node to Doubly Linked List
    static DNode addDNode(DNode head, int data) {

        DNode newNode = new DNode(data);

        if (head == null) {
            return newNode;
        }

        DNode current = head;

        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
        newNode.prev = current;

        return head;
    }


    // Question 11: Traverse a doubly linked list
    // in reverse and print all elements
    static void reversePrint(DNode head) {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        DNode current = head;

        while (current.next != null) {
            current = current.next;
        }

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.prev;
        }

        System.out.println();
    }


    // Helper function: Print Circular Linked List
    static void printCircular(CNode head) {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        CNode current = head;do {
            System.out.print(current.data + " -> ");
            current = current.next;
        } while (current != head);

        System.out.println("(back to head)");
    }


    // Question 13: Insert a node at a specific position
    // in a circular linked list
    static CNode insertCircular(CNode head, int data, int position) {

        if (position < 1) {
            System.out.println("Invalid position");
            return head;
        }

        CNode newNode = new CNode(data);

        if (head == null) {

            if (position == 1) {
                newNode.next = newNode;
                return newNode;
            }

            System.out.println("Invalid position");
            return head;
        }

        if (position == 1) {

            CNode current = head;

            while (current.next != head) {
                current = current.next;
            }

            newNode.next = head;
            current.next = newNode;

            return newNode;
        }

        CNode current = head;
        int count = 1;

        while (count < position - 1 && current.next != head) {
            current = current.next;
            count++;
        }

        if (count != position - 1) {
            System.out.println("Invalid position");
            return head;
        }

        newNode.next = current.next;
        current.next = newNode;

        return head;
    }


    // Question 15: Search for an element
    // in a circular linked list
    static int searchCircular(CNode head, int value) {

        if (head == null) {
            return -1;
        }

        CNode current = head;
        int position = 1;

        do {

            if (current.data == value) {
                return position;
            }

            current = current.next;
            position++;

        } while (current != head);

        return -1;
    }


    public static void main(String[] args) {


        // Question 1: Write a program to clone an array

        System.out.println("========== Question 1 ==========");

        int[] original = {10, 20, 30, 40, 50};

        int[] cloned = original.clone();

        System.out.println("Original Array: "
                + Arrays.toString(original));

        System.out.println("Cloned Array: "
                + Arrays.toString(cloned));


        // Question 3: Write a program to remove
        // a specific element from an array

        System.out.println("\n========== Question 3 ==========");

        int[] numbers = {10, 20, 30, 40, 50};

        int element = 30;
        int index = -1;

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] == element) {
                index = i;
                break;
            }
        }

        if (index != -1) {

            int[] newArray = new int[numbers.length - 1];

            for (int i = 0, j = 0; i < numbers.length; i++) {

                if (i != index) {
                    newArray[j] = numbers[i];
                    j++;
                }
            }

            System.out.println("Array after removal: "
                    + Arrays.toString(newArray));

        } else {

            System.out.println("Element not found");
        }


        // Question 5: Write a function to concatenate
        // two linked lists

        System.out.println("\n========== Question 5 ==========");

        Node list1 = null;

        list1 = addNode(list1, 10);
        list1 = addNode(list1, 20);
        list1 = addNode(list1, 30);

        Node list2 = null;

        list2 = addNode(list2, 40);
        list2 = addNode(list2, 50);
        list2 = addNode(list2, 60);

        Node result = concatenate(list1, list2);

        System.out.println("Concatenated Linked List:");

        printList(result);


        // Question 7: Search for an element in
        // singly linked list and return its position

        System.out.println("\n========== Question 7 ==========");

        Node searchList = null;searchList = addNode(searchList, 10);
        searchList = addNode(searchList, 20);
        searchList = addNode(searchList, 30);
        searchList = addNode(searchList, 40);

        int value = 30;

        int resultPosition = searchSingly(searchList, value);

        if (resultPosition != -1) {

            System.out.println("Element found at position: "
                    + resultPosition);

        } else {

            System.out.println("Element not found");
        }


        // Question 9: Remove at specific position
        // from singly linked list

        System.out.println("\n========== Question 9 ==========");

        Node removeList = null;

        removeList = addNode(removeList, 10);
        removeList = addNode(removeList, 20);
        removeList = addNode(removeList, 30);
        removeList = addNode(removeList, 40);

        System.out.println("Before removal:");

        printList(removeList);

        removeList = removeAtPosition(removeList, 2);

        System.out.println("After removal:");

        printList(removeList);


        // Question 11: Traverse a doubly linked list
        // in reverse and print all elements

        System.out.println("\n========== Question 11 ==========");

        DNode doublyList = null;

        doublyList = addDNode(doublyList, 10);
        doublyList = addDNode(doublyList, 20);
        doublyList = addDNode(doublyList, 30);
        doublyList = addDNode(doublyList, 40);

        System.out.println("Doubly Linked List in reverse:");

        reversePrint(doublyList);


        // Question 13: Insert a node at a specific position
        // in a circular linked list

        System.out.println("\n========== Question 13 ==========");

        CNode circularList = null;

        circularList = insertCircular(circularList, 10, 1);
        circularList = insertCircular(circularList, 20, 2);
        circularList = insertCircular(circularList, 30, 3);

        System.out.println("Before insertion:");

        printCircular(circularList);

        circularList = insertCircular(circularList, 15, 2);

        System.out.println("After insertion:");

        printCircular(circularList);


        // Question 15: Search for an element
        // in a circular linked list

        System.out.println("\n========== Question 15 ==========");

        int circularValue = 30;

        int circularPosition = searchCircular(
                circularList, circularValue);

        if (circularPosition != -1) {

            System.out.println("Element found at position: "
                    + circularPosition);

        } else {

            System.out.println("Element not found");
        }
    }
}
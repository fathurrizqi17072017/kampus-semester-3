import java.util.Scanner;

class Node {
    char data;
    Node next;
    Node prev;

    public Node(char data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}

public class QueueDoubleLinkedList {
    private Node head;
    private Node tail;
    private int size;

    public QueueDoubleLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public void enqueue(char item) {
        Node newNode = new Node(item);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
        System.out.println("\n# Enqueue berhasil: " + item + " ditambahkan pada Head");
    }

    public void dequeue() {
        if (tail == null) {
            System.out.println("\n## Queue Kosong!");
            return;
        }

        char removedData = tail.data;
        if (head == tail) {
            head = null;
            tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
        }
        size--;
        System.out.println("\n## Dequeue Value: " + removedData + " (diambil dari Tail)");
    }

    public void printAll() {
        System.out.println("\n## Ukuran Queue: " + size);
        if (head == null) {
            System.out.println("Queue kosong.");
            return;
        }

        Node current = head;
        int index = 0;
        while (current != null) {
            System.out.println("## Node index " + index + ", Value: " + current.data);
            current = current.next;
            index++;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        QueueDoubleLinkedList queue = new QueueDoubleLinkedList();
        int choice;

        do {
            System.out.println("\n--- MENU QUEUE DOUBLE LINKED LIST ---");
            System.out.println("1. Enqueue (Add First)");
            System.out.println("2. Dequeue (Remove Last)");
            System.out.println("3. Print");
            System.out.println("4. Keluar");
            System.out.print("Pilih opsi: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Masukkan karakter: ");
                    char item = scanner.next().charAt(0);
                    queue.enqueue(item);
                    break;
                case 2:
                    queue.dequeue();
                    break;
                case 3:
                    queue.printAll();
                    break;
                case 4:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (choice != 4);

        scanner.close();
    }
}
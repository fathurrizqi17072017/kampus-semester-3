import java.util.Scanner;

public class QueueArray {
    private static final int MAX_SIZE = 5;
    private char[] arrStack = new char[MAX_SIZE];
    private int rear = 0;

    public void enqueue(char item) {
        if (rear == MAX_SIZE) {
            System.out.println("\n# Queue Penuh!");
            return;
        }
        for (int i = rear - 1; i >= 0; i--) {
            arrStack[i + 1] = arrStack[i];
        }
        arrStack[0] = item;
        rear++;
        System.out.println("\n# Enqueue berhasil: " + item + " ditambahkan pada index 0");
    }

    public void dequeue() {
        if (rear == 0) {
            System.out.println("\n## Queue Kosong!");
            return;
        }
        char item = arrStack[rear - 1];
        rear--;
        System.out.println("\n## Dequeue Value: " + item + " (diambil dari index " + rear + ")");
    }

    public void printAll() {
        System.out.println("\n## Ukuran Queue: " + rear);
        if (rear == 0) {
            System.out.println("Queue kosong.");
            return;
        }
        for (int i = 0; i < rear; i++) {
            System.out.println("## No Urut/index " + i + ", Value: " + arrStack[i]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        QueueArray queue = new QueueArray();
        int choice;

        do {
            System.out.println("\n--- MENU QUEUE ARRAY ---");
            System.out.println("1. Enqueue");
            System.out.println("2. Dequeue");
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
import java.util.Scanner;

public class stack_array {
    Scanner masuk = new Scanner(System.in);
    int MAX_SIZE = 5;
    int choice, i;
    char item;
    char[] arr_stack = new char[MAX_SIZE];
    int count = 0;
    int keluar = 0;

    public void push(char item) {
        if (count == MAX_SIZE) {
            System.out.println("\n# Stack Penuh");
        } else {
            for (int j = count; j > 0; j--) {
                arr_stack[j] = arr_stack[j - 1];
            }
            arr_stack[0] = item;
            System.out.println("\n## PUSH No urut/index: 0, Push: " + item);
            count++;
        }
    }

    public void pop() {
        if (count == 0) {
            System.out.println("\n## Stack kosong");
        } else {
            char popItem = arr_stack[0];
            System.out.println("\n## POP No urut/index: 0, Value: " + popItem);

            for (int j = 0; j < count - 1; j++) {
                arr_stack[j] = arr_stack[j + 1];
            }
            count--;
        }
    }

    public void printAll() {
        System.out.println("\n## Stack Size: " + count);
        for (i = 0; i < count; i++) {
            System.out.println("## No Urut/index: " + i + ", Value: " + arr_stack[i]);
        }
    }

    public void menu() {
        System.out.print("\nMasukkan operasi (1:push, 2:pop, 3:print, 0:keluar): ");
        choice = masuk.nextInt();
        switch (choice) {
            case 1:
                System.out.print("Masukkan huruf yang akan dipush: ");
                item = masuk.next().charAt(0);
                push(item);
                break;
            case 2:
                pop();
                break;
            case 3:
                printAll();
                break;
            case 0:
                keluar = 1;
                break;
            default:
                System.out.println("\n1:push, 2:pop, 3:print, 0:keluar\n");
                break;
        }
    }

    public static void main(String[] args) {
        stack_array stack = new stack_array();
        do {
            stack.menu();
        } while (stack.keluar == 0);
    }
}
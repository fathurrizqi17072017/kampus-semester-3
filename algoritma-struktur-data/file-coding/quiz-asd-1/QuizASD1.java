class CircularArray {
    private int[] data;
    private int front;
    private int size;
    private int capacity;

    public CircularArray(int capacity) {
        this.capacity = capacity;
        this.data = new int[capacity];
        this.front = 0;
        this.size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    public void tambahDepan(int value) {
        if (isFull()) {
            System.out.println("List penuh! Tidak dapat menambahkan " + value + " di depan.");
            return;
        }
        front = (front - 1 + capacity) % capacity;
        data[front] = value;
        size++;
        System.out.println("Berhasil Tambah Depan: " + value);
    }

    public void tambahBelakang(int value) {
        if (isFull()) {
            System.out.println("List penuh! Tidak dapat menambahkan " + value + " di belakang.");
            return;
        }
        int rear = (front + size) % capacity;
        data[rear] = value;
        size++;
        System.out.println("Berhasil Tambah Belakang: " + value);
    }

    public void hapusDepan() {
        if (isEmpty()) {
            System.out.println("List kosong! Tidak dapat menghapus dari depan.");
            return;
        }
        int removedValue = data[front];
        front = (front + 1) % capacity;
        size--;
        System.out.println("Berhasil Hapus Depan: " + removedValue);
    }

    public void hapusBelakang() {
        if (isEmpty()) {
            System.out.println("List kosong! Tidak dapat menghapus dari belakang.");
            return;
        }
        int rear = (front + size - 1) % capacity;
        int removedValue = data[rear];
        size--;
        System.out.println("Berhasil Hapus Belakang: " + removedValue);
    }

    public void tampilkanList() {
        if (isEmpty()) {
            System.out.println("Isi List: []");
            return;
        }
        System.out.print("Isi List: [");
        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacity;
            System.out.print(data[index]);
            if (i < size - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}

public class QuizASD1 {
    public static void main(String[] args) {
        CircularArray list = new CircularArray(5);

        System.out.println("=== PROGRAM IMPLEMENTASI LIST (CIRCULAR ARRAY) ===");
        
        list.tambahBelakang(10);
        list.tambahBelakang(20);
        list.tampilkanList();
        System.out.println();

        list.tambahDepan(5);
        list.tambahDepan(1);
        list.tampilkanList();
        System.out.println();
        
        list.tambahBelakang(30);
        list.tampilkanList();
        System.out.println();
        
        list.tambahBelakang(40);
        System.out.println();
        
        list.hapusDepan();
        list.tampilkanList();
        System.out.println();
        
        list.hapusBelakang();
        list.tampilkanList();
        System.out.println();
        
        list.tambahBelakang(50);
        list.tambahDepan(0);
        list.tampilkanList();
    }
}

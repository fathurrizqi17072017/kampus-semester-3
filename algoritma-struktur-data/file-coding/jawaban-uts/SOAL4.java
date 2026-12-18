class Nasabah {
    String nomorAntrean;
    String nama;
    String tipeLayanan;

    public Nasabah(String nomorAntrean, String nama, String tipeLayanan) {
        this.nomorAntrean = nomorAntrean;
        this.nama = nama;
        this.tipeLayanan = tipeLayanan;
    }
}

class BankQueue {
    private class NodeNasabah {
        Nasabah data;
        NodeNasabah next;

        NodeNasabah(Nasabah data) {
            this.data = data;
            this.next = null;
        }
    }

    private NodeNasabah head;
    private NodeNasabah tail;

    public BankQueue() {
        this.head = null;
        this.tail = null;
    }

    public void enqueue(Nasabah n) {
        NodeNasabah newNode = new NodeNasabah(n);

        if (head == null) {
            head = tail = newNode;
        } else if (n.tipeLayanan.equalsIgnoreCase("PRIORITAS")) {
            if (head.data.tipeLayanan.equalsIgnoreCase("REGULER")) {
                newNode.next = head;
                head = newNode;
            } else {
                NodeNasabah current = head;
                while (current.next != null && current.next.data.tipeLayanan.equalsIgnoreCase("PRIORITAS")) {
                    current = current.next;
                }
                newNode.next = current.next;
                current.next = newNode;
                if (newNode.next == null) {
                    tail = newNode;
                }
            }
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        System.out.println("-> Masuk Antrean: [" + n.nomorAntrean + "] " + n.nama + " (" + n.tipeLayanan + ")");
    }

    public Nasabah dequeue() {
        if (head == null) {
            System.out.println("-> Antrean kosong.");
            return null;
        }
        Nasabah dilayani = head.data;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        System.out.println("-> [MELAYANI] [" + dilayani.nomorAntrean + "] " + dilayani.nama);
        return dilayani;
    }

    public void tampilkanAntrean() {
        if (head == null) {
            System.out.println("[Antrean Kosong]");
            return;
        }

        System.out.println("\n=== DAFTAR ANTREAN BANK ===");
        NodeNasabah temp = head;
        int no = 1;
        while (temp != null) {
            System.out.println(
                    no + ". [" + temp.data.nomorAntrean + "] " + temp.data.nama + " (" + temp.data.tipeLayanan + ")");
            temp = temp.next;
            no++;
        }
        System.out.println("===========================");
    }
}

public class SOAL4 {
    public static void main(String[] args) {
        BankQueue antrean = new BankQueue();

        System.out.println("--- 1. ENQUEUE NASABAH ---");
        antrean.enqueue(new Nasabah("A01", "Budi", "REGULER"));
        antrean.enqueue(new Nasabah("A02", "Siti", "REGULER"));

        antrean.enqueue(new Nasabah("P01", "Oma Ani", "PRIORITAS"));
        antrean.enqueue(new Nasabah("P02", "Opa Agus", "PRIORITAS"));

        antrean.tampilkanAntrean();

        System.out.println("\n--- 2. DEQUEUE NASABAH ---");
        antrean.dequeue();

        antrean.tampilkanAntrean();
    }
}
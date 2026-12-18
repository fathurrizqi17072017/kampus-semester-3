interface PlaylistADT {
    void tambahLagu(int id, String judul, String penyanyi, int durasi);

    void hapusLagu(int id);

    void putarSelanjutnya();

    void tampilkanPlaylist();
}

class LaguNode {
    int id;
    String judul;
    String penyanyi;
    int durasiDetik;
    LaguNode next;

    public LaguNode(int id, String judul, String penyanyi, int durasiDetik) {
        this.id = id;
        this.judul = judul;
        this.penyanyi = penyanyi;
        this.durasiDetik = durasiDetik;
        this.next = null;
    }
}

class SinglyLinkedListPlaylist implements PlaylistADT {
    private LaguNode head;

    public SinglyLinkedListPlaylist() {
        this.head = null;
    }

    @Override
    public void tambahLagu(int id, String judul, String penyanyi, int durasi) {
        LaguNode newNode = new LaguNode(id, judul, penyanyi, durasi);
        if (head == null) {
            head = newNode;
        } else {
            LaguNode temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
        System.out.println("-> Berhasil menambahkan: \"" + judul + "\"");
    }

    @Override
    public void hapusLagu(int id) {
        if (head == null) {
            System.out.println("-> Playlist kosong.");
            return;
        }

        if (head.id == id) {
            System.out.println("-> Lagu \"" + head.judul + "\" berhasil dihapus.");
            head = head.next;
            return;
        }

        LaguNode temp = head;
        while (temp.next != null && temp.next.id != id) {
            temp = temp.next;
        }

        if (temp.next != null) {
            System.out.println("-> Lagu \"" + temp.next.judul + "\" berhasil dihapus.");
            temp.next = temp.next.next;
        } else {
            System.out.println("-> Lagu dengan ID " + id + " tidak ditemukan.");
        }
    }

    @Override
    public void putarSelanjutnya() {
        if (head == null) {
            System.out.println("-> Playlist kosong, tidak ada lagu untuk diputar.");
            return;
        }
        System.out.println("-> Memutar lagu: " + head.judul + " - " + head.penyanyi);
        head = head.next;
    }

    @Override
    public void tampilkanPlaylist() {
        if (head == null) {
            System.out.println("[Playlist Kosong]");
            return;
        }

        System.out.println("\n=== DAFTAR PLAYLIST SPOTIVIBE ===");
        LaguNode temp = head;
        int no = 1;
        while (temp != null) {
            System.out.println(no + ". [" + temp.id + "] " + temp.judul + " - " + temp.penyanyi + " ("
                    + temp.durasiDetik + " detik)");
            temp = temp.next;
            no++;
        }
        System.out.println("=================================");
    }
}

public class SOAL1 {
    public static void main(String[] args) {
        PlaylistADT playlist = new SinglyLinkedListPlaylist();

        System.out.println("--- 1. MENAMBAHKAN LAGU ---");
        playlist.tambahLagu(101, "Hati-Hati di Jalan", "Tulus", 242);
        playlist.tambahLagu(102, "Sial", "Mahalini", 243);
        playlist.tambahLagu(103, "Evaluasi", "Tulus", 205);

        playlist.tampilkanPlaylist();

        System.out.println("\n--- 2. MEMUTAR LAGU PERTAMA ---");
        playlist.putarSelanjutnya();

        playlist.tampilkanPlaylist();

        System.out.println("\n--- 3. MENGHAPUS LAGU (ID: 103) ---");
        playlist.hapusLagu(103);

        playlist.tampilkanPlaylist();
    }
}
class NodeHalaman {
    String url;
    String judulWeb;
    NodeHalaman prev;
    NodeHalaman next;

    public NodeHalaman(String url, String judulWeb) {
        this.url = url;
        this.judulWeb = judulWeb;
        this.prev = null;
        this.next = null;
    }
}

class BrowserHistory {
    private NodeHalaman head;
    private NodeHalaman tail;
    private NodeHalaman current;

    public BrowserHistory() {
        this.head = null;
        this.tail = null;
        this.current = null;
    }

    public void kunjungi(String url, String judulWeb) {
        NodeHalaman newNode = new NodeHalaman(url, judulWeb);

        if (head == null) {
            head = tail = current = newNode;
        } else {
            current.next = newNode;
            newNode.prev = current;
            current = newNode;
            tail = current;
        }
        System.out.println("-> Mengunjungi: " + judulWeb + " (" + url + ")");
    }

    public void back() {
        if (current != null && current.prev != null) {
            current = current.prev;
            System.out.println("-> [BACK] Pindah ke: " + current.judulWeb);
        } else {
            System.out.println("-> [BACK] Tidak ada halaman sebelumnya.");
        }
    }

    public void forward() {
        if (current != null && current.next != null) {
            current = current.next;
            System.out.println("-> [FORWARD] Pindah ke: " + current.judulWeb);
        } else {
            System.out.println("-> [FORWARD] Tidak ada halaman berikutnya.");
        }
    }

    public void cetakRiwayat() {
        if (head == null) {
            System.out.println("[Riwayat Browser Kosong]");
            return;
        }

        System.out.println("\n=== RIWAYAT BROWSER ===");
        NodeHalaman temp = head;
        while (temp != null) {
            String status = (temp == current) ? " [AKTIF]" : "";
            System.out.println("- " + temp.judulWeb + " (" + temp.url + ")" + status);
            temp = temp.next;
        }
        System.out.println("=======================");
    }
}

public class SOAL2 {
    public static void main(String[] args) {
        BrowserHistory browser = new BrowserHistory();

        System.out.println("--- 1. MENGUNJUNGI HALAMAN ---");
        browser.kunjungi("google.com", "Google");
        browser.kunjungi("sia.ub.ac.id", "Siam UB");
        browser.kunjungi("github.com", "GitHub");

        browser.cetakRiwayat();

        System.out.println("\n--- 2. UJI COBA NAVIGASI BACK ---");
        browser.back();
        browser.back();

        browser.cetakRiwayat();

        System.out.println("\n--- 3. MENGUNJUNGI HALAMAN BARU (RESET FORWARD) ---");
        browser.kunjungi("youtube.com", "YouTube");

        browser.cetakRiwayat();

        System.out.println("\n--- 4. UJI COBA FORWARD SETELAH RESET ---");
        browser.forward();
    }
}
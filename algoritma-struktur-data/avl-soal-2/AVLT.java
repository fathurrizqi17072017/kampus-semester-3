package AVLTSoal2;

public class AVLT {
    private Node root;

    public AVLT() {
        root = null;
    }

    // cari dt di tree, true jika ditemukan
    public boolean cariDt(int dt) {
        Node temp = root;
        while (temp != null) {
            if (dt == temp.data)
                return true;
            else if (dt < temp.data)
                temp = temp.pKiri;
            else
                temp = temp.pKanan;
        }
        return false;
    }

    // ================= TINGGI =================
    public int tinggi() {
        return tinggi(root);
    }

    private int tinggi(Node node) {
        if (node == null)
            return 0;
        else
            return node.tinggi;
    }

    private void updateTinggi(Node n) {
        n.tinggi = Math.max(tinggi(n.pKiri), tinggi(n.pKanan)) + 1;
    }

    // ================= SOAL 1: PUTAR KIRI =================
    private Node putarKiri(Node temp) {
        Node parent = temp.pInduk;
        Node pKanan = temp.pKanan;

        temp.pKanan = pKanan.pKiri;
        if (temp.pKanan != null)
            temp.pKanan.pInduk = temp;

        pKanan.pKiri = temp;
        temp.pInduk = pKanan;

        pKanan.pInduk = parent;
        if (parent == null)
            root = pKanan;
        else if (parent.pKiri == temp)
            parent.pKiri = pKanan;
        else
            parent.pKanan = pKanan;

        updateTinggi(temp);
        updateTinggi(pKanan);
        return pKanan;
    }

    private Node putarKanan(Node temp) {
        Node parent = temp.pInduk;
        Node pKiri = temp.pKiri;

        temp.pKiri = pKiri.pKanan;
        if (temp.pKiri != null)
            temp.pKiri.pInduk = temp;

        pKiri.pKanan = temp;
        temp.pInduk = pKiri;

        pKiri.pInduk = parent;
        if (parent == null)
            root = pKiri;
        else if (parent.pKiri == temp)
            parent.pKiri = pKiri;
        else
            parent.pKanan = pKiri;

        updateTinggi(temp);
        updateTinggi(pKiri);
        return pKiri;
    }

    // ================= SISIP =================
    public boolean sisipDt(int dt) {
        if (root == null) {
            root = new Node(dt, 1, null, null, null);
            return true;
        } else {
            Node temp = root;
            Node prev = null;

            while (temp != null) {
                if (dt == temp.data)
                    return false;
                else if (dt < temp.data) {
                    prev = temp;
                    temp = temp.pKiri;
                } else {
                    prev = temp;
                    temp = temp.pKanan;
                }
            }
            temp = new Node(dt, 1, null, null, prev);
            if (dt < prev.data)
                prev.pKiri = temp;
            else
                prev.pKanan = temp;

            // naik dari induk node baru sampai root
            Node cur = prev;
            while (cur != null) {
                updateTinggi(cur);
                int selisih = tinggi(cur.pKiri) - tinggi(cur.pKanan);
                // berat di kiri dan kasus kiri-kiri -> putar kanan
                if (selisih >= 2
                        && tinggi(cur.pKiri.pKiri) >= tinggi(cur.pKiri.pKanan)) {
                    cur = putarKanan(cur);
                }
                // berat di kanan dan kasus kanan-kanan -> putar kiri
                else if (selisih <= -2
                        && tinggi(cur.pKanan.pKanan) >= tinggi(cur.pKanan.pKiri)) {
                    cur = putarKiri(cur);
                }
                cur = cur.pInduk;
            }
            return true;
        }
    }

    // ================= TAMPIL =================
    public int jumlahNode() {
        return jumlahNode(root);
    }

    private int jumlahNode(Node node) {
        if (node == null)
            return 0;
        else
            return 1 + jumlahNode(node.pKiri) + jumlahNode(node.pKanan);
    }

    public void inOrderTraversal() {
        inOrder(root);
    }

    private void inOrder(Node r) {
        if (r == null)
            return;
        inOrder(r.pKiri);
        System.out.printf("-%d", r.data);
        inOrder(r.pKanan);
    }

    // Cetak tree miring: kanan di atas, kiri di bawah, root paling kiri
    public void cetakStruktur() {
        cetak(root, 0);
    }

    private void cetak(Node n, int level) {
        if (n == null)
            return;
        cetak(n.pKanan, level + 1);
        System.out.println("    ".repeat(level) + n.data + " (t=" + n.tinggi + ")");
        cetak(n.pKiri, level + 1);
    }

    private static void tampil(AVLT t, String judul) {
        System.out.println(judul);
        t.cetakStruktur();
        System.out.print("InOrder:");
        t.inOrderTraversal();
        System.out.println("\n");
    }

    public static void main(String[] args) {
        System.out.println("===== LATIHAN 2: PUTAR KANAN =====");
        AVLT b = new AVLT();
        b.sisipDt(30);
        b.sisipDt(20);
        tampil(b, "Sebelum sisip 10:");
        b.sisipDt(10);
        tampil(b, "Sesudah sisip 10 (putar kanan):");
    }
}

class Node {
    int data;
    int tinggi;
    Node pKiri;
    Node pKanan;
    Node pInduk;

    public Node(int dt, int tg, Node pKi, Node pKa, Node pI) {
        this.data = dt;
        this.tinggi = tg;
        this.pKiri = pKi;
        this.pKanan = pKa;
        this.pInduk = pI;
    }
}

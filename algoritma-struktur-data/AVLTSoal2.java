class AVLNode {
    int data;
    int tinggi;
    AVLNode pKiri;
    AVLNode pKanan;
    AVLNode pInduk;

    public AVLNode(int dt, int tg, AVLNode pKi, AVLNode pKa, AVLNode pI) {
        this.data = dt;
        this.tinggi = tg;
        this.pKiri = pKi;
        this.pKanan = pKa;
        this.pInduk = pI;
    }
}

public class AVLTSoal2 {
    private AVLNode root;

    public AVLTSoal2() {
        root = null;
    }

    public boolean cariDt(int dt) {
        AVLNode temp = root;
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

    // Method putar Kiri (Dari Soal 1)
    private AVLNode putarKiri(AVLNode temp) {
        AVLNode parent = temp.pInduk;
        AVLNode pKanan = temp.pKanan;

        temp.pKanan = pKanan.pKiri;
        if (temp.pKanan != null)
            temp.pKanan.pInduk = temp;

        pKanan.pKiri = temp;
        temp.pInduk = pKanan;
        pKanan.pInduk = parent;

        if (parent == null)
            root = pKanan;
        else if (parent.pKanan == temp)
            parent.pKanan = pKanan;
        else
            parent.pKiri = pKanan;

        temp.tinggi = Math.max(tinggi(temp.pKiri), tinggi(temp.pKanan)) + 1;
        return pKanan;
    }

    // Method putar Kanan (Untuk Latihan 2)
    private AVLNode putarKanan(AVLNode temp) {
        AVLNode parent = temp.pInduk;
        AVLNode pKiri = temp.pKiri;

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

        temp.tinggi = Math.max(tinggi(temp.pKiri), tinggi(temp.pKanan)) + 1;
        return pKiri;
    }

    public boolean sisipDt(int dt) {
        if (root == null) {
            root = new AVLNode(dt, 1, null, null, null);
            return true;
        } else {
            AVLNode temp = root;
            AVLNode prev = null;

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

            temp = new AVLNode(dt, 1, null, null, prev);
            if (dt < prev.data)
                prev.pKiri = temp;
            else
                prev.pKanan = temp;

            while (temp != null) {
                if (Math.abs(tinggi(temp.pKiri) - tinggi(temp.pKanan)) <= 1) {
                    temp.tinggi = Math.max(tinggi(temp.pKiri), tinggi(temp.pKanan)) + 1;
                }
                // kasus 1 algoritma AVL (Left-Left Case) -> Pakai putarKanan
                else if (tinggi(temp.pKiri) - tinggi(temp.pKanan) >= 2 &&
                        tinggi(temp.pKiri.pKiri) >= tinggi(temp.pKiri.pKanan)) {
                    temp = putarKanan(temp);
                    temp.tinggi = Math.max(tinggi(temp.pKiri), tinggi(temp.pKanan)) + 1;
                }
                // kasus 2 algoritma AVL (Right-Right Case) -> Pakai putarKiri
                else if (tinggi(temp.pKanan) - tinggi(temp.pKiri) >= 2 &&
                        tinggi(temp.pKanan.pKanan) >= tinggi(temp.pKanan.pKiri)) {
                    temp = putarKiri(temp);
                    temp.tinggi = Math.max(tinggi(temp.pKiri), tinggi(temp.pKanan)) + 1;
                }
                // kasus 3 algoritma AVL (Left-Right Case)
                else if (tinggi(temp.pKiri) - tinggi(temp.pKanan) >= 2 &&
                        tinggi(temp.pKiri.pKanan) >= tinggi(temp.pKiri.pKiri)) {
                    AVLNode parent = temp.pInduk;
                    AVLNode pKiripKanan = temp.pKiri.pKanan;

                    temp.pKiri.pKanan = pKiripKanan.pKiri;
                    if (temp.pKiri.pKanan != null)
                        temp.pKiri.pKanan.pInduk = temp.pKiri;

                    pKiripKanan.pKiri = temp.pKiri;
                    temp.pKiri.pInduk = pKiripKanan;
                    temp.pKiri = pKiripKanan.pKanan;
                    if (temp.pKiri != null)
                        temp.pKiri.pInduk = temp;

                    pKiripKanan.pKanan = temp;
                    temp.pInduk = pKiripKanan;
                    pKiripKanan.pInduk = parent;

                    if (parent == null)
                        root = pKiripKanan;
                    else if (parent.pKiri == temp)
                        parent.pKiri = pKiripKanan;
                    else
                        parent.pKanan = pKiripKanan;

                    temp.tinggi = Math.max(tinggi(temp.pKiri), tinggi(temp.pKanan)) + 1;
                    temp = pKiripKanan;
                    temp.tinggi = Math.max(tinggi(temp.pKiri), tinggi(temp.pKanan)) + 1;
                }
                // kasus 4 algoritma AVL (Right-Left Case)
                else if (tinggi(temp.pKanan) - tinggi(temp.pKiri) >= 2 &&
                        tinggi(temp.pKanan.pKiri) >= tinggi(temp.pKanan.pKanan)) {
                    AVLNode parent = temp.pInduk;
                    AVLNode pKananpKiri = temp.pKanan.pKiri;

                    temp.pKanan.pKiri = pKananpKiri.pKanan;
                    if (temp.pKanan.pKiri != null)
                        temp.pKanan.pKiri.pInduk = temp.pKanan;

                    pKananpKiri.pKanan = temp.pKanan;
                    temp.pKanan.pInduk = pKananpKiri;
                    temp.pKanan = pKananpKiri.pKiri;

                    if (temp.pKanan != null)
                        temp.pKanan.pInduk = temp;

                    pKananpKiri.pKiri = temp;
                    temp.pInduk = pKananpKiri;
                    pKananpKiri.pInduk = parent;

                    if (parent == null)
                        root = pKananpKiri;
                    else if (parent.pKanan == temp)
                        parent.pKanan = pKananpKiri;
                    else
                        parent.pKiri = pKananpKiri;

                    temp.tinggi = Math.max(tinggi(temp.pKiri), tinggi(temp.pKanan)) + 1;
                    temp = pKananpKiri;
                    temp.tinggi = Math.max(tinggi(temp.pKiri), tinggi(temp.pKanan)) + 1;
                }
                temp = temp.pInduk;
            }
            return true;
        }
    }

    public int tinggi() {
        return root == null ? 0 : root.tinggi;
    }

    private int tinggi(AVLNode node) {
        return node == null ? 0 : node.tinggi;
    }

    public void inOrderTraversal() {
        inOrder(root);
    }

    private void inOrder(AVLNode r) {
        if (r == null)
            return;
        inOrder(r.pKiri);
        System.out.printf("-%d", r.data);
        inOrder(r.pKanan);
    }

    public static void main(String[] args) {
        AVLTSoal2 t = new AVLTSoal2();
        t.sisipDt(3);
        t.inOrderTraversal();
        System.out.println();
        t.sisipDt(4);
        t.inOrderTraversal();
        System.out.println();
        t.sisipDt(6);
        t.inOrderTraversal();
        System.out.println();
        t.sisipDt(5);
        t.inOrderTraversal();
        System.out.println();
        t.sisipDt(15);
        t.inOrderTraversal();
        System.out.println();
        t.sisipDt(10);
        t.inOrderTraversal();
        System.out.println();
        t.sisipDt(20);
        t.inOrderTraversal();
        System.out.println();
        t.sisipDt(17);
        t.inOrderTraversal();
        System.out.println();
        t.sisipDt(25);
        t.inOrderTraversal();
        System.out.println();
    }
}
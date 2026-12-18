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

public class AVLTugas {
    private AVLNode root;

    public AVLTugas() {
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

    private AVLNode putarKiriKanan(AVLNode temp) {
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
        return pKiripKanan;
    }

    private AVLNode putarKananKiri(AVLNode temp) {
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
        return pKananpKiri;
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
                temp.tinggi = Math.max(tinggi(temp.pKiri), tinggi(temp.pKanan)) + 1;
                int balance = tinggi(temp.pKiri) - tinggi(temp.pKanan);

                if (balance > 1 && dt < temp.pKiri.data)
                    temp = putarKanan(temp);
                else if (balance < -1 && dt > temp.pKanan.data)
                    temp = putarKiri(temp);
                else if (balance > 1 && dt > temp.pKiri.data)
                    temp = putarKiriKanan(temp);
                else if (balance < -1 && dt < temp.pKanan.data)
                    temp = putarKananKiri(temp);

                temp = temp.pInduk;
            }
            return true;
        }
    }

    // METHOD HAPUS DATA (TUGAS 10.10)
    public boolean hapusDt(int dt) {
        AVLNode curr = root;
        // Cari node yang akan dihapus
        while (curr != null && curr.data != dt) {
            if (dt < curr.data)
                curr = curr.pKiri;
            else
                curr = curr.pKanan;
        }
        if (curr == null)
            return false; // Data tidak ditemukan

        AVLNode startBalanceNode = null;

        // KONDISI 1: Node adalah Daun (Tidak punya anak)
        if (curr.pKiri == null && curr.pKanan == null) {
            if (curr == root)
                root = null;
            else {
                if (curr.pInduk.pKiri == curr)
                    curr.pInduk.pKiri = null;
                else
                    curr.pInduk.pKanan = null;
            }
            startBalanceNode = curr.pInduk;
        }
        // KONDISI 2: Node punya 1 Anak
        else if (curr.pKiri == null || curr.pKanan == null) {
            AVLNode child = (curr.pKiri != null) ? curr.pKiri : curr.pKanan;
            if (curr == root) {
                root = child;
                root.pInduk = null;
            } else {
                if (curr.pInduk.pKiri == curr)
                    curr.pInduk.pKiri = child;
                else
                    curr.pInduk.pKanan = child;
                child.pInduk = curr.pInduk;
            }
            startBalanceNode = curr.pInduk;
        }
        // KONDISI 3: Node punya 2 Anak
        else {
            AVLNode successor = curr.pKanan;
            while (successor.pKiri != null)
                successor = successor.pKiri; // Cari nilai terkecil di subtree kanan

            curr.data = successor.data; // Timpa data dengan successor
            startBalanceNode = successor.pInduk;
            AVLNode child = successor.pKanan;

            if (successor.pInduk.pKiri == successor)
                successor.pInduk.pKiri = child;
            else
                successor.pInduk.pKanan = child;
            if (child != null)
                child.pInduk = successor.pInduk;
        }

        // REBALANCING AVL TREE DARI NODE YANG DIHAPUS KE ATAS
        AVLNode temp = startBalanceNode;
        while (temp != null) {
            temp.tinggi = Math.max(tinggi(temp.pKiri), tinggi(temp.pKanan)) + 1;
            int balance = tinggi(temp.pKiri) - tinggi(temp.pKanan);

            if (balance >= 2) {
                int leftBalance = tinggi(temp.pKiri.pKiri) - tinggi(temp.pKiri.pKanan);
                if (leftBalance >= 0)
                    temp = putarKanan(temp);
                else
                    temp = putarKiriKanan(temp);
            } else if (balance <= -2) {
                int rightBalance = tinggi(temp.pKanan.pKiri) - tinggi(temp.pKanan.pKanan);
                if (rightBalance <= 0)
                    temp = putarKiri(temp);
                else
                    temp = putarKananKiri(temp);
            }
            temp = temp.pInduk;
        }
        return true;
    }

    public int tinggi() {
        return root == null ? 0 : root.tinggi;
    }

    private int tinggi(AVLNode node) {
        return node == null ? 0 : node.tinggi;
    }

    public void inOrderTraversal() {
        inOrder(root);
        System.out.println();
    }

    private void inOrder(AVLNode r) {
        if (r == null)
            return;
        inOrder(r.pKiri);
        System.out.printf("-%d", r.data);
        inOrder(r.pKanan);
    }

    public static void main(String[] args) {
        AVLTugas t = new AVLTugas();
        int[] data = { 3, 4, 6, 5, 15, 10, 20, 17, 25 };
        System.out.println("Proses Insert Data:");
        for (int d : data) {
            t.sisipDt(d);
            t.inOrderTraversal();
        }

        System.out.println("\nProses Delete Data:");
        System.out.println("Hapus 25 (Daun):");
        t.hapusDt(25);
        t.inOrderTraversal();

        System.out.println("Hapus 6 (1 Anak/Daun):");
        t.hapusDt(6);
        t.inOrderTraversal();

        System.out.println("Hapus 10 (2 Anak):");
        t.hapusDt(10);
        t.inOrderTraversal();
    }
}
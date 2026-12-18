public class CompleteBinaryTreeArray {
    private int[] data;
    private int jumlah;

    public CompleteBinaryTreeArray(int kapasitas) {
        data = new int[kapasitas];
        jumlah = 0;
    }

    public void tambah(int nilai) {
        if (jumlah == data.length) {
            System.out.println("Tree penuh, " + nilai + " tidak masuk");
            return;
        }
        data[jumlah] = nilai;
        jumlah++;
    }

    public void tampilStruktur() {
        System.out.println("Index\tData\tKiri\tKanan\tParent");
        for (int i = 0; i < jumlah; i++) {
            int kiri = 2 * i + 1;
            int kanan = 2 * i + 2;
            int parent = (i - 1) / 2;

            String k = (kiri < jumlah) ? "" + data[kiri] : "-";
            String r = (kanan < jumlah) ? "" + data[kanan] : "-";
            String p = (i == 0) ? "-" : "" + data[parent];

            System.out.println(i + "\t" + data[i] + "\t" + k
                    + "\t" + r + "\t" + p);
        }
    }

    public void preorder(int i) {
        if (i >= jumlah)
            return;
        System.out.print(data[i] + " ");
        preorder(2 * i + 1);
        preorder(2 * i + 2);
    }

    public void inorder(int i) {
        if (i >= jumlah)
            return;
        inorder(2 * i + 1);
        System.out.print(data[i] + " ");
        inorder(2 * i + 2);
    }

    public void postorder(int i) {
        if (i >= jumlah)
            return;
        postorder(2 * i + 1);
        postorder(2 * i + 2);
        System.out.print(data[i] + " ");
    }

    public void levelOrder() {
        for (int i = 0; i < jumlah; i++) {
            System.out.print(data[i] + " ");
        }
    }

    public static void main(String[] args) {
        CompleteBinaryTreeArray tree = new CompleteBinaryTreeArray(10);
        int[] nilai = { 10, 20, 30, 40, 50, 60, 70 };

        System.out.println("Menambahkan data ke Complete Binary Tree:");
        for (int n : nilai) {
            System.out.print(n + " ");
            tree.tambah(n);
        }

        System.out.println("\n\nStruktur Tree (Array):");
        tree.tampilStruktur();

        System.out.println("\nPreorder traversal");
        tree.preorder(0);

        System.out.println("\n\nInorder traversal");
        tree.inorder(0);

        System.out.println("\n\nPostorder traversal");
        tree.postorder(0);

        System.out.println("\n\nLevel order traversal");
        tree.levelOrder();
        System.out.println();
    }
}

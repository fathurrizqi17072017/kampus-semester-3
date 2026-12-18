package Modul9;

class Node {
    int data;
    Node nodeKiri;
    Node nodeKanan;

    public Node(int dt) {
        data = dt;
        nodeKiri = nodeKanan = null;
    }

    public void sisipDt(int dtSisip) {
        if (dtSisip < data) {
            if (nodeKiri == null)
                nodeKiri = new Node(dtSisip);
            else
                nodeKiri.sisipDt(dtSisip);
        } else if (dtSisip > data) {
            if (nodeKanan == null)
                nodeKanan = new Node(dtSisip);
            else
                nodeKanan.sisipDt(dtSisip);
        }
    }
}

public class Tree {
    private Node root;

    public Tree() {
        root = null;
    }

    public void sisipDtNode(int dtSisip) {
        if (root == null)
            root = new Node(dtSisip);
        else
            root.sisipDt(dtSisip);
    }

    public void preorderTraversal() {
        preorder(root);
    }

    private void preorder(Node node) {
        if (node == null)
            return;
        System.out.printf("%d ", node.data);
        preorder(node.nodeKiri);
        preorder(node.nodeKanan);
    }

    public void inorderTraversal() {
        inorder(root);
    }

    private void inorder(Node node) {
        if (node == null)
            return;
        inorder(node.nodeKiri);
        System.out.printf("%d ", node.data);
        inorder(node.nodeKanan);
    }

    public void postorderTraversal() {
        postorder(root);
    }

    private void postorder(Node node) {
        if (node == null)
            return;
        postorder(node.nodeKiri);
        postorder(node.nodeKanan);
        System.out.printf("%d ", node.data);
    }

    // Method panjang: menerima pohon biner, mengembalikan jumlah level
    public static int hitungLevel(Tree pohon) {
        return levelRekursif(pohon.root);
    }

    private static int levelRekursif(Node node) {
        if (node == null)
            return 0;
        return 1 + Math.max(levelRekursif(node.nodeKiri),
                levelRekursif(node.nodeKanan));
    }

    public static void main(String args[]) {
        Tree pohon = new Tree();
        int[] data = { 50, 30, 70, 20, 40, 60, 80, 35, 45, 65 };

        System.out.println("Sisip nilai data berikut: ");
        for (int nilai : data) {
            System.out.print(nilai + " ");
            pohon.sisipDtNode(nilai);
        }

        System.out.println("\n\nPreorder traversal");
        pohon.preorderTraversal();

        System.out.println("\n\nInorder traversal");
        pohon.inorderTraversal();

        System.out.println("\n\nPostorder traversal");
        pohon.postorderTraversal();
        System.out.println("\n");

        System.out.println("Jumlah level : " + Tree.hitungLevel(pohon));
    }
}
public class Graph {
    private class Node {
        private int data;
        private Node next;

        public Node(int dt, Node n) {
            data = dt;
            next = n;
        }

        public int getDt() {
            return data;
        }

        public Node getNext() {
            return next;
        }
    }

    private Node[] node;
    private int jNode;

    public Graph(int n) {
        jNode = n;
        node = new Node[jNode];
    }

    public void addAdj(int head, int adj) {
        Node n = new Node(adj, node[head]);
        node[head] = n;
    }

    public void cetak(String komentar) {
        System.out.println(komentar);
        for (int i = 0; i < jNode; i++) {
            System.out.print("[" + i + "]");
            Node n = node[i];
            while (n != null) {
                System.out.print("->" + n.getDt());
                n = n.getNext();
            }
            System.out.println();
        }
    }

    // JAWABAN NOMOR 1: Menghitung Edge Keluar (Out-Degree)
    public int getEdgeKeluar(int target) {
        int count = 0;
        Node n = node[target];
        while (n != null) {
            count++;
            n = n.getNext();
        }
        return count;
    }

    // JAWABAN NOMOR 1: Menghitung Edge Masuk (In-Degree)
    public int getEdgeMasuk(int target) {
        int count = 0;
        for (int i = 0; i < jNode; i++) {
            Node n = node[i];
            while (n != null) {
                if (n.getDt() == target)
                    count++;
                n = n.getNext();
            }
        }
        return count;
    }

    // JAWABAN NOMOR 2: Menghitung Jumlah Tetangga
    public int getJumlahTetangga(int target) {
        return getEdgeKeluar(target);
    }

    public static void main(String[] args) {
        Graph g = new Graph(5);
        g.addAdj(0, 3);
        g.addAdj(0, 1);
        g.addAdj(1, 4);
        g.addAdj(1, 2);
        g.addAdj(2, 4);
        g.addAdj(2, 1);
        g.addAdj(4, 3);

        g.cetak("Kondisi Awal Graph");

        int cekNode = 1;
        System.out.println("\nAnalisis pada Node " + cekNode + ":");
        System.out.println("Jumlah Edge Keluar (Nomor 1): " + g.getEdgeKeluar(cekNode));
        System.out.println("Jumlah Edge Masuk (Nomor 1) : " + g.getEdgeMasuk(cekNode));
        System.out.println("Jumlah Tetangga (Nomor 2)   : " + g.getJumlahTetangga(cekNode));
    }
}
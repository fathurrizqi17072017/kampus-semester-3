public class Tugas5 {
    private int[][] matrix;
    private int jNode;

    public Tugas5(int n) {
        jNode = n;
        matrix = new int[jNode][jNode];
    }

    public void addAdj(int head, int adj, int jarak) {
        matrix[head][adj] = jarak;
    }

    public void cetak(String komentar) {
        System.out.println(komentar);
        System.out.print("    ");
        for (int i = 0; i < jNode; i++) {
            System.out.print("[" + i + "] ");
        }
        System.out.println();

        for (int i = 0; i < jNode; i++) {
            System.out.print("[" + i + "]  ");
            for (int j = 0; j < jNode; j++) {
                System.out.print(matrix[i][j] + "   ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Tugas5 g = new Tugas5(5);
        g.addAdj(0, 3, 5);
        g.addAdj(0, 1, 2);
        g.addAdj(1, 4, 4);
        g.addAdj(1, 2, 3);
        g.addAdj(2, 4, 1);
        g.addAdj(2, 1, 3);
        g.addAdj(4, 3, 2);

        g.cetak("Representasi Graf Berbobot (Adjacency Matrix dengan Jarak):");
    }
}
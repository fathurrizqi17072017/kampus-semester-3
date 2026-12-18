public class Tugas6 {
    private int[][] matrix;
    private int jNode;

    public Tugas6(int n) {
        jNode = n;
        matrix = new int[jNode][jNode];
    }

    public void addAdj(int head, int adj, int jarak) {
        matrix[head][adj] = jarak;
    }

    public void cariJarakTerpendek(int asal, int tujuan) {
        int[] jarakTerpendek = new int[jNode];
        boolean[] dikunjungi = new boolean[jNode];

        for (int i = 0; i < jNode; i++) {
            jarakTerpendek[i] = Integer.MAX_VALUE;
            dikunjungi[i] = false;
        }

        jarakTerpendek[asal] = 0;

        for (int count = 0; count < jNode - 1; count++) {
            int u = cariNodeMinimum(jarakTerpendek, dikunjungi);
            if (u == -1)
                break;

            dikunjungi[u] = true;

            for (int v = 0; v < jNode; v++) {
                if (!dikunjungi[v] && matrix[u][v] != 0 &&
                        jarakTerpendek[u] != Integer.MAX_VALUE &&
                        jarakTerpendek[u] + matrix[u][v] < jarakTerpendek[v]) {

                    jarakTerpendek[v] = jarakTerpendek[u] + matrix[u][v];
                }
            }
        }

        if (jarakTerpendek[tujuan] == Integer.MAX_VALUE) {
            System.out.println("Tidak ada jalur dari node " + asal + " ke node " + tujuan);
        } else {
            System.out.println(
                    "Jarak terpendek dari node " + asal + " ke node " + tujuan + " adalah: " + jarakTerpendek[tujuan]);
        }
    }

    private int cariNodeMinimum(int[] jarak, boolean[] dikunjungi) {
        int min = Integer.MAX_VALUE;
        int minIndex = -1;

        for (int v = 0; v < jNode; v++) {
            if (!dikunjungi[v] && jarak[v] <= min) {
                min = jarak[v];
                minIndex = v;
            }
        }
        return minIndex;
    }

    public static void main(String[] args) {
        Tugas6 g = new Tugas6(5);
        g.addAdj(0, 3, 5);
        g.addAdj(0, 1, 2);
        g.addAdj(1, 4, 4);
        g.addAdj(1, 2, 3);
        g.addAdj(2, 4, 1);
        g.addAdj(2, 1, 3);
        g.addAdj(4, 3, 2);

        g.cariJarakTerpendek(0, 3);
        g.cariJarakTerpendek(0, 4);
        g.cariJarakTerpendek(1, 3);
    }
}
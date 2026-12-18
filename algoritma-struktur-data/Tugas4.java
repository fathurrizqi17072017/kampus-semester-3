import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Tugas4 {
    private int[][] matrix;
    private int jNode;

    public Tugas4(int n) {
        jNode = n;
        matrix = new int[jNode][jNode];
    }

    public void addAdj(int head, int adj) {
        matrix[head][adj] = 1;
    }

    public void BFS(int start) {
        boolean[] visited = new boolean[jNode];
        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.add(start);

        System.out.print("Hasil Penelusuran BFS (mulai dari " + start + "): ");
        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.print(current + " ");

            for (int i = 0; i < jNode; i++) {
                if (matrix[current][i] == 1 && !visited[i]) {
                    visited[i] = true;
                    queue.add(i);
                }
            }
        }
        System.out.println();
    }

    public void DFS(int start) {
        boolean[] visited = new boolean[jNode];
        Stack<Integer> stack = new Stack<>();

        stack.push(start);

        System.out.print("Hasil Penelusuran DFS (mulai dari " + start + "): ");
        while (!stack.isEmpty()) {
            int current = stack.pop();

            if (!visited[current]) {
                visited[current] = true;
                System.out.print(current + " ");
            }

            for (int i = jNode - 1; i >= 0; i--) {
                if (matrix[current][i] == 1 && !visited[i]) {
                    stack.push(i);
                }
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Tugas4 g = new Tugas4(5);
        g.addAdj(0, 3);
        g.addAdj(0, 1);
        g.addAdj(1, 4);
        g.addAdj(1, 2);
        g.addAdj(2, 4);
        g.addAdj(2, 1);
        g.addAdj(4, 3);

        g.BFS(0);
        g.DFS(0);
    }
}
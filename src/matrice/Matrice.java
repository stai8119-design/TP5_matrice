package matrice;

public class Matrice {

    static void affiche(int[][] grid) {
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[r].length; c++) {
                System.out.print(grid[r][c] + "\t");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        int size = Integer.parseInt(args.length > 0 ? args[0] : "10");

        int[][] grid = new int[size][size];
        int[] lineSums = new int[size];

        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[r].length; c++) {
                grid[r][c] = (int) (Math.random() * 10);
            }
        }

        affiche(grid);

        ThreadSom[] workers = new ThreadSom[size];

        for (int r = 0; r < size; r++) {
            workers[r] = new ThreadSom(grid[r]);
            workers[r].start();
        }

        for (int r = 0; r < size; r++) {
            workers[r].join();
        }

        for (int r = 0; r < size; r++) {
            lineSums[r] = workers[r].lineTotal;
            System.out.println(lineSums[r]);
        }

        int grandTotal = 0;
        for (int r = 0; r < size; r++) {
            grandTotal += lineSums[r];
        }

        System.out.println("Somme = " + grandTotal);
    }
}
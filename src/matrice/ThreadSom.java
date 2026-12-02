package matrice;

public class ThreadSom extends Thread {

    int[] rowData = null;
    int lineTotal = 0;

    public ThreadSom(int[] rowData) {
        this.rowData = rowData;
    }

    @Override
    public void run() {
        int idx = 0;
        while (idx < rowData.length) {
            lineTotal += rowData[idx];
            idx++;
        }
    }
}
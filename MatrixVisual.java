import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class MatrixVisual {

    public static void main(String[] args) {
        int[][] matrix = {
            {19, 22},
            {43, 50}
        };

        JFrame frame = new JFrame("Visualisasi Matriks");
        String[] column = {"Kolom 1", "Kolom 2"};
        DefaultTableModel model = new DefaultTableModel(column, 0);

        for (int[] row : matrix) {
            model.addRow(new Object[]{row[0], row[1]});
        }

        JTable table = new JTable(model);
        frame.add(new JScrollPane(table));

        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
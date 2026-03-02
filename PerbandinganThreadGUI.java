import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class PerbandinganThreadGUI extends JFrame {

    private List<JProgressBar> serialList = new ArrayList<>();
    private List<JProgressBar> parallelList = new ArrayList<>();

    private JLabel labelSerialTime = new JLabel("Durasi: - ms", JLabel.CENTER);
    private JLabel labelParallelTime = new JLabel("Durasi: - ms", JLabel.CENTER);

    private JButton btnRun = new JButton("Mulai Uji");

    public PerbandinganThreadGUI() {

        setTitle("Visualisasi Perbandingan Thread");
        setSize(900, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        JPanel content = new JPanel(new GridLayout(1,2,25,0));
        content.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        content.add(buatPanel("PROSES BERURUTAN (SERIAL)", serialList, new Color(255,235,235)));
        content.add(buatPanel("PROSES BERSAMAAN (PARALEL)", parallelList, new Color(235,255,235)));

        add(content, BorderLayout.CENTER);
        add(buatPanelBawah(), BorderLayout.SOUTH);

        btnRun.addActionListener(e -> mulaiEksekusi());
    }

    private JPanel buatPanel(String judul, List<JProgressBar> listBar, Color warna) {

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(warna);
        panel.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        JLabel title = new JLabel(judul, JLabel.CENTER);
        title.setFont(new Font("Verdana", Font.BOLD, 14));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(Box.createVerticalStrut(10));
        panel.add(title);
        panel.add(Box.createVerticalStrut(15));

        for(int i=0; i<4; i++){
            JProgressBar bar = new JProgressBar(0,100);
            bar.setStringPainted(true);
            bar.setMaximumSize(new Dimension(300,25));
            listBar.add(bar);
            panel.add(bar);
            panel.add(Box.createVerticalStrut(10));
        }

        if(listBar == serialList){
            panel.add(labelSerialTime);
        } else {
            panel.add(labelParallelTime);
        }

        panel.add(Box.createVerticalStrut(10));

        return panel;
    }

    private JPanel buatPanelBawah(){
        JPanel bawah = new JPanel(new BorderLayout());

        JLabel deskripsi = new JLabel(
                "<html><center>"
                        + "<b>Serial:</b> Dieksekusi satu per satu.<br>"
                        + "<b>Paralel:</b> Dieksekusi bersamaan dengan multi-thread."
                        + "</center></html>",
                JLabel.CENTER
        );

        bawah.add(deskripsi, BorderLayout.CENTER);
        bawah.add(btnRun, BorderLayout.SOUTH);

        return bawah;
    }

    private void mulaiEksekusi(){

        btnRun.setEnabled(false);
        resetProgress();

        // SERIAL
        Thread serialThread = new Thread(() -> {
            long start = System.currentTimeMillis();

            for(JProgressBar bar : serialList){
                simulasiKerja(bar);
            }

            long end = System.currentTimeMillis();
            labelSerialTime.setText("Durasi: " + (end - start) + " ms");
            btnRun.setEnabled(true);
        });

        // PARALEL
        Thread parallelThread = new Thread(() -> {
            long start = System.currentTimeMillis();

            List<Thread> workers = new ArrayList<>();

            for(JProgressBar bar : parallelList){
                Thread t = new Thread(() -> simulasiKerja(bar));
                workers.add(t);
                t.start();
            }

            for(Thread t : workers){
                try {
                    t.join();
                } catch (InterruptedException ignored) {}
            }

            long end = System.currentTimeMillis();
            labelParallelTime.setText("Durasi: " + (end - start) + " ms");
        });

        serialThread.start();
        parallelThread.start();
    }

    private void simulasiKerja(JProgressBar bar){

        for(int i=0; i<=100; i++){
            int value = i;
            SwingUtilities.invokeLater(() -> bar.setValue(value));

            try{
                Thread.sleep(20);
            } catch (InterruptedException ignored){}
        }
    }

    private void resetProgress(){
        for(JProgressBar b : serialList) b.setValue(0);
        for(JProgressBar b : parallelList) b.setValue(0);

        labelSerialTime.setText("Menghitung...");
        labelParallelTime.setText("Menghitung...");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new PerbandinganThreadGUI().setVisible(true);
        });
    }
}
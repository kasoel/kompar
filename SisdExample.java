public class SisdExample {
    public static void main(String[] args) {
        int[] data = {1, 2, 3, 4, 5};
        
        System.out.println("--- SISD (Sequential) ---");
        for (int i = 0; i < data.length; i++) {
            // Satu instruksi (kali 2) untuk satu data tunggal
            int hasil = data[i] * 2;
            System.out.println("Hasil: " + hasil);
        }
    }
}
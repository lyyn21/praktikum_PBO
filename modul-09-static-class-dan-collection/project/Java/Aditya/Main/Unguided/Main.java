import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<ExperimentResult> daftar = new ArrayList<>();
        daftar.add(new ExperimentResult("Logistic Regression", 0.82, 12));
        daftar.add(new ExperimentResult("Random Forest", 0.91, 45));
        daftar.add(new ExperimentResult("SVM", 0.87, 60));
        daftar.add(new ExperimentResult("KNN", 0.79, 5));
        daftar.add(new ExperimentResult("Decision Tree", 0.84, 8));

        // 1. Jumlah eksperimen (static method)
        System.out.println("Jumlah eksperimen: " + ExperimentResult.getJumlahEksperimen());

        // 2. Sorted by akurasi (Comparable)
        System.out.println("\nSorted by akurasi");
        Collections.sort(daftar);
        for (ExperimentResult e : daftar) {
            System.out.println(e);
        }

        // 3. Sorted by waktu training (Comparator)
        System.out.println("\nSorted by waktu training");
        Collections.sort(daftar, new WaktuTrainingComparator());
        for (ExperimentResult e : daftar) {
            System.out.println(e);
        }

        // 4. Filtering akurasi minimal 0.85 (lambda)
        // Diurutkan kembali berdasarkan akurasi agar sesuai contoh output
        System.out.println("\nModel dengan akurasi minimal 0.85");
        List<ExperimentResult> sortedAkurasi = new ArrayList<>(daftar);
        Collections.sort(sortedAkurasi);
        sortedAkurasi.stream()
                .filter(e -> e.getAkurasi() >= 0.85)
                .forEach(System.out::println);

        // 5. Pencarian model "KNN" (lambda), null jika tidak ditemukan
        System.out.println("\nPencarian model KNN");
        ExperimentResult hasil = daftar.stream()
                .filter(e -> e.getNamaModel().equals("KNN"))
                .findFirst()
                .orElse(null);
        System.out.println(hasil);
    }
}
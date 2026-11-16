import java.util.Comparator;

// Mengurutkan berdasarkan waktu training dari tercepat ke terlama
public class WaktuTrainingComparator implements Comparator<ExperimentResult> {
    @Override
    public int compare(ExperimentResult a, ExperimentResult b) {
        return Integer.compare(a.getWaktuTraining(), b.getWaktuTraining());
    }
}
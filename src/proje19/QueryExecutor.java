package proje19;
import java.util.List;
public class QueryExecutor {

    public void execute(List<String> plan) {
        System.out.println("\n[Executor] Sorgu Çalıştırma Katmanı Başlatılıyor...");
        System.out.println("------------------------------------------------");

        for (String step : plan) {
            System.out.println("MOTOR (Processing): " + step);

            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                System.err.println("Thread Interrupted: " + e.getMessage());
            }
        }

        System.out.println("------------------------------------------------");
        System.out.println("[Executor] İşlem Tamamlandı. Sonuç Seti Hazır.\n");
    }
}
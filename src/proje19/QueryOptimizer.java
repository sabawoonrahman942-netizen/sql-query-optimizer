package proje19;

import java.util.ArrayList;
import java.util.List;

public class QueryOptimizer {


    public List<String> optimize(SqlParser.ParsedQuery query) {
        System.out.println("[Optimizer] Maliyet Bazlı Optimizasyon Başlatılıyor...");


        List<String> executionPlan = new ArrayList<>();

        executionPlan.add("1. ADIM: Tablo Erişimi (Access Path) -> " + query.fromTable);


        if (query.whereClause != null) {
            executionPlan.add("2. ADIM (OPTIMIZED): Predicate Pushdown Uygulandı (WHERE " + query.whereClause + ")");
            executionPlan.add("   -> Filtreleme veri yükleme sırasında yapıldı, RAM kullanımı azaltıldı");
        } else {

            executionPlan.add("2. ADIM: Full Table Scan (Tüm Tablo Taraması - Yüksek Maliyet)");
        }


        executionPlan.add("3. ADIM: Projection (Kolon Seçimi) -> " + query.selectClause);


        if (query.orderBy != null) {

            if (query.orderBy.equalsIgnoreCase("id")) {

                executionPlan.add("4. ADIM (İPTAL EDİLDİ): Sort Operation (ORDER BY id)");
                executionPlan.add("   -> 'id' Primary Key (Clustered Index), veri zaten sıralı, Sort maliyeti: 0");
            } else {

                executionPlan.add("4. ADIM: Sort Operation (Sıralama İşlemi) -> " + query.orderBy);
            }
        }

        return executionPlan;
    }
}
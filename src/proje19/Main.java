package proje19;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        SqlParser parser = new SqlParser();
        QueryOptimizer optimizer = new QueryOptimizer();

        QueryExecutor executor = new QueryExecutor();

        System.out.println("=== PROJE 19: VERİTABANI SORGU OPTİMİZASYONU ===\n");


        String sql1 = "SELECT name, age FROM Users WHERE age > 18 ORDER BY id";
        System.out.println("Sorgu 1: " + sql1);


        SqlParser.ParsedQuery parsed1 = parser.parse(sql1);

        List<String> plan1 = optimizer.optimize(parsed1);

        executor.execute(plan1);

        System.out.println("\n-------------------------------\n");

        String sql2 = "SELECT * FROM Products WHERE price < 100 ORDER BY name";
        System.out.println("Sorgu 2: " + sql2);

        SqlParser.ParsedQuery parsed2 = parser.parse(sql2);

        List<String> plan2 = optimizer.optimize(parsed2);

        executor.execute(plan2);
    }
}   
package proje19;

public class SqlParser {


    public static class ParsedQuery {
        public String selectClause;
        public String fromTable;
        public String whereClause;
        public String orderBy;
    }


    public ParsedQuery parse(String sql) {
        System.out.println("[Parser] Sözdizimi Analizi Başlatılıyor: " + sql);
        ParsedQuery query = new ParsedQuery();

        String upperSql = sql.toUpperCase();

        int fromIndex = upperSql.indexOf("FROM");
        int whereIndex = upperSql.indexOf("WHERE");
        int orderIndex = upperSql.indexOf("ORDER BY");

        query.selectClause = sql.substring(7, fromIndex).trim();

        int endOfFrom = (whereIndex != -1) ? whereIndex : (orderIndex != -1 ? orderIndex : sql.length());
        query.fromTable = sql.substring(fromIndex + 5, endOfFrom).trim();

        if (whereIndex != -1) {
            int endOfWhere = (orderIndex != -1) ? orderIndex : sql.length();
            query.whereClause = sql.substring(whereIndex + 6, endOfWhere).trim();
        }


        if (orderIndex != -1) {
            query.orderBy = sql.substring(orderIndex + 9).trim();
        }

        return query;
    }
}
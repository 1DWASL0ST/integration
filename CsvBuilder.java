import org.apache.camel.BindToRegistry;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

@BindToRegistry("csvBuilder")
public class CsvBuilder {

    public String build(List<Map<String, Object>> rows) {
        StringJoiner csv = new StringJoiner("\n");

        for (Map<String, Object> row : rows) {
            StringJoiner line = new StringJoiner(";");

            line.add(escape(row.get("spare_code")));
            line.add(escape(row.get("spare_name")));
            line.add(escape(row.get("spare_description")));
            line.add(escape(row.get("spare_type")));
            line.add(escape(row.get("spare_status")));
            line.add(escape(formatPrice(row.get("price"))));
            line.add(escape(row.get("quantity")));
            line.add(escape(row.get("updated_at")));

            csv.add(line.toString());
        }

        return csv.toString();
    }

    private static String formatPrice(Object value) {
        if (value == null) {
            return "";
        }

        return new BigDecimal(value.toString())
            .stripTrailingZeros()
            .toPlainString();
    }

    private static String escape(Object value) {
        if (value == null) {
            return "";
        }

        String text = value.toString();

        if (text.contains(";")
                || text.contains("\"")
                || text.contains("\n")
                || text.contains("\r")) {
            return "\"" + text.replace("\"", "\"\"") + "\"";
        }

        return text;
    }
}
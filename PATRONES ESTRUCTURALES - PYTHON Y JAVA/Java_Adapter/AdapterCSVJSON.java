import java.io.*;
import java.util.*;

interface DataHandler {
    void write(String path, List<Map<String, Object>> data) throws Exception;
    List<Map<String, Object>> read(String path) throws Exception;
}

// CSV Handler
class CSVHandler implements DataHandler {
    @Override
    public void write(String path, List<Map<String, Object>> data) throws Exception {
        if (data.isEmpty()) return;
        BufferedWriter writer = new BufferedWriter(new FileWriter(path));
        // Header
        String header = String.join(",", data.get(0).keySet());
        writer.write(header);
        writer.newLine();
        // Rows
        for (Map<String, Object> row : data) {
            writer.write(String.join(",", row.values().stream().map(Object::toString).toArray(String[]::new)));
            writer.newLine();
        }
        writer.close();
    }

    @Override
    public List<Map<String, Object>> read(String path) throws Exception {
        List<Map<String, Object>> result = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader(path));
        String[] headers = reader.readLine().split(",");
        String line;
        while ((line = reader.readLine()) != null) {
            String[] values = line.split(",");
            Map<String, Object> row = new HashMap<>();
            for (int i = 0; i < headers.length; i++) row.put(headers[i], values[i]);
            result.add(row);
        }
        reader.close();
        return result;
    }
}

// JSON Handler simple sin librerías externas
class JSONHandler implements DataHandler {

    @Override
    public void write(String path, List<Map<String, Object>> data) throws Exception {
        PrintWriter writer = new PrintWriter(new FileWriter(path));
        writer.println("[");
        for (int i = 0; i < data.size(); i++) {
            Map<String, Object> row = data.get(i);
            writer.print("  {");
            int j = 0;
            for (String key : row.keySet()) {
                writer.print("\"" + key + "\": \"" + row.get(key) + "\"");
                if (j < row.size() - 1) writer.print(", ");
                j++;
            }
            writer.print("}");
            if (i < data.size() - 1) writer.println(",");
            else writer.println();
        }
        writer.println("]");
        writer.close();
    }

    @Override
    public List<Map<String, Object>> read(String path) throws Exception {
        // Lectura muy simple: solo retorna líneas como Map con key= "line"
        List<Map<String, Object>> result = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader(path));
        String line;
        while ((line = reader.readLine()) != null) {
            Map<String, Object> row = new HashMap<>();
            row.put("line", line.trim());
            result.add(row);
        }
        reader.close();
        return result;
    }
}

// Adapter
class DataAdapter {
    private DataHandler handler;

    public DataAdapter(DataHandler handler) {
        this.handler = handler;
    }

    public void write(String path, List<Map<String, Object>> data) throws Exception {
        handler.write(path, data);
    }

    public List<Map<String, Object>> read(String path) throws Exception {
        return handler.read(path);
    }
}

// Uso
public class AdapterCSVJSON {  // 🔹 El nombre coincide con el archivo
    public static void main(String[] args) throws Exception {
        List<Map<String, Object>> data = new ArrayList<>();
        Map<String, Object> row1 = new HashMap<>();
        row1.put("nombre", "Alice"); row1.put("edad", 28);
        Map<String, Object> row2 = new HashMap<>();
        row2.put("nombre", "Bob"); row2.put("edad", 32);
        data.add(row1); data.add(row2);

        DataAdapter csvAdapter = new DataAdapter(new CSVHandler());
        csvAdapter.write("data.csv", data);
        System.out.println("CSV Data: " + csvAdapter.read("data.csv"));

        DataAdapter jsonAdapter = new DataAdapter(new JSONHandler());
        jsonAdapter.write("data.json", data);
        System.out.println("JSON Data: " + jsonAdapter.read("data.json"));
    }
}

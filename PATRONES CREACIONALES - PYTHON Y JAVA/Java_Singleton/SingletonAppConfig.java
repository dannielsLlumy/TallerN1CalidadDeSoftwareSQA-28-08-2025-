package Java_Singleton;

class AppConfig {
    private static AppConfig instance;
    private java.util.HashMap<String, String> settings;

    // ===== CONSTRUCTOR =====
    private AppConfig() {
        settings = new java.util.HashMap<>();
    }

    public static AppConfig getInstance() {
        if (instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }

    public void set(String key, String value) {
        settings.put(key, value);
    }

    public String get(String key) {
        return settings.get(key);
    }
}
// ===== USO =====
public class SingletonAppConfig {
    public static void main(String[] args) {
        AppConfig config1 = AppConfig.getInstance();
        config1.set("theme", "dark");
        config1.set("version", "1,0,0");

        AppConfig config2 = AppConfig.getInstance();
        System.out.println(config2.get("theme"));
        System.out.println(config2.get("version"));

        // ===== VERIFICACIÓN =====
        System.out.println(config1 == config2);
    }
}

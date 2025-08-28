class AppConfig:
    _instance = None

    def __new__(cls, *args, **kwargs):
        if cls._instance is None:
            cls._instance = super(AppConfig, cls).__new__(cls)
            cls._instance.settings = {}
        return cls._instance

    def set(self, key, value):
        self.settings[key] = value
    
    def get(self, key):
        return self.settings.get(key, None)

# ===== USO =====
config1 = AppConfig()
config1.set("theme", "dark")
config1.set("version", "1.0.0")

config2 = AppConfig()
print(config2.get("theme")) 
print(config2.get("version"))

print(config1 is config2)
import csv
import json

# ===== HANDLES CSV =====
class CSVHandler:
    def read(self, path):
        with open(path, newline='') as csvfile:
            reader = csv.DictReader(csvfile)
            return [row for row in reader]
    
    def write(self, path, data):
        if len(data) == 0:
            return
        with open(path, 'w', newline='') as csvfile:
            writer = csv.DictWriter(csvfile, fieldnames=data[0].keys())
            writer.writeheader()
            writer.writerows(data)

# ===== HANDLES JSON =====
class JSONHandler:
    def read(self, path):
        with open(path, "r") as f:
            return json.load(f)
    
    def write(self, path, data):
        with open(path, "w") as f:
            json.dump(data, f)

# ===== ADAPTER =====
class DataAdapter:
    def __init__(self, handler):
        self.handler = handler
    
    def read(self, path):
        return self.handler.read(path)
    
    def write(self, path, data):
        self.handler.write(path, data)

# ===== USO =====
data = [
    {"nombre": "John", "edad": 30},
    {"nombre": "Jane", "edad": 25},
    {"nombre": "Bob", "edad": 40}
]

csv_adapter = DataAdapter(CSVHandler())
csv_adapter.write("data.csv", data)
print("CSV data:", csv_adapter.read("data.csv"))

json_adapter = DataAdapter(JSONHandler())
json_adapter.write("data.json", data)
print("JSON data:", json_adapter.read("data.json"))
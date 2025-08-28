# ===== CADENA DE RESPONSABILIDAD =====
class Handler:
    def __init__(self, next_handler=None):
        self.next_handler = next_handler

    def set_next(self, next_handler):
        self.next_handler = next_handler
        return next_handler

    def handle(self, request):
        if self.next_handler:
            return self.next_handler.handle(request)
        return "Solicitud no atendida"
# ===== MANEJADORES CONCRETOS =====
class Level1Support(Handler):
    def handle(self, request):
        if request.get("level") == 1:
            return f"Nivel 1 atendió: {request['issue']}"
        return super().handle(request)

class Level2Support(Handler):
    def handle(self, request):
        if request.get("level") == 2:
            return f"Nivel 2 atendió: {request['issue']}"
        return super().handle(request)

class Level3Support(Handler):
    def handle(self, request):
        if request.get("level") == 3:
            return f"Nivel 3 atendió: {request['issue']}"
        return super().handle(request)
# ===== USO =====
l1 = Level1Support()
l1.set_next(Level2Support()).set_next(Level3Support())

requests = [
    {"level": 1, "issue": "Problema con la contraseña"},
    {"level": 2, "issue": "Error de software"},
    {"level": 3, "issue": "Fallo en el servidor"},
    {"level": 4, "issue": "Problema desconocido"}
]

for req in requests:
    print(l1.handle(req))

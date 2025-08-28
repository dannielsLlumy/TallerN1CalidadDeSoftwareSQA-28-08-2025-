# ===== SUBSISTEMAS =====
class Pantalla:
    def bajar(self):
        print("Pantalla bajada")
    def subir(self):
        print("Pantalla subida")

class Proyector:
    def encender(self):
        print("Proyector encendido")
    def apagar(self):
        print("Proyector apagado")

class SistemaSonido:
    def encender(self):
        print("Sistema de sonido encendido")
    def apagar(self):
        print("Sistema de sonido apagado")

class ReproductorDVD:
    def encender(self):
        print("Reproductor de DVD encendido")
    def apagar(self):
        print("Reproductor de DVD apagado")

# ===== FACHADA =====
class CineEnCasa:
    def __init__(self):
        self.pantalla = Pantalla()
        self.proyector = Proyector()
        self.sonido = SistemaSonido()
        self.dvd = ReproductorDVD()

    def ver_pelicula(self):
        print("\n Preparando para ver una película...")
        self.pantalla.bajar()
        self.proyector.encender()
        self.sonido.encender()
        self.dvd.encender()
        print("¡Disfruta la película!")

    def terminar_pelicula(self):
        print("\n Terminando la película...")
        self.dvd.apagar()
        self.sonido.apagar()
        self.proyector.apagar()
        self.pantalla.subir()
        print("Cine apagado")
        

# ===== USO =====
if __name__ == "__main__":
    cine = CineEnCasa()
    cine.ver_pelicula()
    cine.terminar_pelicula()
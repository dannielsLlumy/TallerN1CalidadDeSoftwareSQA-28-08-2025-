from abc import ABC, abstractmethod

# ===== INTERFAZ =====
class Video(ABC):
    @abstractmethod
    def reproducir(self):
        pass
# ===== OBJETO REAL =====
class VideoReal(Video):
    def __init__(self, nombre):
        self.nombre = nombre
        self._cargar_desde_disco()

    def _cargar_desde_disco(self):
        print(f"Cargando el video '{self.nombre}' desde el disco...")

    def reproducir(self):
        print(f"Reproduciendo el video: {self.nombre}")
# ===== PROXY =====
class ProxyVideo(Video):
    def __init__(self, nombre):
        self.nombre = nombre
        self._video_real = None

    def reproducir(self):
        if self._video_real is None:
            self._video_real = VideoReal(self.nombre) 
        self._video_real.reproducir()
# ===== USO =====
if __name__ == "__main__":
    video1 = ProxyVideo("pelicula1.mp4")
    video2 = ProxyVideo("pelicula2.mp4")
    
    video1.reproducir()
    video1.reproducir()  
    video2.reproducir()

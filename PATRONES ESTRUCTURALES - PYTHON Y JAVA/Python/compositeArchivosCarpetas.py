from abc import ABC, abstractmethod

# ===== COMPONENTE ABSTRACTO =====
class FileComponent(ABC):
    @abstractmethod
    def show(self, level = 0):
        "Mostrar el componente con sangría según el nivel de profundidad"
        pass

# ===== ARCHIVO =====
class File(FileComponent):
    def __init__(self, name):
        self.name = name

    def show(self, level=0):
        print(" " * level + f" - {self.name}")

# ===== CARPETA =====
class Folder(FileComponent):
    def __init__(self, name):
        self.name = name
        self.components = []

    def add(self, component):
        self.components.append(component)

    def show(self, level=0):
        print(" " * level + f" - {self.name}")
        for component in self.components:
            component.show(level + 1)

# ===== USO =====
if __name__ == "__main__":
    file1 = File("document.txt")
    file2 = File("image.jpg")
    file3 = File("video.mp4")

    folder1 = Folder("My Documents")
    folder1.add(file1)
    folder1.add(file2)

    folder2 = Folder("My Videos")
    folder2.add(file3)

    root_folder = Folder("/")
    root_folder.add(folder1)
    root_folder.add(folder2)

    root_folder.show()
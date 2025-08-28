# ===== MEMENTO =====
class TextMemento:
    def __init__(self, text):
        self.text = text
# ===== ORIGINADOR =====
class TextEditor:
    def __init__(self):
        self.text = ""
    
    def write(self, text):
        self.text += text
    
    def save(self):
        return TextMemento(self.text)
    
    def restore(self, memento):
        self.text = memento.text

    def show(self):
        print("Texto actual:", self.text)
# ===== CARETAKER =====
class History:
    def __init__(self):
        self.mementos = []
    
    def add(self, memento):
        self.mementos.append(memento)
    
    def undo(self):
        if self.mementos:
            return self.mementos.pop()
        return None
# ===== USO =====
editor = TextEditor()
history = History()

editor.write("Hola, ")
editor.write("Mundo!")
history.add(editor.save())

editor.write(" ¿Cómo estás?")
editor.show()

editor.restore(history.undo())
editor.show()

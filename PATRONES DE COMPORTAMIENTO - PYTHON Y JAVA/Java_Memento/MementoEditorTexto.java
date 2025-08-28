package Java_Memento;
import java.util.*;
// ===== MEMENTO =====
class TextMemento {
    private String text;

    public TextMemento(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }
}
// ===== ORIGINADOR =====
class TextEditor {
    private String text = "";

    public void write(String text) {
        this.text += text;
    }

    public TextMemento save() {
        return new TextMemento(text);
    }

    public void restore(TextMemento memento) {
        text = memento.getText();
    }

    public void show() {
        System.out.println("Texto actual: " + text);
    }
}
// ===== CARETAKER =====
class History {
    private Stack<TextMemento> mementos = new Stack<>();

    public void add(TextMemento memento) {
        mementos.push(memento);
    }

    public TextMemento undo() {
        if (!mementos.isEmpty()) {
            return mementos.pop();
        }
        return null;
    }
}
// ===== USO =====
public class MementoEditorTexto {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        History history = new History();

        editor.write("Hola, ");
        editor.write("Mundo!");
        history.add(editor.save());

        editor.write(" ¿Cómo estás?");
        editor.show();

        editor.restore(history.undo());
        editor.show();
    }
}

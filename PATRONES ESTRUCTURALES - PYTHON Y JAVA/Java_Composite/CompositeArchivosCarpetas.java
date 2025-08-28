package Java_Composite;

import java.util.*;
// ===== COMPONENTE ABSTRACTO =====
abstract class FileComponent {
    protected String name;
    public FileComponent(String name) {
        this.name = name;
    }
    public abstract void show(int level);
}
// ===== Archivo =====
class File extends FileComponent {
    public File(String name) {
        super(name);
    }

    @Override
    public void show(int level) {
        System.out.println(" ".repeat(level) + " - " + name);
    }
}
// ===== CARPETA =====
class Folder extends FileComponent {
    private List<FileComponent> components = new ArrayList<>();

    public Folder(String name) {
        super(name);
    }

    public void add(FileComponent component) {
        components.add(component);
    }

    @Override
    public void show(int level) {
        System.out.println(" ".repeat(level) + " - " + name);
        for (FileComponent component : components) {
            component.show(level + 1);
        }
    }
}
// ===== USO ===== 
public class CompositeArchivosCarpetas {
    public static void main(String[] args) {
        File file1 = new File("document.txt");
        File file2 = new File("image.jpg");
        File file3 = new File("video.mp4");

        Folder folder1 = new Folder("My Documents");
        folder1.add(file1);
        folder1.add(file2);

        Folder folder2 = new Folder("My Videos");
        folder2.add(file3);

        Folder rootFolder = new Folder("/");
        rootFolder.add(folder1);
        rootFolder.add(folder2);

        rootFolder.show(0);
    }
}

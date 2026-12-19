# Composite Design Pattern - Beginner-Friendly Guide

## 1. What is the Composite Design Pattern?
The **Composite Design Pattern** is a structural design pattern that lets you compose objects into **tree-like structures** to represent part-whole hierarchies. 

It allows clients to treat individual objects (`leaf` nodes) and compositions of objects (`composite` / container nodes) **uniformly** (the exact same way).

### Key Concepts:
- **Part-Whole Hierarchy:** Small parts build up larger wholes, which can in turn be parts of even bigger wholes (like a file inside a folder, inside another folder).
- **Uniformity:** Both individual items and containers share a common interface [`FileSystemItem`](System-Design/composite-pattern-notes.md:5). Client code doesn't need to know whether it's dealing with a single file or a whole folder.

---

## 2. Real-World Analogy: File System
A file system is the classic example of the Composite pattern:
- **File (Leaf Node):** Contains data, has a name and size, but cannot contain other files or folders.
- **Folder (Composite Node):** Contains a collection of [`FileSystemItem`](System-Design/composite-pattern-notes.md:5) children (which can be files or other folders).
- **Root Folder:** The top-level container holding everything.

---

## 3. Why Do We Need It? (Without vs. With Composite Pattern)

### ❌ Without Composite Pattern:
- You have to maintain separate classes and separate collections (e.g., a list of `File` objects and a separate list of `Folder` objects).
- Calculating total size or listing contents requires messy **if-else type checks** (`instanceof Folder` vs `instanceof File`) and nested loops everywhere.
- Adding a new type (like a `Shortcut` or `Symlink`) forces you to update every single method with new lists and loops.

### ✔️ With Composite Pattern:
- Everything implements a common interface [`FileSystemItem`](System-Design/composite-pattern-notes.md:5).
- Operations like [`getSize()`](System-Design/composite-pattern-notes.md:7) or [`ls()`](System-Design/composite-pattern-notes.md:6) recurse naturally without any type checking.
- Adding new node types is effortless; they just implement the interface.

---

## 4. Java Implementation Code

Here is a clean implementation of a file system using the Composite pattern in Java:

```java
import java.util.ArrayList;
import java.util.List;

// 1. Base Component Interface
interface FileSystemItem {
    void ls(int indent);            
    void openAll(int indent);      
    int getSize();                  
    FileSystemItem cd(String name); 
    String getName();
    boolean isFolder();
}

// 2. Leaf: File
class File implements FileSystemItem {
    private final String name;
    private final int size;

    public File(String name, int size) {
        this.name = name;
        this.size = size;
    }

    @Override
    public void ls(int indent) {
        String indentSpaces = " ".repeat(indent);
        System.out.println(indentSpaces + name);
    }

    @Override
    public void openAll(int indent) {
        String indentSpaces = " ".repeat(indent);
        System.out.println(indentSpaces + name);
    }

    @Override
    public int getSize() {
        return size;
    }

    @Override
    public FileSystemItem cd(String name) {
        return null; // Files cannot have subdirectories
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public boolean isFolder() {
        return false;
    }
}

// 3. Composite: Folder
class Folder implements FileSystemItem {
    private final String name;
    private final List<FileSystemItem> children;

    public Folder(String name) {
        this.name = name;
        this.children = new ArrayList<>();
    }

    public void add(FileSystemItem item) {
        children.add(item);
    }

    @Override
    public void ls(int indent) {
        String indentSpaces = " ".repeat(indent);
        for (FileSystemItem child : children) {
            if (child.isFolder()) {
                System.out.println(indentSpaces + "+ " + child.getName());
            } else {
                System.out.println(indentSpaces + child.getName());
            }
        }
    }

    @Override
    public void openAll(int indent) {
        String indentSpaces = " ".repeat(indent);
        System.out.println(indentSpaces + "+ " + name);
        for (FileSystemItem child : children) {
            child.openAll(indent + 4);
        }
    }

    @Override
    public int getSize() {
        int total = 0;
        for (FileSystemItem child : children) {
            total += child.getSize();
        }
        return total;
    }

    @Override
    public FileSystemItem cd(String target) {
        for (FileSystemItem child : children) {
            if (child.isFolder() && child.getName().equals(target)) {
                return child;
            }
        }
        return null;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public boolean isFolder() {
        return true;
    }
}

// 4. Client Code
public class CompositePattern {
    public static void main(String[] args) {
        Folder root = new Folder("root");
        root.add(new File("file1.txt", 1));
        root.add(new File("file2.txt", 1));
Spelled	Standard English
gonna	going to
'cause	because
kinda	kind of
wanna	want to
codin'	coding

        Folder docs = new Folder("docs");
        docs.add(new File("resume.pdf", 1));
        docs.add(new File("notes.txt", 1));
        root.add(docs);

        Folder images = new Folder("images");
        images.add(new File("photo.jpg", 1));
        root.add(images);

        // Calculate total size recursively
        System.out.println("Total Size: " + root.getSize());
    }
}
```

---

## 5. Other Real-World Examples
1. **Graphical User Interfaces (UI):** A `Button` is a leaf; a `Panel` or `Window` is a composite that can hold buttons, text boxes, and other panels. Calling [`render()`](System-Design/composite-pattern-notes.md:1) on the top window draws everything recursively.
2. **Organization Charts:** An `Employee` with no reports is a leaf. A `Manager` is a composite with employees under them. Asking for the total salary of a department adds up the entire tree.
3. **Shopping Cart Product Bundles:** A single product has a price. A product bundle holds individual products and other bundles. Calling [`getPrice()`](System-Design/composite-pattern-notes.md:1) works on both.

---

## 6. Tradeoffs & Design Considerations
- **Transparency vs. Safety:** Putting management methods like [`add()`](System-Design/composite-pattern-notes.md:52) in the base interface (`FileSystemItem`) gives total transparency (every item looks the same), but compromises safety (calling [`add()`](System-Design/composite-pattern-notes.md:52) on a `File` does nothing or throws an error). Keeping management methods only in `Folder` is safer, but clients must know the concrete type or check it.
- **Null Returns vs. Optional:** Returning `null` on `cd()` for files can lead to `NullPointerException`s if not checked. Using `Optional<FileSystemItem>` is cleaner practice.

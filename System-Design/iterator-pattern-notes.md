# Iterator Design Pattern Notes

The **Iterator Pattern** is a behavioral design pattern that lets you traverse elements of a collection (like a linked list, binary tree, or playlist) sequentially without exposing its underlying internal representation.

---

## 1. The Core Problem & Solution
Different data structures (e.g., linked list, binary tree, playlist) require completely different traversal logic:
- A linked list uses a temp pointer (`current = current.next`).
- A binary tree uses traversal strategies like inorder (using a stack).
- A playlist uses an index counter (`index++`).

Putting storage and traversal into the same class breaks the **Single Responsibility Principle (SRP)**. The Iterator Pattern extracts the traversal logic into dedicated iterator classes, allowing clients to use a uniform loop (`hasNext()` and `next()`) across any data structure.

---

## 2. Core Components
- [`Iterator<T>`](System-Design/iterator-pattern-notes.md): Interface with [`hasNext()`](System-Design/iterator-pattern-notes.md:2) and [`next()`](System-Design/iterator-pattern-notes.md:3).
- [`Iterable<T>`](System-Design/iterator-pattern-notes.md): Interface with [`getIterator()`](System-Design/iterator-pattern-notes.md:9).
- **Concrete Iterators**: [`LinkedListIterator`](System-Design/iterator-pattern-notes.md), [`BinaryTreeInorderIterator`](System-Design/iterator-pattern-notes.md), [`PlaylistIterator`](System-Design/iterator-pattern-notes.md).
- **Concrete Collections**: [`LinkedList`](System-Design/iterator-pattern-notes.md), [`BinaryTree`](System-Design/iterator-pattern-notes.md), [`Playlist`](System-Design/iterator-pattern-notes.md).

---

## 3. Java Code Implementation

```java
import java.util.*;

interface Iterator<T> {
    boolean hasNext();
    T next();
}

interface Iterable<T> {
    Iterator<T> getIterator();
}

// Linked List
class LinkedList implements Iterable<Integer> {
    public int data;
    public LinkedList next;

    public LinkedList(int value) {
        data = value;
        next = null;
    }

    public Iterator<Integer> getIterator() {
        return new LinkedListIterator(this);
    }
}

// Binary Tree
class BinaryTree implements Iterable<Integer> {
    public int data;
    public BinaryTree left;
    public BinaryTree right;

    public BinaryTree(int value) {
        data = value;
        left = null;
        right = null;
    }

    public Iterator<Integer> getIterator() {
        return new BinaryTreeInorderIterator(this);
    }
}

// Song and Playlist
class Song {
    public String title;
    public String artist;

    public Song(String t, String a) {
        title = t;
        artist = a;
    }
}

class Playlist implements Iterable<Song> {
    public List<Song> songs = new ArrayList<>();

    public void addSong(Song s) {
        songs.add(s);
    }

    public Iterator<Song> getIterator() {
        return new PlaylistIterator(songs);
    }
}

// Concrete Iterators

class LinkedListIterator implements Iterator<Integer> {
    private LinkedList current;

    public LinkedListIterator(LinkedList head) {
        current = head;
    }

    public boolean hasNext() {
        return current != null;
    }

    public Integer next() {
        int val = current.data;
        current = current.next;
        return val;
    }
}

class BinaryTreeInorderIterator implements Iterator<Integer> {
    private Deque<BinaryTree> stk = new ArrayDeque<>();

    private void pushLefts(BinaryTree node) {
        while (node != null) {
            stk.push(node);
            node = node.left;
        }
    }

    public BinaryTreeInorderIterator(BinaryTree root) {
        pushLefts(root);
    }

    public boolean hasNext() {
        return !stk.isEmpty();
    }

    public Integer next() {
        BinaryTree node = stk.pop();
        int val = node.data;
        if (node.right != null) {
            pushLefts(node.right);
        }
        return val;
    }
}

class PlaylistIterator implements Iterator<Song> {
    private List<Song> vec;
    private int index = 0;

    public PlaylistIterator(List<Song> v) {
        vec = v;
    }

    public boolean hasNext() {
        return index < vec.size();
    }

    public Song next() {
        return vec.get(index++);
    }
}

// Main
public class IteratorPattern {
    public static void main(String[] args) {
        // LinkedList: 1 → 2 → 3
        LinkedList list = new LinkedList(1);
        list.next = new LinkedList(2);
        list.next.next = new LinkedList(3);

        Iterator<Integer> iterator1 = list.getIterator();

        System.out.print("LinkedList contents: ");
        while (iterator1.hasNext()) {
            System.out.print(iterator1.next() + " ");
        }
        System.out.println();

        // BinaryTree:
        //    2
        //   / \
        //  1   3
        BinaryTree root = new BinaryTree(2);
        root.left  = new BinaryTree(1);
        root.right = new BinaryTree(3);

        Iterator<Integer> iterator2 = root.getIterator();

        System.out.print("BinaryTree inorder: ");
        while (iterator2.hasNext()) {
            System.out.print(iterator2.next() + " ");
        }
        System.out.println();

        // Playlist
        Playlist playlist = new Playlist();
        playlist.addSong(new Song("Admirin You", "Karan Aujla"));
        playlist.addSong(new Song("Husn", "Anuv Jain"));

        Iterator<Song> iterator3 = playlist.getIterator();

        System.out.println("Playlist songs:");
        while (iterator3.hasNext()) {
            Song s = iterator3.next();
            System.out.println("  " + s.title + " by " + s.artist);
        }
    }
}
```

---

## 4. Key Takeaways
- **Encapsulation**: Internal structure (whether node pointers, stacks, or lists) is hidden.
- **Uniform Loop**: Client code uses the same `hasNext()` and `next()` iteration logic regardless of data structure.
- **SRP Compliance**: Separates data storage from traversal logic.

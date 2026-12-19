# Low Level Design (LLD): Proxy Pattern

## Table of Contents
- [1. Intent & Overview](#1-intent--overview)
- [2. Core Concept & The Bouncer Analogy](#2-core-concept--the-bouncer-analogy)
- [3. The Three Main Types of Proxy](#3-the-three-main-types-of-proxy)
- [4. Virtual Proxy (Lazy Loading)](#4-virtual-proxy-lazy-loading)
- [5. Protection Proxy (Access Control)](#5-protection-proxy-access-control)
- [6. Remote Proxy (Network Handling)](#6-remote-proxy-network-handling)

---

## 1. Intent & Overview
- **Proxy Pattern** is a structural design pattern that provides a surrogate or placeholder object [`class ImageProxy`] to control access to the real object [`class RealImage`].
- **Core Principle**: The proxy implements the same interface [`interface IImage`] as the real resource, ensuring the client [`class VirtualProxy`] remains completely unaware whether it is interacting with the proxy or the actual underlying object.

---

## 2. Core Concept & The Bouncer Analogy
- **The Bouncer**: In real life, a bouncer checks your identity and permissions before letting you into a club. Similarly, a proxy intercepts client calls, performs validation, logging, or caching, and only forwards valid requests to the real resource.
- **Security Benefit**: If a request fails validation (e.g., unauthorized access), the real resource [`class RealDocumentReader`] never even knows the request occurred, keeping sensitive systems safe.

---

## 3. The Three Main Types of Proxy
1. **Virtual Proxy**: Delays the creation of heavy, resource-intensive objects [`class RealImage`] until they are actually needed (lazy loading).
2. **Protection Proxy**: Acts as a security bouncer [`class DocumentProxy`] that verifies user permissions [`boolean premiumMembership`]before granting access.
3. **Remote Proxy**: Local representative for an object living in a different address space or network [`class DataServiceProxy`], hiding network complexity, timeouts, and retries.

---

## 4. Virtual Proxy (Lazy Loading)
- **Problem**: Constructing heavy objects (like loading a large image from disk with decompression and filters) up front wastes CPU and memory when the user may never display them.
- **Solution**: The proxy [`class ImageProxy`] stores only lightweight metadata (like the file path) and instantiates the real object [`class RealImage`] only upon the first [`public void display()`]call.

```java
interface IImage {
    void display();
}

class RealImage implements IImage {
    private final String filename;

    public RealImage(String file) {
        this.filename = file;
        System.out.println("[RealImage] Loading image from disk: " + filename);
    }

    @Override
    public void display() {
        System.out.println("[RealImage] Displaying " + filename);
    }
}

class ImageProxy implements IImage {
    private RealImage realImage;
    private final String filename;

    public ImageProxy(String file) {
        this.filename = file;
        this.realImage = null; // null at start (lazy)
    }

    @Override
    public void display() {
        if (realImage == null) {
            realImage = new RealImage(filename); // loaded only when needed
        }
        realImage.display();
    }
}

public class VirtualProxy {
    public static void main(String[] args) {
        IImage image1 = new ImageProxy("sample.jpg");
        System.out.println("Proxy created, nothing loaded yet");
        image1.display(); // triggers disk load
        image1.display(); // reuses existing loaded image
    }
}
```

---

## 5. Protection Proxy (Access Control)
- **Problem**: Restricting unauthorized users from executing sensitive operations [`public void unlockPDF(...)`] on core business resources.
- **Solution**: The protection proxy [`class DocumentProxy`]inspects user credentials [`boolean premiumMembership`]before delegating the call to [`class RealDocumentReader`].

```java
interface IDocumentReader {
    void unlockPDF(String filePath, String password);
}

class RealDocumentReader implements IDocumentReader {
    @Override
    public void unlockPDF(String filePath, String password) {
        System.out.println("[RealDocumentReader] Unlocking PDF at: " + filePath);
    }
}

class User {
    private final String name;
    private final boolean premiumMembership;

    public User(String name, boolean isPremium) {
        this.name = name;
        this.premiumMembership = isPremium;
    }

    public boolean isPremium() {
        return premiumMembership;
    }
}

class DocumentProxy implements IDocumentReader {
    private RealDocumentReader realReader;
    private final User user;

    public DocumentProxy(User user) {
        this.user = user;
    }

    @Override
    public void unlockPDF(String filePath, String password) {
        if (!user.isPremium()) {
            System.out.println("[DocumentProxy] Access denied. Premium only.");
            return;
        }
        if (realReader == null) {
            realReader = new RealDocumentReader(); // lazy creation after check passes
        }
        realReader.unlockPDF(filePath, password);
    }
}

public class ProtectionProxy {
    public static void main(String[] args) {
        User freeUser = new User("Rohan", false);
        User premiumUser = new User("Rashmi", true);

        IDocumentReader reader1 = new DocumentProxy(freeUser);
        reader1.unlockPDF("doc.pdf", "pwd"); // Denied, real reader never invoked

        IDocumentReader reader2 = new DocumentProxy(premiumUser);
        reader2.unlockPDF("doc.pdf", "pwd"); // Allowed
    }
}
```

---

## 6. Remote Proxy (Network Handling)
- **Problem**: Interacting with remote services involves network latency, connection failures, timeouts, and retries, cluttering client code.
- **Solution**: The remote proxy [`class DataServiceProxy`] encapsulates network communication, retry logic, and fallback responses behind a standard interface [`interface IDataService`].

```java
interface IDataService {
    String fetchData();
}

class RealDataService implements IDataService {
    public RealDataService() {
        System.out.println("[RealDataService] Connected to remote server");
    }

    @Override
    public String fetchData() {
        return "[RealDataService] Data from server";
    }
}

class DataServiceProxy implements IDataService {
    private RealDataService realService;

    @Override
    public String fetchData() {
        if (realService == null) {
            realService = new RealDataService();
        }
        for (int attempt = 1; attempt <= 3; attempt++) {
            try {
                System.out.println("[DataServiceProxy] Connecting, attempt " + attempt);
                return realService.fetchData();
            } catch (Exception e) {
                System.out.println("[DataServiceProxy] Failed, retrying...");
            }
        }
        return "Service unavailable";
    }
}

public class RemoteProxy {
    public static void main(String[] args) {
        IDataService service = new DataServiceProxy();
        System.out.println(service.fetchData());
    }
}
```

# Low Level Design (LLD): Observer Design Pattern Notes

## Table of Contents
- [1. What is the Observer Pattern?](#1-what-is-the-observer-pattern)
- [2. Why Use Observer Instead of Polling?](#2-why-use-observer-instead-of-polling)
- [3. Core Components & Responsibilities](#3-core-components--responsibilities)
- [4. UML Diagram](#4-uml-diagram)
- [5. Complete Java Code Example](#5-complete-java-code-example)
- [6. Real-World Applications & Framework Context](#6-real-world-applications--framework-context)
- [7. Interview Tips & Key Takeaways](#7-interview-tips--key-takeaways)

---

## 1. What is the Observer Pattern?
- The **Observer Design Pattern** defines a one-to-many dependency between objects so that when one object (the **Subject** or **Observable**) changes its state, all its dependents (**Observers**) are notified and updated automatically.
- **Gang of Four (GoF) Definition**: "Defines a one-to-many relationship between objects, so that when one object changes a state, all of its dependents are notified and updated automatically."
- **Analogy**: Think of a YouTube channel as the subject and its subscribers as the observers. When a new video is uploaded, the channel automatically pings every subscriber without requiring them to check manually.

---

## 2. Why Use Observer Instead of Polling?
- **The Polling Problem**: Without the observer pattern, every subscriber would have to constantly ask [`Channel.uploadVideo()`]or query [`Channel`] with "Did you post anything yet?". Most of the time the answer is no, leading to wasted CPU cycles and network bandwidth.
- **The Push Model Win**: With the observer pattern, the observable pushes updates out when something actually happens. Observers can simply chill until notified, eliminating wasted polling.
- **Loose Coupling**: The channel maintains a list of [`Subscriber`] interfaces rather than concrete [`User`] classes. The channel does not need to know what subscribers do with the news.

---

## 3. Core Components & Responsibilities
1. **Observable / Subject**:
   - Maintains a collection/list of observers typically using [`List`] such as [`ArrayList`] or [`Vector`].
   - Provides methods to [`Channel.subscribe()`], [`Channel.unsubscribe()`], and [`Channel.notify()`].
   - Responsible for notifying all registered observers when state changes.
2. **Observer / Subscriber**:
   - Defines an update interface [`Subscriber.update()`] with functional methods for receiving notifications.
   - Implemented by concrete classes e.g., [`User`] that react to changes in their own way.

---

## 4. UML Diagram
```text
+-------------------------+             +-------------------------+
|      <<interface>>      |             |      <<interface>>      |
|       Subscriber        |             |         Channel         |
+-------------------------+             +-------------------------+
| + update(videoTitle)    |             | + subscribe(s)          |
+-------------------------+             | + unsubscribe(s)        |
             ^                          | + notifySubscribers()   |
             | implements               +-------------------------+
+-------------------------+                          ^
|          User           |                          | implements
+-------------------------+             +-------------------------+
| - userName              |             |    ConcreteChannel      |
| + update(videoTitle)    |             +-------------------------+
+-------------------------+             | - name                  |
                                        | - subscribers: List     |
                                        | + uploadVideo(title)    |
                                        +-------------------------+
```

---

## 5. Complete Java Code Example
```java
import java.util.ArrayList;
import java.util.List;

interface Subscriber {
    void update(String videoTitle);
}

class Channel {
    private final String name;
    private final List<Subscriber> subscribers = new ArrayList<>();

    Channel(String name) { 
        this.name = name; 
    }

    void subscribe(Subscriber s) { 
        subscribers.add(s); 
    }
    
    void unsubscribe(Subscriber s) { 
        subscribers.remove(s); 
    }

    void uploadVideo(String title) {
        System.out.println(name + " uploaded: " + title);
        for (Subscriber s : subscribers) {
            s.update(title);
        }
    }
}

class User implements Subscriber {
    private final String userName;

    User(String userName) { 
        this.userName = userName; 
    }

    @Override
    public void update(String videoTitle) {
        System.out.println(userName + " got notified: " + videoTitle);
    }
}

public class Main {
    public static void main(String[] args) {
        Channel channel = new Channel("Object One");
        User a = new User("Gulshan");
        User b = new User("Ronnie");

        channel.subscribe(a);
        channel.subscribe(b);
        channel.uploadVideo("Observer Pattern Explained");

        channel.unsubscribe(b);
        channel.uploadVideo("Strategy Pattern Explained");
    }
}
```
- **Execution Flow**:
  - [`Channel.subscribe()`] adds users [`a`] and [`b`]to the [`subscribers`]list.
  - [`Channel.uploadVideo()`] prints the upload and loops through the list calling [`Subscriber.update()`] on each subscriber.
  - After [`Channel.unsubscribe()`] removes [`b`], only [`a`] receives notifications for subsequent uploads.

---

## 6. Real-World Applications & Framework Context
- **Notification Services**: E.g., when an order is placed, email service, SMS service, and push notification service are all notified simultaneously without the order placement module knowing about them.
- **Event Handling & UI**: Button clicks, component state changes, and event listeners in graphical user interfaces.
- **Frameworks & Enterprise Architecture**:
  - **Spring Application Events**: [`ApplicationEventPublisher`] and [`@EventListener`] implement the observer pattern at the framework level.
  - **Message Queues / Pub-Sub**: Systems like **Kafka** or **RabbitMQ** scale the observer pattern across distributed microservices.

---

## 7. Interview Tips & Key Takeaways
1. **Loose Coupling**: Emphasize that the Subject only interacts with the [`Subscriber`]interface, never concrete classes like [`User`].
2. **Push vs. Pull**: Highlight that push model (subject pushes data) avoids wasteful polling by observers.
3. **Core Methods**: Remember [`Channel.subscribe()`], [`Channel.unsubscribe()`], and [`Channel.notify()`].
4. **Data Structures**: [`ArrayList`] is standard for single-threaded or normal concurrency lists, while [`Vector`] provides thread-safe synchronization if needed.

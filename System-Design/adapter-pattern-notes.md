# Adapter Design Pattern Notes

## 1. Overview & Definition
The **Adapter Pattern** is a structural design pattern that allows objects with incompatible interfaces to collaborate. It acts as a bridge between two incompatible interfaces, wrapping an existing class (`Adaptee`) so that it can be used by a client expecting a specific interface (`Target`).

---

## 2. Problem & Solution
- **Problem**: You have existing classes or third-party libraries (`XmlDataProvider`) that provide data in a specific format (e.g., XML), but your client application (`Client`) expects a different interface or format (e.g., JSON via [`IReports`](System-Design/adapter-pattern-notes.md)). You cannot or should not modify the existing source code due to lack of ownership or breaking change risks.
- **Solution**: Create an adapter class ([`XmlDataProviderAdapter`](System-Design/adapter-pattern-notes.md)) that implements the target interface ([`IReports`](System-Design/adapter-pattern-notes.md)) and holds a reference to the adaptee ([`XmlDataProvider`](System-Design/adapter-pattern-notes.md)). The adapter translates client calls into calls understood by the adaptee and converts the response back into the format expected by the client.

---

## 3. Real-World Analogy
Think of a **travel power adapter**. Your laptop charger has a plug that doesn't fit foreign wall sockets. The wall socket cannot be changed, and your laptop charger cannot be changed. The travel adapter sits between them, accepting the foreign socket shape on one side and providing the compatible socket shape on the other.

---

## 4. Complete Code Implementation

```java
// 1. Target interface expected by the client
interface IReports {
    String getJsonData(String data);
}

// 2. Adaptee: provides XML data from a raw input
class XmlDataProvider {
    String getXmlData(String data) {
        int sep = data.indexOf(':');
        String name = data.substring(0, sep);
        String id   = data.substring(sep + 1);
        return "<user>"
                + "<name>" + name + "</name>"
                + "<id>"   + id   + "</id>"
                + "</user>";
    }
}

// 3. Adapter: implements IReports by converting XML -> JSON
class XmlDataProviderAdapter implements IReports {
    private final XmlDataProvider xmlProvider;

    public XmlDataProviderAdapter(XmlDataProvider provider) {
        this.xmlProvider = provider;
    }

    public String getJsonData(String data) {
        // 1. Get XML from the adaptee
        String xml = xmlProvider.getXmlData(data);

        // 2. Naïvely parse out <name> and <id> values
        int startName = xml.indexOf("<name>") + 6;
        int endName   = xml.indexOf("</name>");
        String name   = xml.substring(startName, endName);

        int startId = xml.indexOf("<id>") + 4;
        int endId   = xml.indexOf("</id>");
        String id    = xml.substring(startId, endId);

        // 3. Build and return JSON
        return "{\"name\":\"" + name + "\", \"id\":" + id + "}";
    }
}

// 4. Client code works only with IReports
class Client {
    public void getReport(IReports report, String rawData) {
        System.out.println("Processed JSON: " + report.getJsonData(rawData));
    }
}

public class AdapterPattern {
    public static void main(String[] args) {
        XmlDataProvider xmlProv = new XmlDataProvider();
        IReports adapter = new XmlDataProviderAdapter(xmlProv);
        String rawData = "Alice:42";
        Client client = new Client();
        client.getReport(adapter, rawData);
        // Output: Processed JSON: {"name":"Alice", "id":42}
    }
}
```

---

## 5. Line-by-Line Code Explanation

### Block 1: Target Interface ([`IReports`](System-Design/adapter-pattern-notes.md:3))
- [`interface IReports`](System-Design/adapter-pattern-notes.md:3): Declares the contract expected by the client.
- [`String getJsonData(String data);`](System-Design/adapter-pattern-notes.md:5): The core method that takes raw data and returns JSON string.

### Block 2: Adaptee ([`XmlDataProvider`](System-Design/adapter-pattern-notes.md:9))
- [`class XmlDataProvider`](System-Design/adapter-pattern-notes.md:9): The legacy or third-party service that outputs XML data.
- [`String getXmlData(String data)`](System-Design/adapter-pattern-notes.md:11): Parses raw input (e.g., `"Alice:42"`) using [`indexOf(':')`](System-Design/adapter-pattern-notes.md:12) and [`substring()`](System-Design/adapter-pattern-notes.md:13) to wrap values into XML tags.

### Block 3: Adapter ([`XmlDataProviderAdapter`](System-Design/adapter-pattern-notes.md:25))
- [`class XmlDataProviderAdapter implements IReports`](System-Design/adapter-pattern-notes.md:25): Implements the target interface so the client can interact with it seamlessly.
- [`private final XmlDataProvider xmlProvider;`](System-Design/adapter-pattern-notes.md:26): Holds composition reference to the adaptee.
- [`getJsonData(String data)`](System-Design/adapter-pattern-notes.md:33): Calls [`xmlProvider.getXmlData(data)`](System-Design/adapter-pattern-notes.md:35), parses XML using string methods, and formats the output into JSON.

### Block 4: Client ([`Client`](System-Design/adapter-pattern-notes.md:55))
- [`class Client`](System-Design/adapter-pattern-notes.md:55): Operates strictly against [`IReports`](System-Design/adapter-pattern-notes.md:3), remaining completely decoupled from XML or [`XmlDataProvider`](System-Design/adapter-pattern-notes.md:9).

---

## 6. UML Diagram

```mermaid
classDiagram
    class Client {
        +getReport(IReports report, String rawData)
    }
    
    class IReports {
        <<interface>>
        +getJsonData(String data) String
    }
    
    class XmlDataProviderAdapter {
        -XmlDataProvider xmlProvider
        +XmlDataProviderAdapter(XmlDataProvider provider)
        +getJsonData(String data) String
    }
    
    class XmlDataProvider {
        +getXmlData(String data) String
    }

    Client --> IReports : uses
    IReports <|.. XmlDataProviderAdapter : implements
    XmlDataProviderAdapter --> XmlDataProvider : wraps / delegates
```

---

## 7. Production Improvements & Best Practices
1. **Robust Parsing**: Avoid parsing XML/JSON with raw [`indexOf()`](System-Design/adapter-pattern-notes.md:37). Use robust parsers like DOM/SAX/JAXB for XML and Jackson/Gson for JSON.
2. **Error Handling**: Validate input (e.g., check for missing colons `:` or invalid integer formats).
3. **Immutability & Dependency Injection**: Make adapter fields `final` and inject dependencies properly.

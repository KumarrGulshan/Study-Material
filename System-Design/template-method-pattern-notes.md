# Low Level Design (LLD): Template Method Pattern

## Table of Contents
- [1. Intent & Overview](#1-intent--overview)
- [2. Problem & Solution](#2-problem--solution)
- [3. Structure & Key Components](#3-structure--key-components)
- [4. UML Class Diagram](#4-uml-class-diagram)
- [5. Code Implementation (AI Model Training Pipeline)](#5-code-implementation-ai-model-training-pipeline)
- [6. Extending Behavior via Hooks (OCP)](#6-extending-behavior-via-hooks-ocp)
- [7. Client Usage & Polymorphism](#7-client-usage--polymorphism)

---

## 1. Intent & Overview
- **Template Method Pattern** is a behavioral design pattern that defines the skeleton of an algorithm in a base class [`abstract class ModelTrainer`](System-Design/template-method-pattern-notes.md:38) while allowing subclasses to override specific steps [`protected void trainModel()`](System-Design/template-method-pattern-notes.md:51) without modifying the algorithm's structure.
- **Core Principle**: Inversion of control where the parent class manages algorithm sequencing and invariant logic, while subclasses implement variant behavior.

---

## 2. Problem & Solution
- **Problem**: When multiple classes implement similar algorithms with minor variations in specific steps, code duplication occurs if each class implements the entire algorithm independently. Conversely, exposing the entire execution sequence risks subclasses altering critical step ordering.
- **Solution**: Encapsulate the fixed sequence of execution inside a final method [`public final void trainPipeline()`](System-Design/template-method-pattern-notes.md:40) in the superclass, leaving individual steps as abstract methods or overridable hooks.

---

## 3. Structure & Key Components
- [`abstract class ModelTrainer`](System-Design/template-method-pattern-notes.md:38): Defines the template method and common utility methods.
- **Template Method**: A [`final`](System-Design/template-method-pattern-notes.md:40) method that dictates the invariable execution order.
- **Abstract Methods**: Mandatory steps [`protected abstract void trainModel()`](System-Design/template-method-pattern-notes.md:51) that concrete subclasses must implement.
- **Hooks**: Optional steps with default implementations [`protected void saveModel()`](System-Design/template-method-pattern-notes.md:54) that subclasses may inherit or override.

---

## 4. UML Class Diagram
```mermaid
classDiagram
    class ModelTrainer {
        <<abstract>>
        +final void trainPipeline(String dataPath)
        #void loadData(String path)
        #void preprocessData()
        #abstract void trainModel()
        #abstract void evaluateModel()
        #void saveModel()
    }
    class NeuralNetworkTrainer {
        #void trainModel()
        #void evaluateModel()
        #void saveModel()
    }
    class DecisionTreeTrainer {
        #void trainModel()
        #void evaluateModel()
    }
    ModelTrainer <|-- NeuralNetworkTrainer
    ModelTrainer <|-- DecisionTreeTrainer
```

---

## 5. Code Implementation (AI Model Training Pipeline)
```java
// Base class defining the template method
abstract class ModelTrainer {
    // Template method defining the invariant algorithm skeleton
    public final void trainPipeline(String dataPath) {
        loadData(dataPath);
        preprocessData();
        trainModel();
        evaluateModel();
        saveModel();
    }

    protected void loadData(String path) {
        System.out.println("[Common] Loading dataset from " + path);
    }

    protected void preprocessData() {
        System.out.println("[Common] Splitting into train/test and normalizing");
    }

    // Abstract methods enforced on subclasses
    protected abstract void trainModel();
    protected abstract void evaluateModel();

    // Hook method with default implementation
    protected void saveModel() {
        System.out.println("[Common] Saving model to disk as default format");
    }
}

// Concrete Subclass 1: Neural Network Trainer
class NeuralNetworkTrainer extends ModelTrainer {
    @Override
    protected void trainModel() {
        System.out.println("[NeuralNet] Training Neural Network for 100 epochs");
    }

    @Override
    protected void evaluateModel() {
        System.out.println("[NeuralNet] Evaluating accuracy and loss on validation set");
    }

    @Override
    protected void saveModel() {
        System.out.println("[NeuralNet] Serializing network weights to .h5 file");
    }
}

// Concrete Subclass 2: Decision Tree Trainer
class DecisionTreeTrainer extends ModelTrainer {
    @Override
    protected void trainModel() {
        System.out.println("[DecisionTree] Building decision tree with max_depth=5");
    }

    @Override
    protected void evaluateModel() {
        System.out.println("[DecisionTree] Computing classification report (precision/recall)");
    }
    // Inherits default saveModel() hook
}
```

---

## 6. Extending Behavior via Hooks (OCP)
- Introducing extension points via hooks [`protected void logStep(String message)`](System-Design/template-method-pattern-notes.md:112) enables modifying pipeline behavior across all subclasses from a single location in [`abstract class ModelTrainer`](System-Design/template-method-pattern-notes.md:98), satisfying the **Open-Closed Principle (OCP)**.
```java
abstract class ModelTrainer {
    public final void trainPipeline(String dataPath) {
        logStep("Starting pipeline");
        loadData(dataPath);
        preprocessData();
        trainModel();
        evaluateModel();
        saveModel();
        logStep("Pipeline finished");
    }

    protected void logStep(String message) {
        System.out.println("[LOG] " + message);
    }
    // ... other steps ...
}
```

---

## 7. Client Usage & Polymorphism
- Clients interact with concrete implementations through the parent reference type [`ModelTrainer`](System-Design/template-method-pattern-notes.md:125), supporting polymorphic execution and seamless extensibility.
```java
import java.util.List;

public class TemplateMethodPattern {
    public static void main(String[] args) {
        List<ModelTrainer> trainers = List.of(
            new NeuralNetworkTrainer(),
            new DecisionTreeTrainer()
        );

        for (ModelTrainer trainer : trainers) {
            trainer.trainPipeline("data/dataset/");
        }
    }
}
```

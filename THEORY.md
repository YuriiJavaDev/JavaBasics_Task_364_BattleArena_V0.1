## Interfaces in Java architecture, design patterns.

### 1. Interfaces as a Contract: The Foundation of Architecture

In Java (and elsewhere), an interface is more than just a set of methods. It's a **contract**: a promise that any class that implements the interface supports a certain behavior. An interface defines *what* should be implemented, not *how*.

#### Why is this important?

- **Separation of code into layers.** Interfaces allow us to separate "what it does" from "how it does it." For example, if you have a **PaymentService** interface, different implementations can handle payments by credit card, PayPal, or cryptocurrency, but the code that calls **pay()** doesn't care about the details.
- **Flexibility and extensibility.** You can add a new implementation of an interface without changing the rest of the code. This is especially important in large teams and long-running projects.
- **Testability.** Interfaces make it easy to replace implementations with test ones (mocks) without touching the main code.

#### Example: Service Layer and DAO

Let's look at a classic example from business applications. Let's say we have an interface for working with users:

```java
public interface UserRepository {
    User findById (int id);
    void save (User user);
}
```

In different situations, we can implement this interface differently:

- **DatabaseUserRepository** — stores users in the database.
- **InMemoryUserRepository** — stores users in memory (convenient for testing).
- **FileUserRepository** — stores users in a file.

The code that works with users depends only on the interface:

```java
public class UserService {
    private final UserRepository userRepository;
    
    // Dependency injection via constructor
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    
    public void registerUser(User user) {
        userRepository.save(user);
    }
}
```

Now we can easily replace the **UserRepository** implementation without changing the service code.

### 2. Dependency Injection and the Role of Interfaces

**Dependency Injection** (DI) is an architectural technique in which dependencies (such as interface implementations) are passed to an object from outside the service, typically through a constructor or setter. This allows you to build flexible, easily testable, and extensible applications.

#### Why are interfaces important for DI?

If we hardcoded the implementation into the code, it would be difficult to replace. With interfaces, we can substitute any implementation without changing the core code.

**Dependency Injection Example**

```java
public interface NotificationSender {
    void send(String message);
}

public class EmailNotificationSender implements NotificationSender {
    @Override
    public void send(String message) {
        System.out.println("Sending Email: " + message);
    }
}

public class SmsNotificationSender implements NotificationSender {
    @Override
    public void send(String message) {
        System.out.println("Sending SMS: " + message);
    }
}

// Class that uses NotificationSender
public class NotificationService {
    private final NotificationSender sender;
    
    public NotificationService(NotificationSender sender) {
        this.sender = sender;
    }
    
    public void notifyUser(String message) {
        senderer.send(message);
    }
}
```

Now you can easily test **NotificationService** by passing it, for example, a stub instead of a real message sender.

### 3. Design Patterns and Interfaces

Interfaces are not only about architecture, but also about design patterns. Many patterns cannot be implemented without interfaces. Let's look at the most popular ones.

#### --- Observer ---

**Observer** is a pattern that allows an object (observable) to notify other objects (observers) about changes in its state.

**UML diagram (simplified):**

```
+--------------------+         +------------------------+
|      Subject       |<------->|        Observer        |
+--------------------+         +------------------------+
| +addObserver()     |         | +update()              |
| +removeObserver()  |         +------------------------+
| +notifyObservers() |
+--------------------+
```

**Code example:**

```java
import java.util.ArrayList;
import java.util.List;

// Observer Interface
public interface Observer { 
    void update(String event);
}

// Subject interface
public interface Subject { 
    void addObserver(Observer observer); 
    void removeObserver(Observer observer); 
    void notifyObservers(String event);
}

// Subject implementation
public class NewsAgency implements Subject { 
    private List<Observer> observers = new ArrayList<>(); 
    
    @Override 
    public void addObserver(Observer observer) { 
        observers.add(observer); 
    } 
    
    @Override 
    public void removeObserver(Observer observer) { 
        observers.remove(observer); 
    }
    
    @Override
    public void notifyObservers(String event) {
        for (Observer observer : observers) {
            observer.update(event);
        }
    }
}

// Observer implementation
public class NewsReader implements Observer {
    private String name;
    
    public NewsReader(String name) {
        this.name = name;
    }
    
    @Override
    public void update(String event) {
        System.out.println(name + " received news: " + event);
    }
}

// Main class for running the example
public class ObserverExample {
    public static void main(String[] args) {
        // Create a "news agency" (subject)
        NewsAgency agency = new NewsAgency();
        
        // Create observers
        Observer alice = new NewsReader("Alice");
        Observer bob = new NewsReader("Bob");
        
        // Subscribe observers to news
        agency.addObserver(alice);
        agency.addObserver(bob);
        
        // Send news
        agency.notifyObservers("A new version of Java has been released!");
        
        // Remove one observer and send another news item
        agency.removeObserver(bob);
        agency.notifyObservers("Next news for subscribers");
    }
}
```

**Result:**

```
Alice received the news: A new version of Java has been released!
Bob received the news: A new version of Java has been released!
```

#### --- Strategy ---

**Strategy** is a pattern that allows you to choose a runtime behavior algorithm without changing the client code.

**UML diagram (simplified):**
```
+------------------+
|     Context      |
+------------------+
| -strategy: Strat.|
| +setStrategy()   |
| +execute()       |
+------------------+
         |
         v
+------------------+
|     Strategy     |<---------+
+------------------+          |
| +execute()       |          |
+------------------+          |
         ^                    |
         |                    |
+------------------+ +------------------+
|   ConcreteA      | | ConcreteB        |
+------------------+ +------------------+
| +execute()       | | +execute()       |
+------------------+ +------------------+
```

**Code example:**

```java
public interface PaymentStrategy {
    void pay(int amount);
}

public class CreditCardPayment implements PaymentStrategy { 
    @Override 
    public void pay(int amount) { 
        System.out.println("Payment " + amount + " rub. by bank card"); 
    }
}

public class PaypalPayment implements PaymentStrategy { 
    @Override 
    public void pay(int amount) { 
        System.out.println("Payment " + amount + " rub. via PayPal"); 
    }
}

public class OnlineStore { 
    private PaymentStrategy paymentStrategy; 
    
    public void setPaymentStrategy(PaymentStrategy strategy) { 
        this.paymentStrategy = strategy; 
    } 
    
    public void checkout(int amount) { 
        paymentStrategy.pay(amount); 
    }
}

    // Usage:
    OnlineStore store = new OnlineStore();
    store.setPaymentStrategy(new CreditCardPayment());
    store.checkout(1000);
    
    store.setPaymentStrategy(new PayPalPayment());
    store.checkout(500);
```

**Result:**

```
Payment of 1,000 rubles by credit card
Payment of 500 rubles via PayPal
```

#### Command

**Command** is a pattern that encapsulates a request as an object, allowing actions to be passed as parameters.

**Code example:**

```java
public interface Command {
    void execute();
}

public class LightOnCommand implements Command {
    @Override
    public void execute() {
        System.out.println("Light on!");
    }
}

public class LightOffCommand implements Command {
    @Override
    public void execute() {
        System.out.println("Light off!");
    }
}

public class RemoteControl {
    private Command command;
    
    public void setCommand(Command command) {
        this.command = command;
    }
    
    public void pressButton() {
        command.execute();
    }
}

    // Usage:
    RemoteControl remote = new RemoteControl();
    remote.setCommand(new LightOnCommand());
    remote.pressButton(); // Light on!
    
    remote.setCommand(new LightOffCommand());
    remote.pressButton(); // Light off!
```

### 4. Advantages of Using Interfaces in Architecture

- **Low Coupling.** Code depends only on the interface, not on a specific implementation. This makes it easier to replace, test, and extend.
- **Testability.** Easily replace the real implementation with a test one (mock/stub) when writing unit tests.
- **Extensibility.** New interface implementations can be added without changing existing code – the open/closed principle (OCP).
- **Parallel development.** Multiple teams can independently implement different parts of the system if they share a common interface.
- **Architectural flexibility.** Easily introduce new patterns and approaches.

### 5. Common Mistakes in Using Interfaces in Architecture

**Mistake №1: Tightly Coupling to the Implementation.**

If you use concrete classes everywhere instead of interfaces, any change to the implementation will require rewriting the code in many places. Always try to program "at the interface level."

**Mistake №2: Overly Large Interfaces (God Interface).**

An interface should be compact and responsible for a single area of responsibility. Don't cram everything into one interface—otherwise, the implementation will become heavy and confusing.

**Mistake №3: Ignoring the Benefits of Testability.**

If you don't use interfaces to substitute dependencies in tests, your tests can become slow and unreliable, especially when they're working with real databases or networks.

**Mistake №4: Multiple Implementations, No DI.**

If you've created multiple implementations of an interface but hardcoded one of them, you're losing all the flexibility of your architecture. Use dependency injection (**DI**)!

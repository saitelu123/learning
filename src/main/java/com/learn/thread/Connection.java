package com.learn.thread;

import java.util.concurrent.Semaphore;

// Singleton class
public class Connection {
	private static Connection instance;

	private int connections = 0;

	private Semaphore sem = new Semaphore(10, true);

	private Connection() {

	}

	public static Connection getInstance() {
		if (instance == null) {
			instance = new Connection();
		}
		return instance;

	}

	public void connect() {

		try {
			sem.acquire();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			doConnect();
		} finally {
			sem.release();
		}

	}

	public void doConnect() {

		synchronized (this) {
			connections++;
			System.out.println("Current Connections : " + connections);
		}
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		synchronized (this) {
			connections--;
		}

	}

	/*
	 * This class is a **thread-safe Singleton** that uses a **Semaphore** to limit concurrent access to a shared resource—simulating something like a connection pool. Let’s break it down:

---

## 🧠 Purpose of the Class

- To ensure **only one instance** of `Connection` exists (Singleton).
- To allow **up to 10 concurrent connections** using a `Semaphore`.
- To track and display the number of active connections.

---

## 🔍 Key Components Explained

### 1. **Singleton Pattern**

```java
private static Connection instance;

public static Connection getInstance() {
    if (instance == null) {
        instance = new Connection();
    }
    return instance;
}
```

- Ensures only one `Connection` object is created.
- ⚠️ **Not thread-safe**: multiple threads could create multiple instances if they call `getInstance()` simultaneously. You can fix this using synchronized blocks or the Bill Pugh Singleton pattern.

---

### 2. **Semaphore for Concurrency Control**

```java
private Semaphore sem = new Semaphore(10, true);
```

- Allows **10 permits**, meaning **up to 10 threads** can call `connect()` concurrently.
- The second argument `true` enables **fairness**, ensuring threads acquire permits in FIFO order.

---

### 3. **connect() Method**

```java
public void connect() {
    sem.acquire(); // Waits for a permit
    try {
        doConnect(); // Simulates connection work
    } finally {
        sem.release(); // Releases the permit
    }
}
```

- Acquires a permit before proceeding.
- Ensures that no more than 10 threads can be inside `doConnect()` at once.

---

### 4. **doConnect() Method**

```java
synchronized (this) {
    connections++;
    System.out.println("Current Connections : " + connections);
}
Thread.sleep(1000);
synchronized (this) {
    connections--;
}
```

- Increments the `connections` counter inside a synchronized block to ensure thread safety.
- Sleeps for 1 second to simulate work.
- Decrements the counter afterward.

---

## ✅ What This Class Achieves

- **Limits concurrency** using a semaphore.
- **Tracks active connections** safely.
- **Implements Singleton** (though not thread-safe yet).
- **Simulates connection handling** with realistic delays.

---

## 🛠️ Suggested Improvements

To make it production-ready:

### 🔒 Make Singleton Thread-Safe
```java
public static synchronized Connection getInstance() {
    if (instance == null) {
        instance = new Connection();
    }
    return instance;
}
```

Or use the **Bill Pugh Singleton** for better performance.

### 📊 Add Logging or Metrics
To monitor usage patterns, you could log timestamps or thread IDs.

---


	 */
	
	 
}

package com.learn.thread;

import java.util.LinkedList;
import java.util.Random;

public class WaitAndNotifyExample2 {

	private static LinkedList<Integer> list = new LinkedList<>();
	private final static int LIMIT = 10;

	private static Object lock = new Object();

	public static void main(String[] args) throws InterruptedException {
		Thread t1 = new Thread(new Runnable() {
			public void run() {
				try {
					producer();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		});

		Thread t2 = new Thread(new Runnable() {
			public void run() {
				try {
					consumer();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		});

		t1.start();
		t2.start();

		t1.join();
		t2.join();
	}

	public static void producer() throws InterruptedException {

		int value = 0;
		while (true) {

			synchronized (lock) {
				while (list.size() == LIMIT) {
					lock.wait();
				}
				list.add(value++);
				lock.notify();
			}
		}
	}

	public static void consumer() throws InterruptedException {

		Random random = new Random();

		while (true) {
			synchronized (lock) {

				while (list.size() == 0) {
					lock.wait();
				}

				System.out.print("List Size : " + list.size());
				int value = list.removeFirst();
				System.out.println("; value is : " + value);
				lock.notify();
			}

			Thread.sleep(random.nextInt(1000));

		}

	}

}


/*
 * This Java program demonstrates a classic **producer-consumer** scenario using `wait()` and `notify()` for thread synchronization. Here's a breakdown of how it works:

---

### 🧠 Core Concepts Used
- **Multithreading**: Two threads (`t1` and `t2`) run concurrently.
- **Shared Resource**: A `LinkedList<Integer>` acts as a buffer.
- **Synchronization**: A common `lock` object ensures thread-safe access.
- **Wait/Notify Mechanism**: Used to coordinate producer and consumer actions.

---

### 🏗️ Structure Overview

| Component        | Role                                                                 |
|------------------|----------------------------------------------------------------------|
| `list`           | Shared buffer between producer and consumer                          |
| `LIMIT`          | Max size of the buffer                                               |
| `lock`           | Monitor object for synchronization                                   |
| `producer()`     | Adds integers to the buffer until it's full                         |
| `consumer()`     | Removes integers from the buffer when it's not empty                |
| `main()`         | Starts and joins both threads                                        |

---

### 🔄 Execution Flow

#### 1. **Producer Thread (`t1`)**
- Continuously generates integers.
- Acquires the lock.
- If `list.size() == LIMIT`, it **waits**.
- Otherwise, adds a value to the list and calls `notify()` to wake up the consumer.

```java
while (list.size() == LIMIT) {
    lock.wait(); // Wait if buffer is full
}
list.add(value++);
lock.notify(); // Wake up consumer
```

#### 2. **Consumer Thread (`t2`)**
- Continuously consumes integers.
- Acquires the lock.
- If `list.size() == 0`, it **waits**.
- Otherwise, removes the first value and calls `notify()` to wake up the producer.
- Sleeps for a random time to simulate processing delay.

```java
while (list.size() == 0) {
    lock.wait(); // Wait if buffer is empty
}
int value = list.removeFirst();
System.out.println("List Size : " + list.size() + "; value is : " + value);
lock.notify(); // Wake up producer
```

---

### ⚠️ Key Points to Note

- **`wait()` and `notify()` must be called inside a synchronized block**.
- **Only one thread can hold the lock at a time**, ensuring safe access to the shared list.
- **`notify()` wakes up one waiting thread**, not all. If multiple threads are waiting, consider using `notifyAll()`.

---

### 🧪 Sample Output (varies per run)
```
List Size : 10; value is : 0
List Size : 9; value is : 1
...
```

 * /
 */
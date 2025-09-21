package com.learn.thread;

import java.util.Random;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class ProducerAndConsumer {

	private static BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(10);

	public static void main(String[] args) throws InterruptedException {
		Thread t1 = new Thread(new Runnable() {
			public void run() {
				try {
					producer();
				} catch (InterruptedException e) {
				}
			}
		});

		Thread t2 = new Thread(new Runnable() {
			public void run() {
				try {
					consumer();
				} catch (InterruptedException e) {
				}
			}
		});

		t1.start();
		t2.start();

		t1.join();
		t2.join();
	}

	public static void producer() throws InterruptedException {
		Random random = new Random();
		while (true) {
			queue.put(random.nextInt(100));
		}
	}

	public static void consumer() throws InterruptedException {
		Random random = new Random();
		while (true) {
			Thread.sleep(100);
			if (random.nextInt(10) == 0) {
				Integer value = queue.take();
				System.out.println("Taken value: " + value + "; Queue in size: " + queue.size());
			}
		}
	}
	
	/*
	 * Absolutely, Sai! This Java program is a classic example of the **Producer-Consumer problem** using a `BlockingQueue`. Let’s break it down step by step so it’s crystal clear:

---

### 🧠 Core Concept
The **Producer-Consumer** pattern is used to coordinate work between two threads:
- **Producer** generates data and puts it into a shared queue.
- **Consumer** takes data from the queue and processes it.

The `BlockingQueue` handles synchronization internally, so you don’t need to manually use `wait()` or `notify()`.

---

### 🧱 Key Components

#### 1. **BlockingQueue Initialization**
```java
private static BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(10);
```
- A thread-safe queue with a fixed capacity of 10.
- Automatically blocks the producer if the queue is full, and blocks the consumer if the queue is empty.

---

#### 2. **Main Method**
```java
Thread t1 = new Thread(...); // Producer thread
Thread t2 = new Thread(...); // Consumer thread
```
- Two threads are created: one for producing and one for consuming.
- `start()` begins execution, and `join()` ensures the main thread waits for both to finish (though they run infinitely).

---

#### 3. **Producer Logic**
```java
public static void producer() throws InterruptedException {
    Random random = new Random();
    while (true) {
        queue.put(random.nextInt(100)); // Blocks if queue is full
    }
}
```
- Continuously generates random integers between 0–99.
- Uses `put()` which blocks if the queue is full—ensuring thread safety.

---

#### 4. **Consumer Logic**
```java
public static void consumer() throws InterruptedException {
    Random random = new Random();
    while (true) {
        Thread.sleep(100); // Simulates delay
        if (random.nextInt(10) == 0) { // ~10% chance to consume
            Integer value = queue.take(); // Blocks if queue is empty
            System.out.println("Taken value: " + value + "; Queue in size: " + queue.size());
        }
    }
}
```
- Sleeps for 100ms to simulate processing time.
- Only consumes when `random.nextInt(10) == 0`, adding unpredictability.
- `take()` blocks if the queue is empty.

---

### 🧪 Behavior Summary
- The producer floods the queue with random numbers.
- The consumer occasionally takes a number and prints it.
- The `BlockingQueue` ensures thread-safe communication and handles blocking automatically.

	 * 
	 */
}

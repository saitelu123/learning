package com.learn.thread;

import java.util.Scanner;

public class WaitAndNotify {

	public static void main(String[] args) throws InterruptedException {
		WaitAndNotify wait = new WaitAndNotify();

		Thread t1 = new Thread(new Runnable() {
			public void run() {
				try {
					wait.producer();
				} catch (InterruptedException e) {
				}
			}
		});

		Thread t2 = new Thread(new Runnable() {
			public void run() {
				try {
					wait.consumer();
				} catch (InterruptedException e) {
				}
			}
		});

		t1.start();
		t2.start();

		t1.join();
		t2.join();

	}

	public void producer() throws InterruptedException {
		synchronized (this) {
			System.out.println("Producer thread running");
			wait();
			System.out.println("Resumed: because of notify");
		}
	}

	public void consumer() throws InterruptedException {
		Scanner scanner = new Scanner(System.in);
		Thread.sleep(2000);
		synchronized (this) {
			System.out.println("Waiting for return key");
			scanner.nextLine();
			System.out.println("Return key prressed");
			notify();
		}
	}
}

/*
 * Great choice, Sai! This code is a textbook demonstration of how Java's `wait()` and `notify()` methods work for thread coordination using intrinsic locks. Let’s break it down clearly and concisely:

---

### 🧵 Purpose of the Program

This program simulates a simple **producer-consumer interaction** using **low-level thread communication** with `wait()` and `notify()`. It shows how one thread can pause execution until another thread signals it to resume.

---

### 🔍 Key Concepts Used

- **`synchronized` block**: Ensures mutual exclusion and defines the monitor lock.
- **`wait()`**: Causes the current thread to wait until another thread calls `notify()` or `notifyAll()` on the same object.
- **`notify()`**: Wakes up one thread that's waiting on the object's monitor.

---

### 🧱 Code Breakdown

#### 1. **Main Method**
```java
WaitAndNotify wait = new WaitAndNotify();
```
- Creates a shared object `wait` that both threads will synchronize on.

```java
Thread t1 = new Thread(() -> wait.producer());
Thread t2 = new Thread(() -> wait.consumer());
```
- Two threads are created:
  - `t1` runs the `producer()` method.
  - `t2` runs the `consumer()` method.

---

#### 2. **Producer Method**
```java
public void producer() throws InterruptedException {
    synchronized (this) {
        System.out.println("Producer thread running");
        wait(); // Releases lock and waits
        System.out.println("Resumed: because of notify");
    }
}
```
- Acquires the lock on `this`.
- Prints a message.
- Calls `wait()`, which:
  - Releases the lock.
  - Suspends the thread until another thread calls `notify()` on the same object.
- Once notified, resumes and prints the final message.

---

#### 3. **Consumer Method**
```java
public void consumer() throws InterruptedException {
    Scanner scanner = new Scanner(System.in);
    Thread.sleep(2000); // Simulates delay
    synchronized (this) {
        System.out.println("Waiting for return key");
        scanner.nextLine(); // Waits for user input
        System.out.println("Return key pressed");
        notify(); // Wakes up producer thread
    }
}
```
- Waits 2 seconds to simulate some delay.
- Acquires the same lock on `this`.
- Waits for user to press Enter.
- Calls `notify()` to wake up the waiting producer thread.

---

### 🧪 Execution Flow

1. `t1` starts and enters `producer()`, prints "Producer thread running", then waits.
2. `t2` starts, sleeps for 2 seconds, then waits for user input.
3. When Enter is pressed, `t2` calls `notify()`, waking up `t1`.
4. `t1` resumes and prints "Resumed: because of notify".

---

 */

package com.learn.thread;

import java.util.Random;

public class InteruptExample {

	public static void main(String[] args) throws InterruptedException {

		System.out.println("Starting...");

		Thread t1 = new Thread(new Runnable() {
			public void run() {

				Random random = new Random();

				for (int i = 0; i < 1E8; i++) {

					/*
					 * if (Thread.currentThread().isInterrupted()) {
					 * System.out.println("Interupted"); break; }
					 */
					try {
						Thread.sleep(1);
					} catch (InterruptedException e) {
						System.out.println("Interupted");
						break;
					}
					Math.sin(random.nextDouble());
				}
			}
		});

		t1.start();

		t1.sleep(500);

		t1.interrupt();
		t1.join();

		System.out.println("Finished...");
	}
}

/*
 * This program demonstrates how **thread interruption** works in Java, particularly how a thread can be interrupted during a blocking operation like `Thread.sleep()`.

Let’s walk through it:

---

## 🧠 Purpose

To show how a thread responds to an **interrupt signal**, especially when it's sleeping, and how to handle it gracefully.

---

## 🔍 Key Concepts

| Concept               | Explanation                                                                 |
|------------------------|-----------------------------------------------------------------------------|
| `Thread.sleep(ms)`     | Causes the thread to pause for a specified time                             |
| `interrupt()`          | Signals a thread that it should stop what it's doing                        |
| `InterruptedException` | Thrown when a sleeping or waiting thread is interrupted                     |
| `isInterrupted()`      | Checks if the thread has been interrupted (commented out in your code)      |

---

## 🔄 Execution Flow

### 1. **Main Thread Starts**
```java
System.out.println("Starting...");
```

### 2. **Thread `t1` is Created**
- Runs a loop up to `1E8` (100 million iterations).
- In each iteration:
  - Sleeps for 1 ms.
  - Computes a sine value (just to simulate work).
  - If interrupted during sleep, catches `InterruptedException`, prints `"Interupted"`, and breaks the loop.

```java
try {
    Thread.sleep(1);
} catch (InterruptedException e) {
    System.out.println("Interupted");
    break;
}
```

> Note: The commented-out `isInterrupted()` block is another way to check for interruption, but it only works if the thread is not blocked.

---

### 3. **Main Thread Sleeps**
```java
t1.sleep(500);
```
⚠️ This line is **not ideal**. You're calling `sleep()` on `t1`, but `sleep()` is a static method—it always affects the **current thread**, which is the **main thread**, not `t1`.

So effectively, the **main thread** sleeps for 500 ms.

---

### 4. **Main Thread Interrupts `t1`**
```java
t1.interrupt();
```
- Sends an interrupt signal to `t1`.
- Since `t1` is likely sleeping, it throws `InterruptedException` and exits the loop.

---

### 5. **Main Thread Waits for `t1` to Finish**
```java
t1.join();
```
- Ensures `t1` completes before printing `"Finished..."`.

---

## ✅ Output Example

```
Starting...
Interupted
Finished...
```

---

## 🛠️ Suggested Fix

To avoid confusion with `t1.sleep(500)`, replace it with:

```java
Thread.sleep(500); // This clearly pauses the main thread
```

---


 */

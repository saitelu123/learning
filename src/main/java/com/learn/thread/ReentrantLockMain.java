package com.learn.thread;

import java.util.Scanner;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockMain {

	private int count = 0;

	private Lock reentrantLock = new ReentrantLock();
	
	private Condition cond = reentrantLock.newCondition();
	

	private void increment() {
		for (int i = 0; i < 10000; i++) {
			count++;
		}
	}

	public void firstThread() throws InterruptedException {
		
		reentrantLock.lock();
		System.out.println("Waiting....");
		cond.await();
		
		System.out.println("Woken Up");
		try {
			increment();
		} finally {
			reentrantLock.unlock();
		}
	}

	public void secondThread() throws InterruptedException {
		Thread.sleep(1000);
		reentrantLock.lock();
		System.out.println("Press the return key");
		new Scanner(System.in).nextLine();
		System.out.println("Got new return key");
		
		cond.signal();
		
		try {
			increment();
		} finally {
			reentrantLock.unlock();
		}
	}

	public void finished() {
		System.out.println("Count : " + count);
	}
}
/*
 * This Java class `ReentrantLockMain` demonstrates how to use **`ReentrantLock`** and **`Condition`** to coordinate two threads—similar to `wait()` and `notify()` but with more flexibility and control.

---

### 🔍 Purpose of the Program
To show how one thread can **wait** for a signal from another thread using `Condition.await()` and `Condition.signal()`—all managed under a `ReentrantLock`.

---

### 🧱 Key Components Breakdown

| Element                  | Description                                                                 |
|--------------------------|-----------------------------------------------------------------------------|
| `count`                  | Shared counter variable                                                     |
| `ReentrantLock`          | Explicit lock used for thread synchronization                              |
| `Condition`              | Used to suspend and resume threads under the lock                          |
| `increment()`            | Increments `count` 10,000 times                                             |
| `firstThread()`          | Waits for a signal before incrementing                                      |
| `secondThread()`         | Waits for user input, then signals the first thread and increments          |
| `finished()`             | Prints the final value of `count`                                           |

---

### 🔄 Execution Flow

#### 1. **`firstThread()`**
- Acquires the lock.
- Prints "Waiting...."
- Calls `cond.await()` → suspends execution and **releases the lock**.
- Once signaled, resumes and prints "Woken Up".
- Calls `increment()` and releases the lock.

```java
reentrantLock.lock();
System.out.println("Waiting....");
cond.await(); // Waits for signal
System.out.println("Woken Up");
increment();
reentrantLock.unlock();
```

#### 2. **`secondThread()`**
- Sleeps for 1 second to ensure `firstThread()` gets to `await()`.
- Acquires the lock.
- Prompts user to press Enter.
- Signals the condition → wakes up `firstThread()`.
- Calls `increment()` and releases the lock.

```java
Thread.sleep(1000);
reentrantLock.lock();
System.out.println("Press the return key");
new Scanner(System.in).nextLine(); // Waits for user input
cond.signal(); // Wakes up firstThread
increment();
reentrantLock.unlock();
```

#### 3. **`finished()`**
- Prints the final value of `count`, which should be `20000` if both threads increment successfully.

---

### ✅ Why Use `ReentrantLock` and `Condition`?

Compared to `synchronized` and `wait/notify`, this approach:
- Allows **multiple condition variables** per lock.
- Offers **fine-grained control** over locking and signaling.
- Avoids potential pitfalls of intrinsic locking (like missed signals).

---


 */

package com.learn.thread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class SemaphoreExample {
	
	public static void main(String[] args) throws InterruptedException {
		
		
		ExecutorService executor = Executors.newCachedThreadPool();
		
		for(int i=0; i<200; i++) {
			executor.submit(new Runnable() {
				public void run() {
					Connection.getInstance().connect();
				}
			});
		}
		
		executor.shutdown();
		
		executor.awaitTermination(1, TimeUnit.DAYS);
	}
	


	/*
	 *
---

### 🔐 What Is a Semaphore?

A **semaphore** is a concurrency control mechanism that manages access to a shared resource using **permits**. Threads can:
- **Acquire** a permit to proceed (`acquire()`)
- **Release** a permit when done (`release()`)

---

### 🧱 Code Breakdown

```java
Semaphore sem = new Semaphore(1);
```
- Initializes a semaphore with **1 permit**.
- This means **only one thread** can acquire it at a time.

```java
sem.release();
```
- Increases the number of available permits by **1**.
- Now the semaphore has **2 permits** (1 initial + 1 released).

```java
sem.acquire();
```
- Decreases the number of permits by **1**.
- After this, the semaphore has **1 permit** left.

```java
System.out.println(sem.availablePermits());
```
- Prints the number of remaining permits: **1**

---

### 📊 Final Output

```
1
```

---

### 🧠 Why Use Semaphores?

Semaphores are useful when:
- You want to **limit concurrent access** to a resource (e.g., a pool of connections).
- You need **flexible control** over how many threads can enter a critical section.

	 */
}

package com.learn.thread;

import java.io.IOException;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CallableAndFutureExample {

	public static void main(String[] args) {
		ExecutorService execute = Executors.newCachedThreadPool();
		
		Future<Integer> future = execute.submit(new Callable<Integer>() {

			@Override
			public Integer call() throws Exception {
			Random random = new Random();
			int duration = random.nextInt(4000);
			if (duration > 2000) {
				throw new  IOException("Sleeping for too long");
			}
			
			System.out.println("Starting ...");
			Thread.sleep(duration);
			System.out.println("Finished");
			
				return duration;
			}
		});
		
		execute.shutdown();
		
		try {
			System.out.println("Result from Future : "+future.get());
		} catch (InterruptedException | ExecutionException e) {
			System.out.println(e.getCause());
		}
		
		// Instead of below code we can use Callable and Future
		/*
		 * execute.submit(new Runnable() { public void run() {
		 * 
		 * Random random = new Random(); int duration = random.nextInt(4000);
		 * System.out.println("Starting ... ");
		 * 
		 * try { Thread.sleep(duration); } catch (InterruptedException e) { // TODO
		 * Auto-generated catch block e.printStackTrace(); }
		 * 
		 * System.out.println("Finished..");
		 * 
		 * } });
		 */

	
	}
}


/*
 * This program is a great demonstration of how to use **`Callable`** and **`Future`** in Java to execute tasks asynchronously and retrieve results or handle exceptions. Let’s break it down:

---

## 🧠 Purpose of the Program

To show how:
- A task can be executed in a separate thread using `Callable`
- The result (or exception) can be retrieved using `Future`
- Compared to `Runnable`, `Callable` can return a value and throw checked exceptions

---

## 🔍 Key Concepts

| Concept       | Description                                                                 |
|---------------|-----------------------------------------------------------------------------|
| `Callable<T>` | A task that returns a result of type `T` and can throw exceptions           |
| `Future<T>`   | Represents the result of an asynchronous computation                        |
| `ExecutorService` | Manages thread execution and lifecycle                                   |
| `submit()`    | Submits a `Callable` or `Runnable` to the executor                          |

---

## 🔄 Execution Flow

### 1. **Executor Setup**
```java
ExecutorService execute = Executors.newCachedThreadPool();
```
- Creates a thread pool that can dynamically reuse threads.
- Ideal for short-lived asynchronous tasks.

---

### 2. **Submitting a Callable Task**
```java
Future<Integer> future = execute.submit(new Callable<Integer>() {
    public Integer call() throws Exception {
        int duration = new Random().nextInt(4000);
        if (duration > 2000) {
            throw new IOException("Sleeping for too long");
        }
        System.out.println("Starting ...");
        Thread.sleep(duration);
        System.out.println("Finished");
        return duration;
    }
});
```

- A random sleep duration (0–3999 ms) is generated.
- If duration > 2000 ms, an `IOException` is thrown.
- Otherwise, it sleeps and returns the duration.

---

### 3. **Shutting Down the Executor**
```java
execute.shutdown();
```
- Gracefully shuts down the executor after task submission.

---

### 4. **Retrieving the Result**
```java
try {
    System.out.println("Result from Future : " + future.get());
} catch (InterruptedException | ExecutionException e) {
    System.out.println(e.getCause());
}
```

- `future.get()` blocks until the task completes.
- If the task threw an exception, it’s wrapped in `ExecutionException`.
- `e.getCause()` reveals the original exception (e.g., `IOException`).

---

### 🆚 Runnable vs Callable

The commented-out `Runnable` version:
- Can’t return a result
- Can’t throw checked exceptions

Using `Callable` and `Future` gives you:
- **Result retrieval**
- **Exception handling**
- **Better control over asynchronous tasks**

---

### 🧪 Sample Output (varies per run)

If duration ≤ 2000:
```
Starting ...
Finished
Result from Future : 1234
```

If duration > 2000:
```
java.io.IOException: Sleeping for too long
```

---


 */

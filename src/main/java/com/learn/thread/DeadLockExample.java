package com.learn.thread;

import java.util.Random;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class DeadLockExample {

	private Account a1 = new Account();
	private Account a2 = new Account();

	private Lock lock1 = new ReentrantLock();
	private Lock lock2 = new ReentrantLock();

	private void acquireLocks(Lock firstLock, Lock secondLock) throws InterruptedException {

		while (true) {
			// Acquire locks
			boolean gotFirstLock = false;
			boolean gotSecondLock = false;

			try {
				gotFirstLock = firstLock.tryLock();
				gotSecondLock = secondLock.tryLock();
			} finally {
				if (gotFirstLock && gotSecondLock) {
					return;
				}
				if (gotFirstLock) {
					firstLock.unlock();
				}
				if (gotSecondLock) {
					secondLock.unlock();
				}
			}

			Thread.sleep(1);
		}
	}

	public void firstThread() throws InterruptedException {
		Random rand = new Random();
		for (int i = 0; i < 10000; i++) {
			acquireLocks(lock1, lock2);
			// When you process 2 locks alternatively it will cause dead lock, below is
			// lock1, lock2
			/*
			 * lock1.lock(); lock2.lock();
			 */
			try {
				Account.transfer(a1, a2, rand.nextInt(100));
			} finally {
				lock1.unlock();
				lock2.unlock();
			}

		}

	}

	public void secondThread() throws InterruptedException {
		Random rand = new Random();
		for (int i = 0; i < 10000; i++) {
			acquireLocks(lock2, lock1);

			// When you process 2 locks alternatively it will cause dead lock, below is
			// lock2, lock1
			/*
			 * lock2.lock(); lock1.lock();
			 */
			try {
				Account.transfer(a2, a1, rand.nextInt(100));
			} finally {
				lock1.unlock();
				lock2.unlock();
			}

		}
	}

	private void finished() {
		System.out.println("Account 1 balance : " + a1.getBalance());
		System.out.println("Account 2 balance : " + a2.getBalance());
		System.out.println("Total balance : " + (a1.getBalance() + a2.getBalance()));
	}

	class Account {
		private int balance = 1000;

		public void deposit(int amount) {
			balance += amount;
		}

		public void withdrawl(int amount) {
			balance -= amount;
		}

		public int getBalance() {
			return balance;
		}

		public static void transfer(Account a1, Account a2, int amount) {
			a1.withdrawl(amount);
			a2.deposit(amount);
		}
	}

	public static void main(String[] args) throws InterruptedException {
		DeadLockExample de = new DeadLockExample();

		Thread t1 = new Thread(new Runnable() {
			public void run() {
				try {
					de.firstThread();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		});

		Thread t2 = new Thread(new Runnable() {
			public void run() {
				try {
					de.secondThread();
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

		de.finished();
	}
	
	/*
	 * This Java program is a well-crafted demonstration of **deadlock avoidance** using `ReentrantLock` and `tryLock()` in a multi-threaded account transfer scenario. Let’s break it down step by step:

---

## 🧠 Purpose of the Program

To simulate **money transfers** between two accounts (`a1` and `a2`) using two threads, while safely acquiring locks to avoid **deadlocks**.

---

## 🔐 Key Components

| Component         | Description                                                                 |
|-------------------|-----------------------------------------------------------------------------|
| `Account` class   | Represents a bank account with deposit, withdrawal, and balance methods     |
| `transfer()`      | Static method to move money from one account to another                     |
| `lock1`, `lock2`  | Reentrant locks used to protect access to `a1` and `a2`                     |
| `acquireLocks()`  | Tries to acquire both locks without causing deadlock                       |
| `firstThread()`   | Transfers money from `a1` to `a2`                                           |
| `secondThread()`  | Transfers money from `a2` to `a1`                                           |
| `finished()`      | Prints final balances and total                                             |

---

## 🔄 Execution Flow

### 1. **Main Method**
- Creates an instance of `DeadLockExample`.
- Starts two threads: `t1` and `t2`.
- Waits for both threads to finish using `join()`.
- Prints final balances.

### 2. **Account Class**
Each account starts with a balance of **1000**. The `transfer()` method:
```java
public static void transfer(Account a1, Account a2, int amount) {
    a1.withdrawl(amount);
    a2.deposit(amount);
}
```
This simply moves money between accounts—**no net gain or loss** in total balance.

### 3. **acquireLocks()**
This method avoids deadlock by:
- Trying to acquire both locks using `tryLock()`.
- If both are acquired, it returns.
- If only one is acquired, it releases it and retries after a short sleep.

This prevents the classic deadlock scenario where:
- Thread A locks `lock1` and waits for `lock2`
- Thread B locks `lock2` and waits for `lock1`

### 4. **firstThread() and secondThread()**
Each thread performs 10,000 transfers:
- `firstThread()` transfers from `a1 → a2`
- `secondThread()` transfers from `a2 → a1`
- Each transfer amount is randomly chosen between 0 and 99

Locks are acquired using `acquireLocks()` to ensure safety.

---

## ✅ Output Explanation

```java
System.out.println("Account 1 balance : " + a1.getBalance());
System.out.println("Account 2 balance : " + a2.getBalance());
System.out.println("Total balance : " + (a1.getBalance() + a2.getBalance()));
```

Since all operations are **transfers**, the total balance remains constant:

- Initial: `1000 + 1000 = 2000`
- After transfers: still `2000`

The individual balances may vary, but the sum will always be **2000**.

---

## 🧠 Bonus Insight

If you had used `lock1.lock()` and `lock2.lock()` directly in both threads with reversed order, you'd risk a **deadlock**. Your use of `tryLock()` with retry logic is a textbook solution to avoid it.

---


	 
	 */

}

# thread-demo

https://medium.com/@riteshimsian/difference-between-instance-synchronization-and-static-synchronization-with-example-and-interview-3999e1263d18
What could happen if multiple customers are trying to perform transactions on their individual accounts concurrently? Is the withdraw and deposit methods thread-safe in this scenario?
The withdraw and deposit methods are synchronized on the instance level, meaning only one thread can modify the balance of a specific account at a time. If two threads are accessing the same BankAccount object, they will be serialized, i.e., one thread will wait until the other finishes, ensuring no race condition on the balance.

However, if threads are accessing different BankAccount objects, they can operate concurrently without blocking each other, as each instance has its own lock.

In short, the methods are thread-safe at the individual account level, but only one thread can modify a given account at a time.

If multiple customers are performing transactions at the same time, what happens when they try to update the static field transactionCount using the recordTransaction() method? How would static synchronization handle this?
The recordTransaction() method is synchronized statistically on the BankAccount.class object, meaning it ensures only one thread can update the transactionCount across all instances of BankAccount at a time.

Problem: Even if multiple threads are updating their individual BankAccount instances concurrently, they will be forced to queue up when they try to update the transactionCount because it is synchronized on the class-level (shared among all instances).

This leads to: A potential bottleneck if there are many customers trying to perform transactions at the same time. Even though each customer has their own account, they are blocking each other for the shared resource (transactionCount).

What would happen if you remove the synchronized keyword from the withdraw, deposit, and recordTransaction methods? What kind of problems might occur?
Without synchronized:
Withdraw/Deposit methods: If multiple threads access the same account, a race condition may occur, where one thread reads the balance while another thread is updating it, leading to an incorrect balance.

Transaction count: The transactionCount may be updated inconsistently, with two threads simultaneously incrementing it, leading to lost updates or incorrect transaction counts.

Example of a problem: If two customers simultaneously withdraw or deposit, they might read the same balance and cause issues like both withdrawing more money than available.

How would you improve the implementation to handle the scenario more effectively, considering performance and correctness?
Improving withdraw and deposit:

You could leave the instance synchronization as is if you need thread safety for individual accounts. However, you can optimize performance by using ReentrantLock instead of synchronized for more fine-grained control and better performance in high-contention scenarios.
Improving recordTransaction:

For static synchronization, one approach would be to use double-locking or ReentrantLock to minimize the contention. You could also consider using an atomic counter (AtomicInteger) to avoid synchronization overhead.

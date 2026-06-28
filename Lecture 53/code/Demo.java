import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Demo {
    public static void main(String[] args) {

        Resource r1 = new Resource();

        Thread t1 = new Thread(() -> r1.f1());

        Thread t2 = new Thread(() -> r1.f1());

        Thread t3 = new Thread(() -> r1.f1());
        

        t1.start();
        t2.start();
        t3.start();
    }
}

class Resource {

    Lock lock = new ReentrantLock();

    void f1() {
        lock.lock();

        try {
            System.out.println(Thread.currentThread().getName() + " entered"); 

            try {
                Thread.sleep(2000);
            }
            catch(Exception e) {}

            System.out.println(Thread.currentThread().getName() + " exited"); 
        }
       finally {
            lock.unlock();
       }
    }
}


// Lock lock = new ReentrantLock();
// ReentrantLock lock = new ReentrantLock();

// ==========>> Case 1 <<========
// Lock lock = new ReentrantLock();
//       Lock
//         │
//         ▼
//   ReentrantLock Object

// Accessible methods:
// lock()
// unlock()
// tryLock()
// newCondition()
// ...
    
// ==========>> Case 2 <<========
// ReentrantLock lock = new ReentrantLock();
//    ReentrantLock
//          │
//          ▼
//    ReentrantLock Object

// Accessible methods:
// lock()
// unlock()
// tryLock()
// newCondition()
// ...
// +
// getHoldCount()
// isLocked()
// hasQueuedThreads()
// getQueueLength()
// isHeldByCurrentThread()
// ...

// Use Lock lock = new ReentrantLock(); by default because it programs to the interface, making the code more flexible 
// and easier to change. Use ReentrantLock as the reference type only when you need implementation-specific methods like 
// getHoldCount(), 
// isLocked(), 
// or hasQueuedThreads();

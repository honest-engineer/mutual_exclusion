import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class Account {
  private final Lock lock = new ReentrantLock();
  private int limit = 10000;

  public void check() {
    System.out.println("check limit:" + limit);
  }

  public void pay(int amount) {
    lock.lock();
    try {
      System.out.println("pay start ID:" + Thread.currentThread().getId());
      if (limit >= amount) {
        try {
          Thread.sleep(100);
        } catch (InterruptedException e) {
          e.printStackTrace();
        }
        limit = limit - amount;
      } else {
        System.out.println("You have exceeded your limit!");
      }
      System.out.println("pay end ID:" + Thread.currentThread().getId());
    } finally {
      lock.unlock();
    }
  }
}

public class Main {
  private static final int THREAD_COUNT = 2;

  public static void main(String[] args) throws Exception {
    Account account = new Account();

    Runnable[] tasks = new Runnable[THREAD_COUNT];
    Thread[] threads = new Thread[THREAD_COUNT];

    for (int i = 0; i < THREAD_COUNT; i++) {
      int amount = 4000 * (i + 1); 
      tasks[i] = () -> {
        account.pay(amount);
      };
      threads[i] = new Thread(tasks[i]);
    }

    account.check();

    for (Thread t : threads) {
      t.start();
    }

    for (Thread t : threads) {
      t.join();
    }

    account.check();
  }
}
class MyClass {
  private final Object lockX = new Object();
  private final Object lockY = new Object();

  private void m_sleep(int ms) {
    try {
      Thread.sleep(ms);
    } catch (InterruptedException e) {
      e.printStackTrace();
    }
  }

  public void funcA() {
    System.out.println("A start ID:" + Thread.currentThread().getId());
    synchronized(lockX) {
      System.out.println("A lock X");
      m_sleep(100);
      synchronized(lockY) {
        System.out.println("A lock Y");
        m_sleep(100);
        System.out.println("A unlock Y");
      }
      System.out.println("A unlock X");
    }
    System.out.println("A end ID:" + Thread.currentThread().getId());
  }

  public void funcB() {
    System.out.println("B start ID:" + Thread.currentThread().getId());
    synchronized(lockY) {
      System.out.println("B lock Y");
      m_sleep(100);
      synchronized(lockX) {
        System.out.println("B lock X");
        m_sleep(100);
        System.out.println("B unlock X");
      }
      System.out.println("B unlock Y");
    }
    System.out.println("B end ID:" + Thread.currentThread().getId());
  }
}

public class Main {
  public static void main(String[] args) throws Exception {
    MyClass clazz = new MyClass();
    Runnable taskA = clazz::funcA;
    Runnable taskB = clazz::funcB;

    new Thread(taskA).start();
    new Thread(taskB).start();
  }
}

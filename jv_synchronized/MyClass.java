public class MyClass {
  static void m_sleep(int ms) {
    try {
      Thread.sleep(ms);
    } catch (InterruptedException e) {
      e.printStackTrace();
    }
  }

  /*
   * Instance Method
   */
  public void myInstanceMethod() {
    System.out.println(Thread.currentThread().getName() + ": instanceMethod start");
    m_sleep(100);
    System.out.println(Thread.currentThread().getName() + ": instanceMethod end");
  }

  public synchronized void syncInstanceMethodA() {
    System.out.println(Thread.currentThread().getName() + ": syncInstanceMethodA start");
    m_sleep(100);
    System.out.println(Thread.currentThread().getName() + ": syncInstanceMethodA end");
  }

  public synchronized void syncInstanceMethodB() {
    System.out.println(Thread.currentThread().getName() + ": syncInstanceMethodB start");
    m_sleep(100);
    System.out.println(Thread.currentThread().getName() + ": syncInstanceMethodB end");
  }

  /*
   * Class Method
   */
  public static void myStaticMethod() {
    System.out.println(Thread.currentThread().getName() + ": staticMethod start");
    m_sleep(100);
    System.out.println(Thread.currentThread().getName() + ": staticMethod end");
  }

  public static synchronized void syncStaticMethodA() {
    System.out.println(Thread.currentThread().getName() + ": syncStaticMethodA start");
    m_sleep(100);
    System.out.println(Thread.currentThread().getName() + ": syncStaticMethodA end");
  }

  public static synchronized void syncStaticMethodB() {
    System.out.println(Thread.currentThread().getName() + ": syncStaticMethodB start");
    m_sleep(100);
    System.out.println(Thread.currentThread().getName() + ": syncStaticMethodB end");
  }
}

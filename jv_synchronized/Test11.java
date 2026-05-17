public class Test11 {
  public static void main(String[] args) throws Exception {
    MyClass clazz = new MyClass();
    Runnable task = clazz::myInstanceMethod;

    new Thread(task).start();
    new Thread(task).start();
  }
}

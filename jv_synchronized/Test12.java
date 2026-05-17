public class Test12 {
  public static void main(String[] args) throws Exception {
    MyClass clazz = new MyClass();
    Runnable task = clazz::syncInstanceMethodA;

    new Thread(task).start();
    new Thread(task).start();
  }
}

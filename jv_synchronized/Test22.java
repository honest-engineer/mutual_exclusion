public class Test22 {
  public static void main(String[] args) throws Exception {
    Runnable task = MyClass::syncStaticMethodA;

    new Thread(task).start();
    new Thread(task).start();
  }
}

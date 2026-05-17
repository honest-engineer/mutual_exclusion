public class Test21 {
  public static void main(String[] args) throws Exception {
    Runnable task = MyClass::myStaticMethod;

    new Thread(task).start();
    new Thread(task).start();
  }
}

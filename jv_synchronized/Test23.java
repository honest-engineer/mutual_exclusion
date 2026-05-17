public class Test23 {
  public static void main(String[] args) throws Exception {
    Runnable taskA = MyClass::syncStaticMethodA;
    Runnable taskB = MyClass::syncStaticMethodB;

    new Thread(taskA).start();
    new Thread(taskB).start();
  }
}

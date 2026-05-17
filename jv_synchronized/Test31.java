public class Test31 {
  public static void main(String[] args) throws Exception {
    MyClass clazz = new MyClass();
    Runnable taskA = clazz::syncInstanceMethodA;
    Runnable taskB = MyClass::syncStaticMethodB;

    new Thread(taskA).start();
    new Thread(taskB).start();
  }
}

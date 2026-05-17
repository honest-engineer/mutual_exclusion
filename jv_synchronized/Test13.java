public class Test13 {
  public static void main(String[] args) throws Exception {
    MyClass clazz1 = new MyClass();
    MyClass clazz2 = new MyClass();
    Runnable taskA = clazz1::syncInstanceMethodA;
    Runnable taskB = clazz2::syncInstanceMethodB;

    new Thread(taskA).start();
    new Thread(taskB).start();
  }
}

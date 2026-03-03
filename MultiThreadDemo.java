class MyTask implements Runnable {
private String taskName;
public MyTask(String name) {
this.taskName = name;
}
@Override
public void run() {
for (int i = 1; i <= 3; i++) {
System.out.println(taskName + " is performing step " + i);
try {
Thread.sleep(1000); 
} catch (InterruptedException e) {
System.out.println(e.getMessage());
}
}
System.out.println(taskName + " completed.");
}
}
public class MultiThreadDemo {
public static void main(String[] args) {
Thread thread1 = new Thread(new MyTask("Download-Thread"));
Thread thread2 = new Thread(new MyTask("Music-Thread"));
thread1.start();
thread2.start();
}
}
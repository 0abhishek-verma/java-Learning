class A extends Thread {
    public void run() {
        for(int i=1;i<=10;i++){
            System.out.println("Hiii");
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
class B extends Thread{
    public void run(){
        for(int i=1;i<=10;i++){
            System.out.println("Hello");
             try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class Demo {
    public static void main(String[] args) {
        A a = new A();
        B b = new B();
        System.out.println(a.getPriority());
        a.start();
        b.start();
    }
}
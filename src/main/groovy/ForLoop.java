public class ForLoop {
    public static void main(String[] args) throws InterruptedException {


        for (int i = 10; i > 0; i--) { // open bracket after your for
            Thread.sleep(1000); // int 1=10 starts with 10, if 10>0, takes 1 from 10
            System.out.println(i); // print our new 1 after the first loop and so on

        }
        System.out.println("Launch");
    }
}

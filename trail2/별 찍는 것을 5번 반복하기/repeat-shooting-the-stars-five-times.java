public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        for(int i =0; i<5;i++){
            p();
            System.out.println();
        }
    }
    public static void p(){
        for(int i =0; i<10; i++){
            System.out.printf("%c", '*');
        }
    }
}
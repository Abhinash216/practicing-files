public class Initialization {
    static int x=10;
    static int y=40;

 public static int math1(int a, int b){
    System.out.println(a+b);
    return x+y;
}

   public static void main(String [] args){
    System.out.println(math1(20,30));
}
}
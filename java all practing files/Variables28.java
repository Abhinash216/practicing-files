public class Variables28{
   public static int math1(int a, int b, int c){
     System.out.println(a+b+c);
     return a+math2(30,40);
}
public static int math2(int d, int e){
  System.out.println(d+e);
  return math3(20);
}

public static int math3(int f){
System.out.println(f);
return f;
}

public static void main (String [] args){

    math1(10,20,30);
}
}
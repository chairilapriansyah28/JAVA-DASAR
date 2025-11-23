public class OperasiMatematika {
   public static void main(String[] args) {
        int a = 100;
        int b = 20;

       System.out.println(a + b);
       System.out.println(a-b);
       System.out.println(a * b);
       System.out.println(a / b);
       System.out.println(a % b);

       System.out.println("operasi> augmented agsciment");
       int c = 200;

       c += 10;
       System.out.println(c);
       c -= 10;
       System.out.println(c);
       c *= 10;
       System.out.println(c);
       c /= 10;
       System.out.println(c);
       c %= 10;
       System.out.println(c);

       System.out.println("operasi> unary operator");
       int d = 100;
       d++;
       System.out.println(d);
       d--;
       System.out.println(d);
    }
}
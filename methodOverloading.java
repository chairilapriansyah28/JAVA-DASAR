public class methodOverloading {
    public static void main(String[] args) {
       sey();
       sey("chairil");
       sey("chairil","apriansyah");
    }
    static void sey(){
        System.out.println("helo");
    }
    static void  sey(String nama){
        System.out.println("hele" + nama);
    }
    static void  sey(String nama, String lastnama){
        System.out.println("hele" + nama  + lastnama);
    }
}

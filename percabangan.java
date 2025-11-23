public class percabangan {
    public static void main(String[] args) {
        var nilai = 80;
        var sikap = 30;

        if (nilai >= 80 && sikap >= 73){
            System.out.println("anda lulus broww");
        }else {
            System.out.println("anda tidaklulus brayy");
        }
        System.out.println("komplek if,elif dan else");
        if (nilai >= 90 && sikap >= 90){
            System.out.println("nilai A");
        } else if (nilai >=80 && sikap >= 78) {
            System.out.println("nilai B");
        } else if (nilai >= 70 && sikap >= 70) {
            System.out.println("nilai c");
        } else if (nilai >= 60 && sikap >=60) {
            System.out.println("nilai D");
        }else {
            System.out.println("nilai E");
        }
    }
}

public class ifStatemant {
    public static void main(String[] args) {
        var nilai = 75;
        var absen = 90;

        if (nilai >= 78 && absen >=80){
            System.out.println("sia lulus brayy ga bakal keluar karna operator end harus keduanya true");
        }
        if (nilai >= 78 || absen >=80){
            System.out.println("sia lulus brayy");
        }
    }
}

public class operasiPerbandingan {
    public static void main(String[] args) {
        int a =100;
        int b =100;
        System.out.println(a>b);
        System.out.println(a<b);
        System.out.println(a==b);
        System.out.println(a<=b);
        System.out.println(a>=b);
        System.out.println(a!=b);

        System.out.println("Operaasibolean");
        var absen = 70 ;
        var nilaiAkhir = 90;
        boolean luluAbsen = absen >= 74;
        boolean lulusNilai = nilaiAkhir >= 75;
        var lulus = lulusNilai && luluAbsen;
        var lulusan = lulusNilai || luluAbsen;
        System.out.println(lulusan);
        System.out.println(lulus);
    }
}

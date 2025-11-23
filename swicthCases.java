public class swicthCases {
    public static void main(String[] args) {
        var nilai = "E";
        switch (nilai){
            case "A":
                System.out.println("wow luluss nilai tinggi");
                break;
            case "B":
            case "C":
                System.out.println("anda lulus");
                break;
            case "D":
                System.out.println("anda tida lulus");
                break;
            default:
                System.out.println("mungkin anda salah jurusan");
        }
    }
}

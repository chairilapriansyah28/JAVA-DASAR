public class methodVariableArgument {
    public static void main(String[] args) {
        int [] nilai={80,50,57,50};
        cekKelulusan("chairil",nilai);
    }
    static void cekKelulusan(String nama, int [] nilai){
        var total = 0;
        for (var value : nilai){
            total += value;
        }
        var finaly = total / nilai.length;
        if (finaly >= 70){
            System.out.println("anda"+ nama +"Lulus");
        }else {
            System.out.println("anda "+ nama + "tidak Lulus");
        }
    }
}

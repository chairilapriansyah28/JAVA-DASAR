public class breakDanContinue {
    public static void main(String[] args) {
        var bilangan = 1;
        while (true){
            System.out.println("bilangan"+ bilangan);
            bilangan++;
            if (bilangan > 10){
                break;
            }
            System.out.println("continue");

        for (var nilai = 1;nilai<=100;nilai++){
            if (nilai % 2 == 0){
                continue;
            }
            System.out.println("berhenti"+ nilai);
        }

        }
    }
}

public class methodrekursif {
    public static void main(String[] args) {
        System.out.println(faktorialLoop(8));
        System.out.println(faktorialrecursive(8));
    }
    static int faktorialLoop(int value){
        var result = 1;

        for (var nilai = 1; nilai <= value; nilai++){
            result *= nilai;
        }
        return result;
    }
    static  int faktorialrecursive(int value){
        if (value == 1){
            return 1;
        }else {
            return value * faktorialrecursive(value -1);
        }
    }
}

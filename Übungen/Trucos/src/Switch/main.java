package Switch;

public class main {

    public static void main(String[] args) {
        int i = 5;

        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
                System.out.println("i es menor que cinco");
                break;
            case 5:
                System.out.println("i es cinco");
                break;
            case 6:
            case 7:
            case 8:
            case 9:
                System.out.println("i es menor que diez y mayor a cinco");
                break;
            default:
                System.out.println("i es diez o mayor a diez");
        }
    }
}

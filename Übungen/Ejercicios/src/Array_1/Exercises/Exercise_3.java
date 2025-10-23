package Array_1.Exercises;

public class Exercise_3 {

    public static void main(String[] args) {
        int num[] = {1, 1, 2, 3, 4, 5, 1, 7};
        int searchNumber = 7;

        System.out.println(buscadorAdd(num, searchNumber));

    }

    public static int buscadorAdd(int num[], int searchNumber) {
        int occ = 0;
        for (int j : num) {
            if (j == searchNumber) {
                occ++;
            }
        }
        return occ;
    }

}

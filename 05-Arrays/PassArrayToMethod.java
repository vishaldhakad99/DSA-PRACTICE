// Passing an array to a method (changes reflect in original array)
public class PassArrayToMethod {
    void update(int[] arr) {
        arr[0] = 100;
        arr[5] = 200;
    }

    public static void main(String[] args) {
        int[] n = {60, 20, 30, 70, 50, 34, 56};

        System.out.println("Before calling method:");
        for (int i : n) {
            System.out.print(i + " ");
        }

        System.out.println();
        System.out.println("After calling method:");
        PassArrayToMethod obj = new PassArrayToMethod();
        obj.update(n);
        for (int i : n) {
            System.out.print(i + " ");
        }
    }
}

import java.util.Scanner;

public class Task2 {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);

        int[] array = new int[10];
        int count = 0;

        System.out.println("Enter 10 integer numbers: ");
        for(int i=0; i<array.length; i++){
            array[i] = input.nextInt();
        }

        System.out.print("Array: ");
        for(int i=0; i<array.length; i++){
            System.out.print(array[i] + " ");
            if(array[i] % 3 == 0 || array[i] == 0){
                count++;
            }
        }
        System.out.print("\nCount: " + count);
    }
}

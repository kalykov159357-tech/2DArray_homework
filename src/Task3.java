import java.util.Scanner;

public class Task3 {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);

        int[] array = {1, 3, 9, 8, 9, 1, 4, 2};
        boolean found = false;
        System.out.print("Enter a value: ");
        int num = input.nextInt();

        for(int i=0; i<array.length; i++) {
            if (num == array[i]) {
                System.out.println("Index: " + i);
                found = true;
                break;
            }
        }

        if(!found){
            System.out.println("Not found.");
        }

    }
}

import java.util.Scanner;

public class Task4 {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);

        int[] array = {1, 15, 8, 24, 17, 20, 6};

        System.out.print("Enter a limit: ");
        int limit = input.nextInt();
        boolean found = false;

        System.out.print("Original: ");
        for(int current : array){
            System.out.print(current + " ");
        }

        System.out.print("\nModified: ");
        for(int i=0; i<array.length; i++){

            if( array[i] > limit){
                array[i] = limit;
                found = true;
            }
            System.out.print(array[i] + " ");
        }
        if(!found){
            System.out.println("\nIn array have not the elements largest than the limit value");
        }


    }
}

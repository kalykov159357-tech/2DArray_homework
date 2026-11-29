public class Task9 {
    public static void main (String[] args){

        int[][] array = {
                {11, 12, 13},
                {21, 22, 23},
                {31, 32, 33}
        };

        System.out.print("Array: ");
        for(int i=0; i<array.length; i++){
            System.out.println();

            for(int j=0; j<array[i].length; j++){
                System.out.print(array[i][j] + " ");
            }
        }
        System.out.println("\n");

        for(int i=0; i<array.length; i++){
            int sum = 0;

            for(int j=0; j<array[i].length; j++){
                sum += array[i][j];

            }
            System.out.println("Sum of row " + i + ": " + sum);
        }
    }
}

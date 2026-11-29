public class Task10 {
    public static void main (String[] args){

        int[][] array = {
                {2, 0, 15, 8},
                {17, 19, 22, 10},
                {-4, 26, 14, 7}
        };

        System.out.print("Array:");
        for(int i=0; i<array.length; i++){
            System.out.println();

            for(int j=0; j<array[i].length; j++){
                System.out.print(array[i][j] + " ");

            }
        }
        System.out.println("\n");

        for(int i=0; i<array.length; i++){
            int max = array[i][0];

            for(int j=0; j<array[i].length; j++){

                if(max < array[i][j]){
                    max = array[i][j];
                }

            }
            System.out.println("Max of row " + i + ": " + max);
        }
    }
}

public class Task8 {
    public static void main (String[] args){

        int[] array = {2, 16, 9, 0, 23, 4};
        int[] array_2 = {17, 16, 0, 0, 5, 4};
        int matches = 0;

        System.out.print("Array: ");
        for(int current : array){
            System.out.print(current + " ");
        }

        System.out.print("\nArray_2: ");
        for(int current : array_2){
            System.out.print(current + " ");
        }

        for(int i=0; i<array.length; i++){
            if(array[i] == array_2[i]){
                matches++;
            }
        }
        System.out.print("\nMatches: " + matches);
    }
}

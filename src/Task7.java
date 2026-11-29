public class Task7 {
    public static void main (String[] args){

        int[] array = {1, 25, 0, 27, -4, 5};
        int[] array_2 = new int[array.length];

        System.out.print("Array: ");
        for(int i=0; i<array.length; i++){

            array_2[i] = array[i] * 2;
            System.out.print(array[i] + " ");
        }

        System.out.print("\nDoubled array: ");
        for(int current : array_2){

            System.out.print(current + " ");
        }
    }
}

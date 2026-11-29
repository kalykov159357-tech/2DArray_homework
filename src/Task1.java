public class Task1 {
    public static void main (String[] args){
        int[] array = {2, 13, 19, 5, 9, 26, 3, 17};
        int sum = 0;

        System.out.print("Array: ");
        for(int current : array){
            System.out.print(current + " ");
        }

        for(int i=1; i<array.length; i += 2){
            sum += array[i];
        }

        System.out.println("\nSum: " + sum);
    }
}

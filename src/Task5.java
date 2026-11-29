public class Task5 {
    public static void main (String[] args){

        int[] array = {45, 120, 39, 23, 87};
        int total = 0;

        System.out.print("Array: ");
        for(int current : array){

            total += current;
            System.out.print(current + " ");
        }

        double average = (double)total / array.length;

        System.out.println("\nTotal: " + total);
        System.out.println("Average: " + average);
    }
}

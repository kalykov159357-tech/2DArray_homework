import java.util.Scanner;

public class Task6 {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);

        int[] scores = new int[6];
        int passed = 0;

        System.out.println("Enter 6 scores: ");

        for(int i=0; i<scores.length; i++){

            do {
                scores[i] = input.nextInt();
                if(scores[i] < 0 || scores[i] > 100){
                    System.out.println("Error! Scores must be more than negative and less than 100");
                }

            }while(scores[i] < 0 || scores[i] > 100);

            if(scores[i] >= 60){
                passed++;
            }

        }

        System.out.print("Scores: ");
        for(int current : scores){
            System.out.print(current + " ");
        }

        System.out.print("\nPassed: " + passed);


    }
}

import java.util.Scanner;
import java.util.Arrays;
public class ArrayTask {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] Arrayss = {2, 5, 8, 3, 4, 6, 10, 15, 20, 1, 11};
//Identifying indexes
        for (int i = 0; i < Arrayss.length; ++i) {
            for (int k = i + 1; k < Arrayss.length - 1; ++k) {
                if (Arrayss[i] > Arrayss[k]) {
//Swapping the array values
                    int temporary = Arrayss[i];
                    Arrayss[i] = Arrayss[k];
                    Arrayss[k] = temporary;
                }
            }
        }
        System.out.println(Arrayss.toString());


//Linear search
        System.out.println("Enter a number for Linear search: ");
        int userAnswer = input.nextInt();
        for (int i = 0; i < Arrayss.length; i++) {
            if (Arrayss[i] == userAnswer) {
                System.out.println("In List");
                break;
            }
            if (i == Arrayss.length) {
                System.out.println("Not in list");
            }
        }


//Binary search
        System.out.println("Enter a number for binary search: ");
        int Secondresponse = input.nextInt();
        int low = 0;
        int high = Arrayss.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (Arrayss[mid] == Secondresponse) {
                System.out.println("In the list");
                break;
            } else if (Arrayss[mid] < Secondresponse) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        if (low > high) {
            System.out.println("It is not in the list");}

//Sort in ascending and descending order
        int[] ascendingArrayss = Arrays.copyOf(Arrayss, Arrayss.length);
            Arrays.sort(ascendingArrayss);
            System.out.println("Ascending:  " + Arrays.toString(ascendingArrayss));
            int[] descendingArrayss = Arrays.copyOf(ascendingArrayss, ascendingArrayss.length);
            for (int i = 0, j = descendingArrayss.length - 1; i < j; i++, j--) {
                int number = descendingArrayss[i];
                descendingArrayss[i] = descendingArrayss[j];
                descendingArrayss[j] = number;
            }
            System.out.println("Descending: " + Arrays.toString(descendingArrayss));
        }
    }

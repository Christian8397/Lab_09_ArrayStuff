import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] dataPoints = new int[100];
        Random rand = new Random();

        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rand.nextInt(100) + 1;
        }

        for (int i = 0; i < dataPoints.length; i++) {
            System.out.print(dataPoints[i]);
            if (i < dataPoints.length - 1) {
                System.out.print(" | ");
            }
        }
        System.out.println();

        int sum = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            sum += dataPoints[i];
        }
        double average = getAverage(dataPoints);

        System.out.println("The sum of dataPoint is: " + sum);
        System.out.println("The average of dataPoint is: " + getAverage(dataPoints));

        int userValue = SafeInput.getRangedInt(in, "Enter an integer value between 1 and 100", 1, 100);

        int count = 0;
        for (int i = 0; i < dataPoints.length; i++)
        {
            if (dataPoints[i] == userValue)
            {
                count++;
            }
        }
        System.out.println("The value " + userValue + " was found " + count + " time(s) in the array.");

        // 5️⃣ Prompt user for a value to find the first occurrence
        int searchValue = SafeInput.getRangedInt(in, "Enter another integer value between 1 and 100", 1, 100);

        boolean found = false;
        int position = -1;
        for (int i = 0; i < dataPoints.length; i++)
        {
            if (dataPoints[i] == searchValue)
            {
                found = true;
                position = i;
                break;
            }
        }

        if (found)
        {
            System.out.println("The value " + searchValue + " was found at position " + (position + 1) + " in the array.");
        } else
        {
            System.out.println("The value " + searchValue + " was NOT found in the array.");
        }

        int min = dataPoints[0];
        int max = dataPoints[0];
        for (int i = 1; i < dataPoints.length; i++) {
            if (dataPoints[i] < min) min = dataPoints[i];
            if (dataPoints[i] > max) max = dataPoints[i];
        }
        System.out.println("Minimum value in the array: " + min);
        System.out.println("Maximum value in the array: " + max);
    }

    public static double getAverage(int values[])
    {
        int sum = 0;
        for (int i = 0; i < values.length; i++)
        {
            sum += values[i];
        }
        return (double) sum / values.length;
    }
}
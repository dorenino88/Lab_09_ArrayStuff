import java.sql.SQLOutput;
import java.util.Random;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        int dataPoints [] = new int [100];
        Random rnd = new Random();
        Scanner in = new Scanner(System.in);

        int dataSum = 0;
        int dataAve = 0;
        for (int x = 0;x<dataPoints.length;x++)
        {
            dataPoints[x] = rnd.nextInt(100) + 1;
            System.out.printf("%d | ",dataPoints[x]);
//            if (x % 20 == 0 && x >0)
//            {
//                System.out.println();
//            }

            dataSum += dataPoints[x];
            dataAve = dataSum / dataPoints.length;

        }
        int min = dataPoints[0];
        for (int x = 0;x<dataPoints.length;x++)
        {
            if (min > dataPoints[x])
            {
                min = dataPoints[x];
            }
        }
        int max = dataPoints[0];
        for (int x = 0; x < dataPoints.length; x ++)
        {
            if (max < dataPoints[x])
            {
                max = dataPoints[x];
            }
        }
        System.out.println("\n\n");
        System.out.println("The min of random array dataPoints is: " + min);
        System.out.println();
        System.out.println("The max of random array dataPoints is: " + max);
        System.out.println("The total of random array dataPoints is " + dataSum);
        System.out.println();
        System.out.println("The average of random array dataPoints is " + dataAve);
        int target = SafeInput.getRangedInt(in, "Enter search value ", 1, 100);
        boolean foundFlag = false;
        for(int d = 0; d < dataPoints.length; d++)
        {
            if(dataPoints[d] == target)  // got a new max
            {
                System.out.println("Value " + target + " found:" + d);
                foundFlag = true;
            }
        }
        if(!foundFlag)
            System.out.println("Value not found");

        // short circuit search with break  Find First
        target = SafeInput.getRangedInt(in, "Enter search val", 1, 100);
        foundFlag = false;
        for(int d = 0; d < dataPoints.length; d++)
        {
            if(dataPoints[d] == target)  // got a new max
            {
                System.out.println("The value " + target + " was found at array index " + d);
                foundFlag = true;
                break;
            }
        }
        if(!foundFlag)
            System.out.println("Value not found");

        double dataPointsDouble[] = {19.78,67.89,33.54,26.8};
        System.out.println("Average of dataPoints is: " + getAverage(dataPointsDouble));
    }

    public static double getAverage(double values[])
    {
        double sumDouble = 0;
        double avgDouble = 0;
        for (int x = 0;x < values.length;x++)
        {
            sumDouble += values[x];
        }
        avgDouble = sumDouble / values.length;
        return avgDouble;
    }

}
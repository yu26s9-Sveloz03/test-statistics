package com.pluralsight;

import java.util.Arrays;

public class TestStatistics {
    static void main() {
        int[] testScores = {56,79,85,98,68,86,72,91,88,84};

        // find average

        double sum = 0;
        int amount = 0;

        for ( int testScore : testScores){
            sum += testScore;
            amount ++;
        }

        double average = sum/amount;

        // find highest and lowest score

        Arrays.sort(testScores);
        int highest = testScores[testScores.length-1];
        int lowest = testScores[0];

        // find median

        double lowerMed = testScores[testScores.length/2-1];
        int highMed = testScores[testScores.length/2];
        double median = (lowerMed + highMed) / 2;

        //output

        System.out.printf("Average: %.2f\n",average);
        System.out.printf("Highest Score: %d\n", highest);
        System.out.printf("Lowest Score: %d\n", lowest);
        System.out.printf("Median: %.2f\n", median);
    }
}

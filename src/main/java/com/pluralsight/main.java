package com.pluralsight;

public class main {
    public static void main(){
        TestStatistics test1 = new TestStatistics();

        double[] arr = {20,30,40};
        int[] array = {88,79,45,78,56,34,89,76,43,46}; //This is an array of 10 scores
        double[] arr1 = {1,2,3,4};


        System.out.println(test1.avarage(arr));

        System.out.println(test1.highScore(arr));

        System.out.println(test1.lowScore(arr));
        
        System.out.println(test1.median(arr1));
    }

}

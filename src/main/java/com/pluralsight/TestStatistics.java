package com.pluralsight;

import java.util.Arrays;
public class TestStatistics {


    //given a list of numbers it will be giving you an average score
    public static double avarage(double arr[]) {


        double sum = 0;

        for(int i = 0; i < arr.length; i++){
            sum += arr[i];
        }

        double avg = sum / arr.length;



        return avg;
    }

    //This will take an array of numbers and return the highest score
    public static double highScore(double arr[]){

        double highestscore = arr[0];

        for(int i = 0; i < arr.length; i++){
            if (arr[i] > highestscore){
                highestscore = arr[i];
            }
        }



        return highestscore;
    }

    //this will take an array of numbers and return the lowest score
    public static double lowScore(double arr[]){

        double lowestscore = arr[0];

        for(int i = 0; i < arr.length; i++){
            if (arr[i] < lowestscore){
                lowestscore = arr[i];
            }
        }


        return lowestscore;
        }

    //this method will be returning the median
    public static double median(double arr[]){
        //This is how you sort an array
        Arrays.sort(arr);
        double median;

        if((arr.length % 2) != 0){
            median = arr[arr.length/2];


        }
        else{
            median = ((arr[(arr.length/2) - 1] + (arr[arr.length/2]))) / 2;
        }

        return median;


    }


}

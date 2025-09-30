package com.pluralsight;

import java.util.Scanner;

public class HighScoreWins {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Enter your score in the following format.");
        System.out.println("Home:Visitor|21:9 ");
        String userScore = scanner.nextLine();
        String [] pipeSplit = userScore.split("\\|"); //splits into 2
        String [] nameSplit = pipeSplit[0].split(":"); //splits team name
        String [] colonSplit = pipeSplit[1].split(":"); //splits scores
        int scoreOne = Integer.parseInt(colonSplit[0]);
        String teamOne = nameSplit[0];
        int scoreTwo = Integer.parseInt(colonSplit[1]);
        String teamTwo = nameSplit[1];;

        if (scoreOne > scoreTwo) {
            System.out.println("Winner: " + teamOne);
//            System.out.println(colonSplit[0]);
        } else if (scoreTwo > scoreOne) {
            System.out.println("Winner: " + teamTwo);
//            System.out.println(colonSplit[1]);
        } else {
            System.out.println("Tie");
        }
    }
}

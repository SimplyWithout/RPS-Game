import java.util.Scanner;
import java.util.Random;
import java.util.Arrays;


public class Main {

    public static void main(String[] args) {


        boolean isVerified = false;


        while (!isVerified) {
            Scanner scan = new Scanner(System.in);
            System.out.println("Enter the access code to continue:");
            String verify = scan.nextLine().toLowerCase();


            if (!verify.equals("abc")) {
                System.out.println("Incorrect access code, please try again.");
            }



            if (verify.equals("abc")) {
                isVerified = true;
                System.out.println("Access granted, welcome to Rock,Paper, Scissors!");


                while (isVerified) {

                    String[] choices = {"rock", "paper", "scissors"};
                    Random random = new Random();
                    int index = random.nextInt(choices.length);

                    System.out.println("Enter \"Rock\", \"Paper\", or \"Scissors\". Or type \"Stop\" to stop.");
                    String input = scan.nextLine().toLowerCase();


                    if (input.equals("stop")) {
                        System.out.println("I had fun playing, bye for now!");
                        break;



                    } else {
                        if (!Arrays.asList(choices).contains(input) || input.isBlank()) {
                            System.out.println("Please write the proper input in the prompt!");


                        } else {

                            String consoleoutput = choices[index].substring(0, 1).toUpperCase() + choices[index].substring(1);
                            String useroutput = input.substring(0, 1).toUpperCase() + input.substring(1);


                            if (choices[index].equals(input)) {

                                System.out.println("My play = " + consoleoutput);
                                System.out.println("Your play = " + useroutput);
                                System.out.println("We tie!");

                            } else if (choices[index].equals("paper") && input.equals("rock")
                                    || choices[index].equals("rock") && input.equals("scissors")
                                    || choices[index].equals("scissors") && input.equals("paper")) {

                                System.out.println("My play = " + consoleoutput);
                                System.out.println("Your play = " + useroutput);
                                System.out.println("I win!");

                            } else {
                                System.out.println("My play = " + consoleoutput);
                                System.out.println("Your play = " + useroutput);
                                System.out.println("You win!");
                            }


                        }
                    }
                }

            }

            }
        }
    }

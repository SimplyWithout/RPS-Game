import java.util.Scanner;
import java.util.Random;
import java.util.Arrays;


public class Main {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        boolean isVerified = false;


        while (!isVerified) {

            System.out.println("Enter the access code to continue:");
            String verify = scan.nextLine().toLowerCase();


            if (!verify.equals("abc")) {
                System.err.println("Incorrect access code, please try again.");
            }




            if (verify.equals("abc")) {
                isVerified = true;
                System.out.println("Access granted, welcome to Rock, Paper, Scissors!");




                System.out.println("Would you like to keep score? Reply \"Yes\", then select the options. Otherwise, reply \"No\".");
                String keepscore = scan.nextLine().toLowerCase();
                if (keepscore.equals("yes")) {
                    System.out.println("Please specify if you'd like an infinite score, or a specific one\nReply \"inf\" for an infinite score, or \"custom\" for a custom score.");
                    String scoretype = scan.nextLine().toLowerCase();

                    if (scoretype.equals("custom")) {
                        System.out.println("Please reply with the score you'd like to play until.");
                        int customscore = scan.nextInt();
                        scan.nextLine();
                        System.out.println("Perfect, we will play until " + customscore + ". Good luck!");

                    } else if (scoretype.equals("inf")) {
                        System.out.println("We will play for infinity. Good luck!");
                    }

                }


                int userscore = 0;
                int cpuscore = 0;
                while (true) {



                    String[] choices = {"rock", "paper", "scissors"};
                    Random random = new Random();
                    int index = random.nextInt(choices.length);





                    System.out.println("Enter \"Rock\", \"Paper\", or \"Scissors\". Or type \"Stop\" to stop.");
                    String input = scan.nextLine().toLowerCase();


                    if (input.equals("stop")) {
                        System.out.println("I had fun playing, bye for now!");
                        scan.close();
                        break;



                    } else {






                        if (!Arrays.asList(choices).contains(input) || input.isBlank()) {
                            System.err.println("Please write the proper input in the prompt!");



                        } else {

                            String consoleoutput = choices[index].substring(0, 1).toUpperCase() + choices[index].substring(1);
                            String useroutput = input.substring(0, 1).toUpperCase() + input.substring(1);





                            if (choices[index].equals(input)) {

                                System.out.println("My play = " + consoleoutput);
                                System.out.println("Your play = " + useroutput);
                                System.out.println("We tie!");
                                System.out.println("YOU | CPU");
                                System.out.println(userscore + "  |  " + cpuscore);

                            } else if (choices[index].equals("paper") && input.equals("rock")
                                    || choices[index].equals("rock") && input.equals("scissors")
                                    || choices[index].equals("scissors") && input.equals("paper")) {

                                System.out.println("My play = " + consoleoutput);
                                System.out.println("Your play = " + useroutput);
                                System.out.println("I win!");
                                cpuscore++;
                                System.out.println("YOU | CPU");
                                System.out.println(userscore + "  |  " + cpuscore);

                            } else {
                                System.out.println("My play = " + consoleoutput);
                                System.out.println("Your play = " + useroutput);
                                System.out.println("You win!");
                                userscore++;
                                System.out.println("YOU | CPU");
                                System.out.println(userscore + "  |  " + cpuscore);

                            }


                        }
                    }
                }

            }

            }
        }
    }

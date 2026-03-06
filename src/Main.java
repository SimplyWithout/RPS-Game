import java.util.Scanner;
import java.util.Random;
import java.util.Arrays;


public class Main {
test
    public static void main(String[] args) {


        boolean isHuman = false;


        Scanner scan = new Scanner(System.in);
        System.out.println("Are you human? Reply \"Yes\" or \"No\"");
        String verify = scan.nextLine().toLowerCase();



        if (verify.equals("yes")) {
            isHuman = true;
        }

        if (isHuman) {
            System.out.println("You are human, continue with the prompts.");



            while (isHuman) {

                String[] choices = {"rock", "paper", "scissors"};
                Random random = new Random();
                int index = random.nextInt(choices.length);

                System.out.println("Enter \"Rock\", \"Paper\", or \"Scissors\". Or type \"Stop\" to stop.");
                String input = scan.nextLine().toLowerCase();

                String consoleoutput = choices[index].substring(0, 1).toUpperCase() + choices[index].substring(1);
                String useroutput = input.substring(0, 1).toUpperCase() + input.substring(1);

                if (input.equals("stop")) {
                    System.out.println("I had fun playing, bye for now!");
                    isHuman = false;

                }else {
                    if(!Arrays.asList(choices).contains(input)){
                        System.out.println("Please write the proper input in the prompt!");



                    } else {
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

        } else {
            System.out.println("You are not human, you will be destroyed with a raygun!!!!");

        }
    }
}
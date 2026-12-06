
import java.io.*;
import java.util.*;

public class FlashCard
{
    public static void main(String[] args) throws IOException
    {
        // Create your map, you can assume it will always be <String, String>

        Map<String, String> map = new HashMap<>();

        // Set up file reading
        String fileName = "numbers.txt"; // if the program errors then add data/ before the file name
        FileReader fin = new FileReader(fileName);
        Scanner info = new Scanner(fin);

        // Read the information from the file
        String keyInfo = info.nextLine().split("#")[0].trim();
        String valueInfo = info.nextLine(); 

        // Read the key/value pairs from the file
        // The first part is the key and the second part is the value
        while (info.hasNextLine())
        {
            String line = info.nextLine();
            String[] parts = line.split("#", 2);

            if (parts.length == 2)
            {
                String key = parts[0].trim();
                String value = parts[1].trim();
                map.put(key, value);
            }
        }

        info.close();

        Scanner scan = new Scanner(System.in);

        boolean running = true;

        // Main menu
        while (running)
        {
            System.out.println("\n===== FLASHCARD MENU =====");
            System.out.println("1. Practice");
            System.out.println("2. Quiz");
            System.out.println("3. Quit");
            System.out.print("Choose an option: ");

            String choice = scan.nextLine();

            if (choice.equals("1") || choice.equalsIgnoreCase("Practice"))
            {
                boolean practicing = true;

                while (practicing)
                {
                    System.out.println("\nPlease enter the information for " + keyInfo + ". Type end to return to the menu.");

                    String userInput = scan.nextLine();

                    if (userInput.equalsIgnoreCase("end"))
                    {
                        practicing = false;
                    }
                    else if (map.get(userInput) != null)
                    {
                        System.out.println("Element Name: " + map.get(userInput));
                    }
                    else
                    {
                        System.out.println("Hey, so that's not an object on the list; Yikes! Would you like to add it? (y/n)");

                        String addChoice = scan.nextLine();

                        if (addChoice.equalsIgnoreCase("y"))
                        {
                            System.out.println("What is the definition of your term? ");
                            String def = scan.nextLine();

                            map.put(userInput, def);

                            FileWriter fileWriter = new FileWriter(fileName, true);
                            fileWriter.write("\n" + userInput + "#" + def);
                            fileWriter.close();

                            System.out.println("Term added successfully!");
                        }
                    }
                }
            }

            else if (choice.equals("2") || choice.equalsIgnoreCase("Quiz"))
            {
                ArrayList<String> keys = new ArrayList<String>(map.keySet());

                Collections.shuffle(keys);

                for (int i = 0; i < keys.size(); i++)
                {
                    String question = keys.get(i);
                    String answer = map.get(question);

                    System.out.println("\nWhat is the answer " + question + "?");
                    System.out.println("Type end to stop the quiz.");

                    String input2 = scan.nextLine();

                    if (input2.equalsIgnoreCase("end"))
                    {
                        break;
                    }

                    if (answer.equalsIgnoreCase(input2.trim()))
                    {
                        System.out.println("You are correct!");
                    }
                    else
                    {
                        System.out.println("Incorrect! The answer was: " + answer);
                    }
                }

                System.out.println("\nReturning to main menu...");
            }

            else if (choice.equals("3") || choice.equalsIgnoreCase("Quit"))
            {
                running = false;
                System.out.println("Thanks for using FlashCards!");
            }

            else
            {
                System.out.println("Invalid choice. Please choose Practice, Quiz, or Quit.");
            }
        }

        scan.close();
    }
}

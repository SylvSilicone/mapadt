import java.io.*;
import java.util.*;
public class FlashCard
{
    public static void main(String[] args) throws IOException 
    {
        // Create your map, you can assume it will always be <String, String>

        Map<String, String> map = new HashMap<>(); //line written by Dylan Varon (2026, 11/30/26, 10:02 AM)
        // Set up file reading   
        String fileName = "periodic.txt"; //if the program errors then add data/ before the file name
        FileReader fin = new FileReader(fileName);
        Scanner info = new Scanner(fin);
        
        // delimiters are # signs, line feeds,carriage returns
        info.useDelimiter("[#\\n\\r]");  
        // get information about the first key and value, 
        //which are the meanings of each <key, value> pair
        String keyInfo = info.next().trim();
        String valueInfo = info.next().trim();

        String key;
        String value;
        //replace false with the appropriate method call
        while (info.hasNext())   // Reads the key/value pairs from the file and puts them into the map   
        {
            key = info.next().trim(); //.trim was stolen by chatgpt, trim removes all white space in a string  
            if (info.hasNext())
            {
                value = info.next().trim();
                map.put(key, value);
            }  
            //Add the <key, value> pair to the map
            
        }
                Scanner scan = new Scanner(System.in); 
        info.close();
        boolean running = true;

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
                    System.out.println("\nPlease enter the information for " + keyInfo);
                    System.out.println("Type end to return to the main menu.");

                    String userInput = scan.nextLine();

                    if (userInput.equalsIgnoreCase("end"))
                    {
                        practicing = false;
                    }
                    else if (map.get(userInput) != null)
                    {
                        System.out.println(valueInfo + map.get(userInput));
                    }
                    else
                    {
                        System.out.println("Hey, so that's not an object on the list; Yikes! Would you like to add it? (y/n)");

                        String addChoice = scan.nextLine();

                        if (addChoice.equalsIgnoreCase("y"))
                        {
                            System.out.println("What is the definition of your term?");

                            String def = scan.nextLine();

                            map.put(userInput, def);

                            FileWriter fileWriter = new FileWriter(fileName, true);
                            fileWriter.write("\n" + userInput + "#" + def);
                            fileWriter.close();

                            System.out.println("Term successfully added!");
                        }
                    }
                }
            }

            else if (choice.equals("2") || choice.equalsIgnoreCase("Quiz"))
            {
                ArrayList<String> keys = new ArrayList<String>(map.keySet());

                Collections.shuffle(keys); //taken from chatgpt because i wanted to know if there was a more efficent shuffling method

                for (int i = 0; i < keys.size(); i++)
                {
                    String question = keys.get(i);
                    String answer = map.get(question);

                    System.out.println("\nWhat is the definition of " + question + "?");
                    System.out.println("Type end to stop the quiz.");

                    String input2 = scan.nextLine();

                    if (input2.equalsIgnoreCase("end"))
                    {
                        break;
                    }

                    if (answer.equalsIgnoreCase(input2))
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


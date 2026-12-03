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

        System.out.println("Please the information for number " + keyInfo + " type end to end this at anytime also type quiz to get a quiz on the information");
        String userInput = scan.next();
        if(userInput.equalsIgnoreCase("quiz"))
        {   
        {
            ArrayList<String> keys = new ArrayList<String>(map.keySet());
            Scanner scan2 = new Scanner(System.in); //second scanner bc without it it would automatically assume you were wrong for no reason
            for(int i = 0; i < map.size(); i++)
            {
                int key2 = (int)(Math.random() * map.size());
                String question = keys.get(key2);
                String answer = map.get(question);
                System.out.println("What is the definition of " + question + "? (Type end to stop)");

                String input2 = scan2.nextLine();
                if(input2.equalsIgnoreCase("end"))
                {
                    break;
                }
                if(answer.equalsIgnoreCase(input2))
                {
                    System.out.println("You are correct!");
                }
                else
                {
                    System.out.println("Incorrect! The answer was: " + answer);
                }
            }
            scan2.close();

        }
            }
        
        else if(map.get(userInput) != null)
        {
            System.out.println(valueInfo + map.get(userInput));
        }
        else
        {
            System.out.println("Hey, so thats not an object on the list; Yikes! Would you like to add it? (y/n)");
            String choice = scan.next();
            if(choice.equalsIgnoreCase("y"))
            {
                System.out.println("What is the definition of your term? ");
                String def = scan.next();
                map.put(userInput, def);
                FileWriter fileWriter = new FileWriter(fileName, true); //using ,true allows for the file to be appeneded instead of wiped
                fileWriter.write("\n" + userInput + "#" + def);
                fileWriter.close();
            }
        }
        scan.close();
        // Interact with user, getting keys and displaying value
        
    }
} 

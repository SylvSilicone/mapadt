import java.io.*;
import java.util.*;
import java.util.HashMap;
import java.util.Map;
public class FlashCard
{
    public static void main(String[] args) throws IOException 
    {
        // Create your map, you can assume it will always be <String, String>

        Map<String, String> map = new HashMap<>(); //line written by Dylan Varon (2026, 11/30/26, 10:02 AM)
        // Set up file reading   
        String fileName = "data/numbers.txt";
        FileReader fin = new FileReader(fileName);
        Scanner info = new Scanner(fin);
        
        // delimiters are # signs, line feeds,carriage returns
        info.useDelimiter("[#\\n\\r]");  
        // get information about the first key and value, 
        //which are the meanings of each <key, value> pair
        String keyInfo = info.next();
        String valueInfo = info.next();
        String key;
        String value;

        //replace false with the appropriate method call
        while (info.hasNext())   // Reads the key/value pairs from the file and puts them into the map   
        {
            key = info.nextLine();  
            value = info.nextLine();
            map.put(key, value);
            //Add the <key, value> pair to the map
            
        }
        info.close();
        Scanner scan = new Scanner(System.in); 

        System.out.println("Please the information for number " + keyInfo + " type end to end this at anytime");
        String userInput = scan.next();
        if(map.get(userInput) != null)
        {
            System.out.println("The " + valueInfo + " is " + map.get(userInput));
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
                FileWriter fileWriter = new FileWriter(fileName);
                fileWriter.write(userInput + "#" + def);
            }
            else
            {

            }
        }
        scan.close();
        // Interact with user, getting keys and displaying value
        
    }
} 

package removeDuplicates;
import java.util.LinkedHashSet;
import java.util.Set;

public class removeDuplicatesUsingSet {
    public static void main(String args[])
    {
        String str="hello world";
        StringBuilder sb=new StringBuilder();
        Set<Character>uniqueStr=new LinkedHashSet<>();

        for(char ch:str.toCharArray())
        {
            uniqueStr.add(ch);
        }

        for(char ch:uniqueStr)
        {
           sb.append(ch);
        }

        System.out.println(sb);

            
        
    }
    
}

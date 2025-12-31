package removeDuplicates;
import java.util.*;
class removeDuplicates
{
    public static void main(String args[])
    {
        String str="hello world";
        int strlen=str.length();
        StringBuilder sb=new StringBuilder();

        for(int i=0;i<strlen;i++)
        {
            char ch=str.charAt(i);

            boolean isDuplicates=false;

            for(int j=0;j<i;j++)
            {
                if(ch==str.charAt(j))
                {
                    isDuplicates=true;
                    break;

                }

            }
            if(!isDuplicates)
            {
                sb.append(ch);
            }
        }

        System.out.println("String after removing duplicates: "+sb);

        
       
    
    }
}
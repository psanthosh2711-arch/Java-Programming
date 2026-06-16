import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;

public class Substring{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string:");
        String S=sc.nextLine();
        if(S==null || S.length()==0){
            System.out.printf("The length of longest sub string is 0");
            return;
        }
        int first=0;
        int second=1;
        StringBuilder s=new StringBuilder();
        Set<String> set=new HashSet<String>();
        String longest="";
        
        s.append(S.charAt(first));
        while(second<S.length()){    
            if(s.indexOf(String.valueOf(S.charAt(second)))==-1){
                s.append(S.charAt(second));
                second=second+1;
            }
            else{       
                set.add(s.toString());
                s.setLength(0);
                first=first+1;
                s.append(S.charAt(first));
                second=first+1;
           }
        }
        set.add(s.toString());
        for(String str:set){
            if(str.length()>longest.length()){
                longest=str;
            }
        }
        System.out.println(longest.length());
    }
}

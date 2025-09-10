import java.util.Scanner;
public class ASCIIProcessor {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text=sc.nextLine();
        for(int i=0;i<text.length();i++){
            char ch=text.charAt(i);
            int ascii=(int)ch;
            System.out.println("Char: "+ch+" ASCII: "+ascii+" Type: "+classifyCharacter(ch));
            if(Character.isLetter(ch)){
                char t=toggleCase(ch);
                System.out.println("Toggle Case: "+t+" ASCII: "+(int)t);
                System.out.println("Difference: "+Math.abs(ch-t));
            }
        }
        System.out.println("Caesar Cipher (shift 3): "+caesarCipher(text,3));
        System.out.println("ASCII Table 65-70:");
        displayASCIITable(65,70);
        int[] arr=stringToASCII(text);
        System.out.print("ASCII Array: ");
        for(int a:arr)System.out.print(a+" ");
        System.out.println("\nBack to String: "+asciiToString(arr));
        sc.close();
    }
    public static String classifyCharacter(char ch){
        if(Character.isUpperCase(ch))return "Uppercase Letter";
        else if(Character.isLowerCase(ch))return "Lowercase Letter";
        else if(Character.isDigit(ch))return "Digit";
        else return "Special Character";
    }
    public static char toggleCase(char ch){
        if(Character.isUpperCase(ch))return (char)(ch+32);
        else if(Character.isLowerCase(ch))return (char)(ch-32);
        else return ch;
    }
    public static String caesarCipher(String text,int shift){
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<text.length();i++){
            char ch=text.charAt(i);
            if(Character.isLetter(ch)){
                char base=Character.isUpperCase(ch)?'A':'a';
                ch=(char)((ch-base+shift)%26+base);
            }
            sb.append(ch);
        }
        return sb.toString();
    }
    public static void displayASCIITable(int start,int end){
        for(int i=start;i<=end;i++)System.out.println(i+" -> "+(char)i);
    }
    public static int[] stringToASCII(String text){
        int[] arr=new int[text.length()];
        for(int i=0;i<text.length();i++)arr[i]=(int)text.charAt(i);
        return arr;
    }
    public static String asciiToString(int[] asciiValues){
        StringBuilder sb=new StringBuilder();
        for(int a:asciiValues)sb.append((char)a);
        return sb.toString();
    }
}

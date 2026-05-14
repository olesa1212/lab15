import java.util.regex.Pattern;
import java.util.regex.Matcher;
import java.util.Scanner;
import java.io.*;
void main() {
    Scanner scan = new Scanner(System.in);
    System.out.println("Введите строку с ip-адрессом");
    String a = scan.nextLine();
    String pat = ("\\b((25[0-5]|2[0-4]\\d|1\\d\\d|\\d?\\d)\\.){3}(25[0-5]|2[0-4]\\d|1\\d\\d|\\d?\\d)\\b")
    Pattern b = Pattern.compile(pat);
    Matcher c = b.matcher(a);
    String res = "Адресс v4: ";
    while(c.find()){
        System.out.println("Адресс v4: " + c.group());
        res += c.group() + " ";
    }
    try{
        File d = new File("text.txt");
        if(d.createNewFile()){
            System.out.println("File created");
        }
        else{
            System.out.println("File already exists");
        }
    }
    catch(Exception ex){
        System.out.println(ex);
    }
    try(FileWriter writer = new FileWriter("text.txt")){
        writer.write(res);
    }
    catch(IOException ex){
        System.out.println(ex);
    }
}

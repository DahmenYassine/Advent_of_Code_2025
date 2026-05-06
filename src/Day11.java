import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class Day11 {
    String Path="C:\\Users\\Yassine\\IdeaProjects\\Advent of Code 2025\\src\\Day11.txt";
    List<message> messageList=getMessageFromText();
    void main(){
        partOne();
        //partTwo();
        //System.out.println(m.recievers[0]);
    }
    public record message(String sender,String[] recievers){}
    List<message> getMessageFromText(){
        List<message> messages=new ArrayList<>();
        try (Scanner scanner = new Scanner(new File(Path))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String sender=line.substring(0,line.indexOf(':'));
                line=line.substring(line.indexOf(':')+2);
                //System.out.println(line);
                String[] recievers=line.split(" ");
                messages.add(new message(sender,recievers));
            }
        }catch (FileNotFoundException e){
            System.out.println(e);
            return null;
        }
        return messages;
    }
    message getMessageFromName(String name){
        for (message m:messageList){
            if(m.sender.equals(name)){
                return m;
            }
        }
        return null;
    }
    int searchMessage(message m){
        if(m == null){
            return 0;
        }
        int total = 0;
        for (String rec : m.recievers){
            if(rec.equals("out")){
                total += 1;
            } else {
                total += searchMessage(getMessageFromName(rec));
            }
        }
        return total;
    }
    void partOne(){
        //System.out.println(messageList);
        for (message m:messageList){
            if(Objects.equals(m.sender, "you")){
                System.out.println("The message is:"+m);
                int x=searchMessage(m);
                System.out.println(x);
            }
        }
    }
    void partTwo(){

    }
}

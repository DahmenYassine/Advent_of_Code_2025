import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Day1 {
    void main() throws FileNotFoundException {
        partOne();
        partTwo();
    }
    void partOne() throws FileNotFoundException {
        String Path="C:\\Users\\Yassine\\IdeaProjects\\Advent of Code 2025\\src\\Day1.txt";
        int pos=50;
        int psw=0;
        try (Scanner scanner = new Scanner(new File(Path))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                int num= Integer.parseInt(line.substring(1));
                char c=line.charAt(0);
                if (c=='L'){
                    pos=pos-num;
                    while(pos<0){pos+=100;}
                } else if(c=='R'){
                    pos=pos+num;
                    while(pos>=100){pos-=100;}
                }
                if(pos==0){psw+=1;}
            }
            System.out.println("Part1:");
            System.out.println("password:"+psw);
            System.out.println("pos:"+pos);
        }
        catch (Exception e){
            System.out.println(e);
        }
    }
    void partTwo() throws FileNotFoundException {
        String Path="C:\\Users\\Yassine\\IdeaProjects\\Advent of Code 2025\\src\\Day1.txt";
        int pos=50;
        int psw=0;
        try (Scanner scanner = new Scanner(new File(Path))){
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                int num= Integer.parseInt(line.substring(1));
                for (int i = 0; i < num; i++) {
                    if (line.charAt(0)== 'L') {
                        pos = (pos - 1 + 100) % 100;
                    } else if (line.charAt(0)== 'R') {
                        pos = (pos + 1) % 100;
                    }
                    if(pos==0){psw+=1;}
                }
            }
            System.out.println("Part2:");
            System.out.println("password:"+psw);
            System.out.println("pos:"+pos);
        }
        catch (Exception e){
            System.out.println(e);
        }

    }
}

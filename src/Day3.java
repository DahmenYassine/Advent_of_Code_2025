import java.io.File;
import java.util.Scanner;

public class Day3 {
    void main(){
        partOne();
        //partTwo();
    }
    void partOne() {
        int sum=0;
        String Path="C:\\Users\\Yassine\\IdeaProjects\\Advent of Code 2025\\src\\Day3.txt";
        try (Scanner scanner = new Scanner(new File(Path))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                int max=0;
                for (int i = 0; i < line.length(); i++) {
                    for (int j = i+1; j < line.length(); j++) {
                        int value=Integer.parseInt(String.valueOf(line.charAt(i)).concat(String.valueOf(line.charAt(j))));
                        if(value>max){max=value;}
                    }
                }
                sum+=max;
            }
            System.out.println(sum);
        }
        catch (Exception e){
            System.out.println(e);
        }
    }
}

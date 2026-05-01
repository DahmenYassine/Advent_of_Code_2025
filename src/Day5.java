import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Day5 {
    void main() throws FileNotFoundException {
        //partOne();
        partTwo();
    }
    boolean isIncluded(Long x,List<long[]>intervalList){
        for (long[] interval:intervalList){
            if(interval[0]<=x && x<=interval[1]){
                return true;
            }
        }
        return false;
    }
    void partOne() throws FileNotFoundException {
        int cnt=0;
        String Path="C:\\Users\\Yassine\\IdeaProjects\\Advent of Code 2025\\src\\Day5.txt";
        try (Scanner scanner = new Scanner(new File(Path))) {
            List<Long> items=new ArrayList<>();
            List<long[]> intervalList=new ArrayList<>();
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if(line.contains("-")){
                    intervalList.add(new long[]{Long.parseLong(line.substring(0,line.indexOf('-'))),Long.parseLong(line.substring(line.indexOf('-')+1))});
                }
                else if(!line.isEmpty()){
                    items.add(Long.parseLong(line));
                }
            }
            for(Long x:items){
                if(isIncluded(x,intervalList)){
                    cnt+=1;
                }
            }
            System.out.println("Count:"+cnt);
        }
        catch (Exception e){
            System.out.println(e);
        }
    }
    void partTwo() throws FileNotFoundException {
        String Path="C:\\Users\\Yassine\\IdeaProjects\\Advent of Code 2025\\src\\Day5.txt";
        try (Scanner scanner = new Scanner(new File(Path))) {
            List<long[]> intervalList=new ArrayList<>();
            List<Long> freshIngredients= new ArrayList<Long>();
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if(line.contains("-")){
                    intervalList.add(new long[]{Long.parseLong(line.substring(0,line.indexOf('-'))),Long.parseLong(line.substring(line.indexOf('-')+1))});
                }
            }
            for(long[] intervals:intervalList){
                for (long i = intervals[0]; i <= intervals[1]; i++) {
                    if(!freshIngredients.contains(i)){
                        freshIngredients.add(i);
                    }
                }
            }
            System.out.println("Count:"+freshIngredients.size());
        }
        catch (Exception e){
            System.out.println(e);
        }
    }
}

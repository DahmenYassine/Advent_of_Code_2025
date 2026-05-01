import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Day2 {
    void main() throws FileNotFoundException {
        System.out.println("Part 1 results:"+partOne());
        System.out.println("Part 2 results:"+partTwo());
        //the result should be 85513235135
    }
    boolean isRepeated(String chr,String sub){
        while(chr.contains(sub)){
            //System.out.println("chr:"+chr+",sub:"+sub);
            chr=chr.replaceFirst(sub,"");
        }
        return chr.isEmpty();
    }
    boolean isInvalidId(String i){
        i=i.replaceFirst("^0+", "");
        String firstHalf=i.substring(0,i.length()/2);
        String secondHalf=i.substring(i.length()/2);
        //System.out.println("first:"+firstHalf);
        //System.out.println("second:"+secondHalf);
        return firstHalf.equals(secondHalf);
    }
    boolean isRepeatedId(String i){
        i=i.replaceFirst("^0+", "");
        for (int j = 1; j < (i.length()/2)+1; j++) {
            String chr=i.substring(0,j);
            if(isRepeated(i,chr)){
                return false;
            }
        }
        return true;
    }
    String partOne() {
        long sum=0;
        String Path="C:\\Users\\Yassine\\IdeaProjects\\Advent of Code 2025\\src\\Day2.txt";
        try (Scanner scanner = new Scanner(new File(Path))) {
            scanner.useDelimiter(",");
            while (scanner.hasNext()) {
                String interval = scanner.next();
                long start= Long.parseLong(interval.substring(0,interval.indexOf("-")));
                long end= Long.parseLong(interval.substring(interval.indexOf("-")+1));
                //System.out.println("From:"+start+" to:"+end);
                for (long i = start; i <= end; i++) {
                    if(isInvalidId(String.valueOf(i))){
                        //System.out.println(i);
                        sum+=i;
                    }
                }
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        return String.valueOf(sum);
    }
    String partTwo() {
        long sum = 0;
        String Path = "C:\\Users\\Yassine\\IdeaProjects\\Advent of Code 2025\\src\\Day2.txt";
        try (Scanner scanner = new Scanner(new File(Path))) {
            scanner.useDelimiter(",");
            while (scanner.hasNext()) {
                String interval = scanner.next();
                long start = Long.parseLong(interval.substring(0, interval.indexOf("-")));
                long end = Long.parseLong(interval.substring(interval.indexOf("-") + 1));
                //System.out.println("From:" + start + " to:" + end);
                for (long i = start; i <= end; i++) {
                    if (!isRepeatedId(String.valueOf(i))) {// Change here
                        sum += i;
                    }
                }
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        return String.valueOf(sum);
    }

}

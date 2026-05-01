import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;

public class Day4 {
    public String Path="C:\\Users\\Yassine\\IdeaProjects\\Advent of Code 2025\\src\\Day4.txt";
    public int[] size=getArraySize(Path);
    void main() throws FileNotFoundException {
        partOne();
        partTwo();
    }
    void PrintLayout(char[][] grid) {
        for (int i = 0; i < grid.length; i++) {
            StringBuilder ch = new StringBuilder();
            for (int j = 0; j < grid[0].length; j++) {
                ch.append("[").append(grid[i][j]).append("]");
            }
            System.out.println(ch);
        }
    }
    int[] getArraySize(String Path){
        int width=0;
        int height=0;
        try (Scanner scanner = new Scanner(new File(Path))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if(line.length()>width){width=line.length();}
                height+=1;
            }
        }
        catch (Exception e){
            System.out.println(e);
        }
        return new int[] {width, height};
    }
    boolean isAcceptable(int i,int j){
        if(i<0 || j<0 || i>=size[0] ||j>=size[1]){return false;}
        return true;
    }
    int numberOfNeighbors(char[][] grid,int[] size,int i,int j){
        int sum=0;
        if(isAcceptable(i-1,j-1) && grid[i-1][j-1]=='@'){sum+=1;}
        if(isAcceptable(i,j-1) && grid[i][j-1]=='@'){sum+=1;}
        if(isAcceptable(i+1,j-1) && grid[i+1][j-1]=='@'){sum+=1;}
        if(isAcceptable(i-1,j) && grid[i-1][j]=='@'){sum+=1;}
        if(isAcceptable(i+1,j) && grid[i+1][j]=='@'){sum+=1;}
        if(isAcceptable(i-1,j+1) && grid[i-1][j+1]=='@'){sum+=1;}
        if(isAcceptable(i,j+1) && grid[i][j+1]=='@'){sum+=1;}
        if(isAcceptable(i+1,j+1) && grid[i+1][j+1]=='@'){sum+=1;}
        return sum;
    }
    void partOne() throws FileNotFoundException {
        char[][] grid = new char[size[1]][size[0]];
        try (Scanner scanner = new Scanner(new File(Path))) {
            int i=0;
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                for (int j = 0; j < line.length(); j++) {
                    grid[i][j]=line.charAt(j);
                }
                i+=1;
            }
            int num=0;
            //System.out.println(numberOfNeighbors(grid,size,0,0));
            for (i = 0; i < size[0]; i++) {
                for (int j = 0; j < size[1]; j++) {
                    if(grid[i][j]=='@' && numberOfNeighbors(grid,size,i,j)<4){
                        num+=1;
                    }
                }
            }
            System.out.println("Final tally:"+num);
        }
        catch (Exception e){
            System.out.println(e);
        }
    }
    void partTwo() throws FileNotFoundException {
        int count=0;
        char[][] grid = new char[size[1]][size[0]];
        try (Scanner scanner = new Scanner(new File(Path))) {
            int i=0;
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                for (int j = 0; j < line.length(); j++) {
                    grid[i][j]=line.charAt(j);
                }
                i+=1;
            }
            int num;
            List<int[]> listOfArrays = new ArrayList<>();
            do{
                num=0;
                for (i = 0; i < size[0]; i++) {
                    for (int j = 0; j < size[1]; j++) {
                        if(grid[i][j]=='@' && numberOfNeighbors(grid,size,i,j)<4){
                            num+=1;
                            listOfArrays.add(new int[]{i, j});
                        }
                    }
                }
                for (int[] elem:listOfArrays) {
                    grid[elem[0]][elem[1]]='X';
                }
                System.out.println("Rolls removed:"+num);
                count+=num;
            }while(num!=0);
            System.out.println(count);
        }
        catch (Exception e){
            System.out.println(e);
        }
    }
}

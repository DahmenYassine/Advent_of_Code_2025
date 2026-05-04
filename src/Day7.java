import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Day7 {
    String Path="C:\\Users\\Yassine\\IdeaProjects\\Advent of Code 2025\\src\\Day7.txt";
    char [][] grid;
    int height=0;
    int width=0;
    int cnt=0;
    List<int[]> beams=new ArrayList<>();
    void main(){
        partOne();
        //partTwo();
    }
    boolean isFinalRowBeamed(){
        for (int i = 0; i < width; i++) {
            if (grid[height-1][i]=='|'){
                return true;
            }
        }
        return false;
    }
    void printArray(){
        for (int i = 0; i < height; i++) {
            String ch="";
            for (int j = 0; j < width; j++) {

                ch+="["+grid[i][j]+"]";

            }
            System.out.println(ch);
        }
    }
    char [][] getGrid(String Path){
        try (Scanner scanner = new Scanner(new File(Path))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                width=Math.max(width,line.length());
                height+=1;
            }

        }catch (FileNotFoundException e){
            System.out.println(e);
        }
        //System.out.println("Width:"+width+",Height:"+height);
        char [][] grid=new char[height][width];
        int j=0;
        try (Scanner scanner = new Scanner(new File(Path))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                for (int i = 0; i < line.length(); i++) {
                    grid[j][i]=line.charAt(i);
                }
                j+=1;
            }
        }catch (FileNotFoundException e){
            System.out.println(e);
        }
        return grid;
    }
    void addBeam(int x,int y){
        if(x>=width || x<0 || y>=height){
            return;
        }
        System.out.println("adding beams in x:"+x+",y:"+y);
        printArray();
        grid[y][x]='|';
        beams.add(new int[]{y,x});
        if(y+1>=height){
            return;
        }
        if(grid[y+1][x]=='.'){
            addBeam(x,y+1);
        }
        else if (grid[y+1][x]=='^'){
            cnt+=1;
            addBeam(x+1,y+1);
            addBeam(x-1,y+1);
        }
    }
    void partOne(){
        grid=getGrid(Path);
        while(!isFinalRowBeamed()){
            printArray();
            addBeam(width/2,1);
        }
        printArray();
        System.out.println("res:"+cnt);
    }
    void partTwo(){

    }
}

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.stream.Stream;

public class Day6 {
    void main(){
        //long x=addRightToLeft(328,64,98,0);
        //partOne();
        partTwo();
    }
    int[] fillIntArray(String str){
    return Stream.of(str.split("\\s+"))
            .filter(obj -> !obj.isEmpty())
            .mapToInt(Integer::parseInt)
            .toArray();
    }
    char[] fillCharArray(String str){

        return str.replaceAll(" ", "").toCharArray();
    }
    void printArray(int[] arr){
        for (int j : arr) {
            System.out.print(j + ",");
        }
        System.out.print("\n");
    }
    void printArray(char[] arr){
        for (char j : arr) {
            System.out.print(j + ",");
        }
        System.out.print("\n");
    }
    long leftOperation(int a, int b, int c, int d, char op){
        //  328
        //   64
        //   98
        //    0
        String v1=String.valueOf(a);
        String v2=String.valueOf(b);
        String v3=String.valueOf(c);
        String v4=String.valueOf(d);
        int len=Math.max(Math.max(v1.length(),v2.length()),Math.max(v3.length(),v4.length()));
        v1=v1+" ".repeat(Math.max(0,(len-v1.length())));
        v2=v2+" ".repeat(Math.max(0,(len-v2.length())));
        v3=v3+" ".repeat(Math.max(0,(len-v3.length())));
        v4=v4+" ".repeat(Math.max(0,(len-v4.length())));
        //System.out.println(v1);
        //System.out.println(v2);
        //System.out.println(v3);
        //System.out.println(v4);
        long sum = 0;
        if(op=='*'){
            sum=1;
        }
        else if(op=='+'){
            sum=0;
        }
        for (int i = 0; i < len; i++) {
            StringBuilder ch= new StringBuilder();
            ch.append(v1.charAt(i));
            ch.append(v2.charAt(i));
            ch.append(v3.charAt(i));
            ch.append(v4.charAt(i));
            System.out.println(ch);
            int val=Integer.parseInt(ch.toString().replace(" ",""));
            if(op=='*'){
                sum*=val;
            }else if(op=='+'){
                sum+=val;
            }
        }
        System.out.println("Op res="+sum);
        return sum;
    }
    long rightOperation(int a, int b, int c, int d,char op){
        String v1=String.valueOf(a);
        String v2=String.valueOf(b);
        String v3=String.valueOf(c);
        String v4=String.valueOf(d);
        int len=Math.max(Math.max(v1.length(),v2.length()),Math.max(v3.length(),v4.length()));
        v1=" ".repeat(Math.max(0,(len-v1.length())))+v1;
        v2=" ".repeat(Math.max(0,(len-v2.length())))+v2;
        v3=" ".repeat(Math.max(0,(len-v3.length())))+v3;
        v4=" ".repeat(Math.max(0,(len-v4.length())))+v4;
        //System.out.println(v1);
        //System.out.println(v2);
        //System.out.println(v3);
        //System.out.println(v4);
        long sum=0;
        if(op=='*'){
            sum=1;
        }
        for (int i = 0; i < len; i++) {
            StringBuilder ch= new StringBuilder();
            ch.append(v1.charAt(i));
            ch.append(v2.charAt(i));
            ch.append(v3.charAt(i));
            ch.append(v4.charAt(i));
            System.out.println(ch);
            int val=Integer.parseInt(ch.toString().replace(" ",""));
            if(op=='*'){
                sum*=val;
            }
            else{
                sum+=val;
            }
        }
        System.out.println("Op res="+sum);
        return sum;
    }
    void partOne(){
        long sum=0;
        String Path="C:\\Users\\Yassine\\IdeaProjects\\Advent of Code 2025\\src\\Day6.txt";
        try (Scanner scanner = new Scanner(new File(Path))) {
            String l1 = scanner.nextLine();
            String l2 = scanner.nextLine();
            String l3 = scanner.nextLine();
            String l4 = scanner.nextLine();
            String l5 = scanner.nextLine();
            int[] first=fillIntArray(l1);
            int[] second=fillIntArray(l2);
            int[] third=fillIntArray(l3);
            int[] fourth=fillIntArray(l4);
            char[] operators=fillCharArray(l5);
            //printArray(first);
            //printArray(second);
            //printArray(third);
            //printArray(fourth);
            for (int i = 0; i < first.length; i++) {
                if(operators[i]=='+'){
                    sum+=(long)first[i]+(long)second[i]+(long)third[i]+(long)fourth[i];
                }
                else if(operators[i]=='*'){
                    sum+= (long) first[i] *(long)second[i]*(long)third[i]*(long)fourth[i];
                }
            }
            System.out.println(sum);

        }catch (FileNotFoundException e){
            System.out.println(e);
        }
    }
    void partTwo(){
        long sum=0;
        String Path="C:\\Users\\Yassine\\IdeaProjects\\Advent of Code 2025\\src\\Day6.txt";
        try (Scanner scanner = new Scanner(new File(Path))) {
            String l1 = scanner.nextLine();
            String l2 = scanner.nextLine();
            String l3 = scanner.nextLine();
            String l4 = scanner.nextLine();
            String l5 = scanner.nextLine();
            int[] first=fillIntArray(l1);
            int[] second=fillIntArray(l2);
            int[] third=fillIntArray(l3);
            int[] fourth=fillIntArray(l4);
            char[] operators=fillCharArray(l5);
            for (int i = 0; i < first.length; i++) {
                if(i%2==0){
                    System.out.println("Right:");
                    sum+=rightOperation(first[i],second[i],third[i],fourth[i],operators[i]);
                    System.out.println("----------");
                }
                else{
                    System.out.println("Left:");
                    sum+= leftOperation(first[i],second[i],third[i],fourth[i],operators[i]);
                    System.out.println("----------");
                }
            }
            System.out.println("Final res="+sum);
        }catch (FileNotFoundException e){
            System.out.println(e);
        }
    }
}

/*
import java.util.Scanner;
public class task6 {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int []num = {10,20,30,40,50};
        System.out.println("Enter Element to Search: ");
        int E = s.nextInt();
        for(int i = 0; i<num.length; i++){
            if(E==num[i]){
                System.out.println("Element is found at index " + i);
                break;
            } else {
                System.out.println("Not found");
                break;
            }
        }
        s.close();
    }
}
*/
public class task6 {
public static void main(String[] args){
int []arr = {45,67,69,90};
int search = 45;
for(int i=0 ;i<arr.length;i++){
    if(search ==arr[i]) {
    System.out.println("found atindex :" +i);
    break;
    }
    else {
   System.out.println("Not found");
   break;
    }
        
    }
}
}
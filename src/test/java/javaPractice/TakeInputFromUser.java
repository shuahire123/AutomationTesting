package javaPractice;

import java.util.Scanner;

public class TakeInputFromUser {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter how many names you want to store");
        int NumOfNames=sc.nextInt();
        //String name = sc.next();
        String names[]= new String[NumOfNames];
        int i=0;
        while(i<NumOfNames)
        { System.out.println("Enter next Name:");
            names[i]=sc.next();
            i++;
        }

        for(String name:names)
        {
            System.out.println(name);
        }
    }


}

package Array;

import java.net.SocketOption;
import java.util.Arrays;
import java.util.Scanner;


public class Main {
    public static void main(String[] args){
    arrays arr=new arrays();
    int []nembers={7,2,12,9,3,4,5};
    Arrays.sort(nembers);
    int []nembers2=new int[5];
    /*System.out.println(Arrays.toString(nembers));
    System.out.println(Arrays.toString(nembers2));

    for(int e:nembers)
        System.out.println(e);
    for(int i=0;i<nembers.length;i++){
                System.out.println("index["+i+"]"+nembers[i]);*/



arr.update(nembers,3,700);
arr.delet(nembers,2);
arr.trav(nembers);
int re=arr.Liner_serche(nembers,700);
if(re!=-1){System.out.println("Value found at index:"+re);}
else{System.out.println("Value Not found ");}
arr.binary_sherch(nembers,3,1,4);            }

    }


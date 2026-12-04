package Array;

public class arrays {

    public void trav(int[]a){

        for(int i=0;i<a.length;i++){
            System.out.println("index["+i+"]= "+a[i]);


        }}
    public void reverstrav(int[]q){

        for(int i=q.length-1; i>=0 ;i--){
            System.out.println("index["+i+"]"+q[i]);


        }


    }

   /*public void input(int[]j){
        System.out.println("Enter"+j.length+"element");
        Scanner input;
        input = new Scanner(System.in);
        ;
        for(int i=0;i<j.length;i++){
            j[i]= Scanner.nextInt();


        }


    }*/
public int[] update(int []a, int index, int nvalue){
    if(index <0 || index >a.length){
        System.out.println("Index not found");
    }
    else {
        a[index]=nvalue;
    }
    return a;


}
public int[] delet(int []a, int index){
        if(index <0 || index >a.length){
            System.out.println("Index not found");
        }
        else {
            a[index]=0;
        }
        return a;


    }
    public int[] shift_left_delet(int []a, int index){
        if(index <0 || index >a.length){
            System.out.println("Index not found");
        }
        else {
           for(int i=index;i<a.length;i++){
               a[i]=a[i+1];
            }

        }
        return a;


    }
public int Liner_serche(int a[] , int svalue){
    for(int i=0 ; i<a.length ;i++){
        if(svalue==a[i]){
            return i;
        }

    }


    return -1;
}
public int binary_sherch(int []a,int svalue,int findex,int lindex){
    while(findex<=lindex){
        int i = 2;
        int mid=(findex+lindex)/i;
        if (svalue==a[mid]){
            return mid;
        }
        if (svalue>a[mid]){
            findex=mid+1;
        }
        if (svalue<a[mid]){
            lindex=mid-1;
        }



    }



return -1;}







}

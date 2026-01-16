import java.util.HashSet;

public class Main {
    public static void main(String[] args) {


//        Here we declared array and initialized array
        int arr[]={10,30,22,34,30,40};

//        Declared temp variable for checking duplicate element
        int temp=-1;

//        Using collection finding element from the list
        HashSet<Integer> hashSet=new HashSet<>();

//        logic to find out the first duplicate element from the array

        
        for (int i=arr.length-1;i>=0;i--){
            if(hashSet.contains(arr[i])){
                temp=i;
            }else {
                hashSet.add(arr[i]);
            }
        }
        if(temp!=-1){
            System.out.println("First Douplicate Element is :"+arr[temp]);
        }else {
            System.out.println("There is no any duplicate element ");
        }


    }
}
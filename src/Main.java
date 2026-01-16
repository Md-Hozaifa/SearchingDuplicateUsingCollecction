import java.util.HashSet;

public class Main {
    public static void main(String[] args) {

//        This program is to find out the first duplicate element from the list


//        Approach -1

        `/*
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
*/



//        Approach-2


        int arr[]={20,30,10,40,20};
        int temp=0;

        for(int i=0;i<arr.length-1;i++){
            for (int j=i+1;j< arr.length;j++){

                if(arr[i]==arr[j]){
                    System.out.println("First Duplicate Element is:"+arr[i]);
                    temp+=1;
                    break;
                }
            }
            if(temp>0){
                break;
            }
        }

    }
}
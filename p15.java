import java.util.Scanner;
class Demo{
  public static void main(String[]args){
   Scanner sc = new Scanner(System.in);
    int [] arr={10,20,5,7};
    int key = sc.nextInt();
    boolean found = false;
for(int i=0;i<arr.length;i++){
    if(arr[i] == key){
        found = true;
        break;
    }
}
if(found)
    System.out.println("Found");
else
    System.out.println("Not Found");
 }
}
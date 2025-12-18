class Demo{
   public static void main(String[]args){
     int num=5678;
     int temp=num;
      int last=num%10;
  while(num>=10){
     num=num/10;
   }
  int first=num;

System.out.println("first"+first);
 System.out.println("last"+last);
  }
}
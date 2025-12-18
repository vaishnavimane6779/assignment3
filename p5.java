class Demo{
  public static void main(String[]args){
  
    int num=123;
      int n=num;
    boolean isfound=false;
   while(n>0){
     int rem=n%10;
    if(rem==0){
      isfound=true;
       break;
}
n=n/10;
    
    }
if(isfound){
    System.out.println("number is duck");
   }else{
     System.out.println("number is not duck");
      }
  }
}
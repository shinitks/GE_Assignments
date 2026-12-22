import  java.util.Scanner;
 class q1{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n");
        int n= sc.nextInt();
        int headCount=0;
        int tailCount=0;
        for(int i=0;i<n;i++){
            double rnum=Math.random();
            if(rnum<0.5){
                headCount++;
            }else{
                tailCount++;
            }
        }
        System.out.println("Heads: "+(headCount*100.0)/n+"%");
        System.out.println("Tailss: "+(tailCount*100.0)/n+"%");


    }
}
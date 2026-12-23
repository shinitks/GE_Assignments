
class calculator{
    int add(int a ,int b){
        return a+b;
    }
     int add(int a ,int b,int c){
        return a+b+c;
    }
    double add(double a,double b){
        return a+b;
    }
    float add(float a,float b){
        return a+b;
    }
     
     int sub(int a ,int b){
        int ans=a-b;
        if(ans<0){
            return 0;
        }
        return ans;
    }
    int sub(int a ,int b,int c){
        int ans=a-b-c;
        if(ans<0){
            return 0;
        }
        return ans;
    }
    double sub(double a ,double b){
        double ans=a-b;
        if(ans<0){
            return 0;
        }
        return ans;
    }
}



public class Overloading {

    public static void main(String[] args) {
calculator calc=new calculator();
// System.err.println(calc.add(1, 2));
// System.err.println(calc.add(1, 2,3));
// System.err.println(calc.add(1, 2.0));

System.err.println(calc.sub(1, 2));
System.err.println(calc.sub(1, 2,3));
System.err.println(calc.sub(4, 2,1));

System.err.println(calc.sub(1, 2.0));

    }
}

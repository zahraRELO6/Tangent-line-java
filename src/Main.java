public class Main {

    public static double function(double x){
        return Math.pow(x , 2);
    }

    public static double derivative(double x){
        return 2*x ;
    }

    public static void main(String[] args){

        System.out.println("x\tf(x)\tf'(x)\tTangent Line Equation");
        System.out.println("---------------------------------------------");

        for (int x = -6 ; x <= 6 ; x++){
            double y = function(x);
            double m = derivative(x);

            System.out.println(
                    x + "\t" + y + "\t" + m +
                            "\ty - " + y + " = " + m + "(x - " + x + ")"
            );
        }

    }
}
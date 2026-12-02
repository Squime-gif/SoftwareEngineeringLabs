public class PolynomeSecondDegre {
    private double a;
    private double b;
    private double c;

    public PolynomeSecondDegre(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }
    public double[] computeRoots(){
        double delta= b*b-4*a*c;
        if(delta>0){
            double x1=(-b-Math.sqrt(delta))/(2*a);
            double x2=(-b+Math.sqrt(delta))/(2*a);
            return new double[] {x1,x2};

        }
        else if(delta==0){
            double x=-b/(2*a);
            return new double[] {x};

        }
        else {
            return new double[]{};

        }
    }



}

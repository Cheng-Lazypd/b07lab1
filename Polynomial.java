class Polynomial {
    private double [] coefficients;

    public Polynomial(){
        coefficients= new double [] {0};
    }

    public Polynomial(double [] coefficients){
        if (coefficients.length==0){
            this.coefficients= new double [] {0};
        }
        else {
            this.coefficients= new double[coefficients.length];
            for (int i =0; i<coefficients.length; i++){
                this.coefficients[i]=coefficients[i];
            }
        }
    }
    public Polynomial add(Polynomial second){
	int length=Math.max(second.coefficients.length, this.coefficients.length);
	double [] result=new double[length];
	for (int i=0; i<second.coefficients.length; i++){
	    result[i]+=second.coefficients[i];
	}
	for (int i=0; i<this.coefficients.length; i++){
	    result[i]+=this.coefficients[i];
	}
	return new Polynomial(result);
    }
    public double evaluate(double x){
	double result=0;
	for (int i=0; i<coefficients.length; i++){
	    result+=coefficients[i]*Math.pow(x,i);
	}
	return result;
    }
    public boolean hasRoot(double root){
	if (evaluate(root)==0){
	    return true;
	}
	return false;
    }
}
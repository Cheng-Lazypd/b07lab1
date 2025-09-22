import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

class Polynomial {
    private double [] coefficients;
    private int [] exponents;

    public Polynomial() {
        coefficients = new double[0];
        exponents = new int[0];
    }

    public Polynomial(double [] coefficients, int [] exponents){
        if (coefficients.length==0){
            this.coefficients = new double[0];
            this.exponents = new int[0];
        }
        else if (coefficients.length!=exponents.length){
            this.coefficients = new double[0];
            this.exponents = new int[0];
        }
        else {
            this.coefficients= new double[coefficients.length];
            for (int i =0; i<coefficients.length; i++){
                this.coefficients[i]=coefficients[i];
            }
            this.exponents = new int[exponents.length];
            for (int i =0; i<exponents.length; i++){
                this.exponents[i]=exponents[i];
            }
        }
    }
    public Polynomial add(Polynomial second){
        if (this.exponents.length==0){
            return new Polynomial(second.coefficients, second.exponents);
        }
        else if (second.exponents.length==0){
            return new Polynomial(this.coefficients, this.exponents);
        }
        else{
	        int max_exp=Math.max(this.exponents[this.exponents.length-1],second.exponents[second.exponents.length-1]);
            double [] ans_coe= new double [max_exp+1];
            int j=0, k=0;
            int length=0;
            for (int i=0; i<=max_exp; i++) {
                if (j < this.exponents.length && this.exponents[j] == i) {
                    ans_coe[i] += this.coefficients[j];
                    j++;
                }
                if (k < second.exponents.length && second.exponents[k] == i) {
                    ans_coe[i] += second.coefficients[k];
                    k++;
                }
                if (ans_coe[i] != 0) {
                    length++;
                }
            }
            double [] final_coe=new double [length];
            int [] final_exp=new int [length];
            int n=0;
            for (int i=0; i<=max_exp; i++) {
                if (ans_coe[i] !=0) {
                    final_coe[n] = ans_coe[i];
                    final_exp[n] = i;
                    n++;
                }
            }
            return new Polynomial(final_coe,final_exp);
        }
    }
    public double evaluate(double x){
	    double result=0;
	    for (int i=0; i<coefficients.length; i++){
	        result+=coefficients[i]*Math.pow(x,exponents[i]);
	    }
	    return result;
    }
    public boolean hasRoot(double root){
	    if (evaluate(root)==0){
	        return true;
	    }
	    return false;
    }
    public Polynomial multiply(Polynomial second){
	    if (this.exponents.length==0){
            return new Polynomial();
        }
        else if (second.exponents.length==0){
            return new Polynomial();
        }
        else{
            Polynomial result=new Polynomial();
            double [] part_coe=new double [second.coefficients.length];
            int [] part_exp=new int [second.exponents.length];
            for (int i=0; i<this.exponents.length; i++){
                for (int j=0; j<second.exponents.length; j++){
                    part_coe[j]=second.coefficients[j]*this.coefficients[i];
                    part_exp[j]=second.exponents[j]+this.exponents[i];
                }
                result=result.add(new Polynomial(part_coe,part_exp));
            }
            return result;
        }
    }
    public Polynomial(File file) throws IOException {
        Scanner sc = new Scanner(file);
        String line = sc.nextLine();
        sc.close();
        line=line.replace("-","+-");
        String [] parts=line.split("\\+");
        double [] final_coe=new double [parts.length];
        int [] final_exp=new int [parts.length];
        int j=0;
        for(int i=0; i<parts.length; i++){
            if (parts[i].isEmpty()){
                continue;
            }
            j=parts[i].indexOf('x');
            if (j==-1){
                final_coe[i]=Double.parseDouble(parts[i]);
                final_exp[i]=0;
            }
            else if (j==parts[i].length()-1){
                final_coe[i]=Double.parseDouble(parts[i].substring(0,j));
                final_exp[i]=1;
            }
            else{
                final_coe[i]=Double.parseDouble(parts[i].substring(0,j));
                final_exp[i]=Integer.parseInt(parts[i].substring(j+1,parts[i].length()));
            }
        }
        this.coefficients = final_coe;
        this.exponents = final_exp;
    }
    public void saveToFile(String filename) throws IOException{
        String content="";
        for (int i=0; i<coefficients.length; i++){
            if (exponents[i]==0){
                content=content+Double.toString(coefficients[i]);
            }
            else if (exponents[i]==1){
                content=content+"+"+Double.toString(coefficients[i])+"x";
            }
            else{
                content=content+"+"+Double.toString(coefficients[i])+"x"+Integer.toString(exponents[i]);
            }
        }
        if (content.startsWith("+")){
            content=content.substring(1,content.length());
        }
        content=content.replace("+-","-");
        FileWriter writer = new FileWriter(filename);
        writer.write(content);
        writer.close();
    }
}
import java.io.File;
import java.io.IOException;

public class Driver {
	public static void main(String [] args) throws IOException{
		Polynomial p = new Polynomial();
		System.out.println(p.evaluate(3));
		double [] c1 = {6,5};
        int [] d1= {0,3};
		Polynomial p1 = new Polynomial(c1,d1);
		double [] c2 = {-2,-9};
        int [] d2= {1,4};
		Polynomial p2 = new Polynomial(c2,d2);
		Polynomial s = p1.add(p2);
		System.out.println("s(0.1) = " + s.evaluate(0.1));
		if(s.hasRoot(1))
			System.out.println("1 is a root of s");
		else
			System.out.println("1 is not a root of s");
        Polynomial t = p1.multiply(p2);
        System.out.println("t(1) = " + t.evaluate(1));
        Polynomial p3 = new Polynomial(new File("poly1.txt"));
        System.out.println("p3(2)=" + p3.evaluate(2));
        t.saveToFile("poly2.txt");
	}
}

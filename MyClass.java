package projectdavid;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

///// File reader number program
public class MyClass {

    public static void main(String[] args) throws FileNotFoundException {
    	String fileName = "C:\\Users\\david\\OneDrive\\Documents\\facialRecognition.txt";
    	File file = new File(fileName);
    	Scanner input = new Scanner(file);
    	
    	String [] names = new String[5];
    	double [][] measures = new double[5][6];
    	double[][] ratios = new double[5][15];
    	
    	int index = 0;
    	while (input.hasNext()) {
    		names[index] = input.next();
    		
    		for (int i = 0; i < 6; i++) {
    			measures[index][i] = input.nextDouble();
    		}
    		int r = 0;
    		for (int i = 0; i < 6; i++) {
    			for (int j = i + 1; j < 6; j++) {
    				ratios[index][r] = measures[index][i] / measures[index][j];
    				r++;
    			}
    		}
    		index++;
    	}
    	input.close();
    	
    	Scanner console = new Scanner(System.in);
    	double[] mystery = new double[6];
    	System.out.println("Enter measurements A B C D E F: ");
    	for (int i = 0; i < 6; i++) {
    		mystery[i] = console.nextDouble();
    	}
    	double[] mysteryRatios = new double[15];
    	int r = 0;
    	for (int i = 0; i < 6; i++) {
    		for (int j = i + 1; j < 6; j++) {
    			mysteryRatios[r] = mystery[i] / mystery[j];
    			r++;
    		}
    	}
    	double smallest = Double.MAX_VALUE;
    	String bestMatch = "";
    	
    	for (int i = 0; i < 5; i++) {
    		double sum = 0;
    		for (int j = 0; j<15; j++) {
    			double diff = (mysteryRatios[j] - ratios[i][j]) / ratios[i][j];
    			sum += diff * diff;
    		}
    		System.out.println("Comparing with " + names[i] + ": " + sum);
    		if (sum < smallest) {
    			smallest = sum;
    			bestMatch = names[i];
    		}
    	}
    	System.out.println("Best match: " + bestMatch);
    }
}

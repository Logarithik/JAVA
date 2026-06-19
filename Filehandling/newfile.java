package Filehandling;
import java.io.FileWriter;
import java.io.IOException;
public class newfile {
	

	
	    public static void main(String[] args) {
	        try {
	            FileWriter fw = new FileWriter("sample.txt");

	            fw.write("Hello World!\n");
	            fw.write("Welcome to File Handling in Java.");

	            fw.close();

	            System.out.println("Data written successfully.");
	        } catch (IOException e) {
	            System.out.println("Error occurred.");
	            e.printStackTrace();
	        }
	    }
	}
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class CheckedUncheckedException {

	public static void main(String[] args) {
		
		try {
			FileReader file = new FileReader("test.txt");
			BufferedReader br = new BufferedReader(file);

		} catch (FileNotFoundException e) {
			System.out.println("FileNotFoundException Printed : [Checked Exception]"+e);
		}
		finally {
			System.out.println("Always Executable Block : ");
		}
		try {
			int a[] = {1,2,3,4,5};
			System.out.println(a[7]);
		}catch(Exception e) {
			System.out.println("ArrayIndexOutOfBound Printed : [Unchecked Exception]"+e);
			
		}
		finally {
			System.out.println("Always Executable Block : ");
		}

	}

}

/**
 * // Checked Exception Example
try {
    FileReader file = new FileReader("test.txt");
    BufferedReader fileInput = new BufferedReader(file);
} catch (IOException e) {
    e.printStackTrace();
}

// Unchecked Exception Example
int[] arr = new int[5];
System.out.println(arr[10]); // This will throw ArrayIndexOutOfBoundsException

 * 
 * 
 * 
 * **/
 
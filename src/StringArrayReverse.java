
public class StringArrayReverse {

	public static void main(String[] args) {
		String s = "This is a pen";
		String word[] = s.split(" ");
		for(int i=0;i<word.length-1;i++) {
			System.out.print(word[word.length-1-i]);
			System.out.print(" ");
		}System.out.print(word[0]);
		
		
	}

}

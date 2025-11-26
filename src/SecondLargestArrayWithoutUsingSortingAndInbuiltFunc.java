class A{
	
	//using inbuilt method
	public static  int SecondLargestSort(int[] a){
		int temp=0;
		for(int i =0;i<a.length;i++) {
			for(int j = 0;j<a.length -i-1;j++) {
				if(a[j]>a[j+1]) {
					temp = a[j];
					a[j] = a[j+1];
					a[j+1] = temp;
				}
			}
			System.out.print("array : a["+i+"] "+a[a.length-i-1]+ " | ");
		}
		System.out.println();
		return a[a.length-2];
	}
	
}
public class SecondLargestArrayWithoutUsingSortingAndInbuiltFunc extends A{
	public static void main(String[] args) {		
		int a[] = {1,25,3,5,22,6,3};
		System.out.println("Actual Array :");
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i]);
		}
		System.out.println("Array Without inbuilt Methods ");
		int secondlargest = SecondLargest(a);
		System.out.println("Second Largest"+secondlargest);
		
		
		System.out.println("Sort Array using inbuild Methods and sort methods");
		int slo = SecondLargestSort(a);
		System.out.println("Second Largest"+slo);

	}
	public static int SecondLargest(int a[]) {
		int fl = -1,sl=-1,tl=1;
		for(int i=0;i<a.length;i++) {
			if(a[i]>fl) 
				fl = a[i];                      // find largest element from an array
			else if(a[i]>sl && a[i] != fl)
				sl = a[i];						// find second largest element from an array
			else if(a[i]>tl && a[i] != fl && a[i] !=sl)
				tl = a[i];                      // find third largest element from an array
		}
		return tl;
	}
}

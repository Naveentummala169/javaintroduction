
public class CoreJavaBrushUp1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int myNum = 5;
		String website = "javaTpoint";
	    char letter = 'r';
	    double dec = 5.89;
	    boolean myValue = true;
	    System.out.println(myNum);
//	    System.out.println(myNum+"is the value stored in the myNum varaible ");
//	    System.out.println(website);
//	    System.out.println(dec);
//	    System.out.println(letter);
//	    System.out.println(myValue);
//	    
	    
	    //Arrays
	    int [] arr = new int[5];
	    arr[0] = 2;
	    arr[1] = 3;
	    arr[2] = 4;
	    arr[3] = 5;
	    arr[4] = 6;
	    System.out.println(arr[0]);

	    int [] arr2 = {2,3,4,5,6,7,8,9,};
	    System.out.println(arr2[0]);
	    
	    // for loop using inteers arr.lenth=5
	    
//	    for(int i=0;i<arr.length;i++) {
//	    	System.out.println(arr[i]);
//	    }
	    
	    for(int i=0;i<arr2.length;i++) {
	    	System.out.println(arr2[i]);
	    }
	    // for loop using strings
	    String [] name =  {"Naveen","kumar","java","selenium"};
	    
	    for(int i=0;i<name.length;i++) {
	    	System.out.println(name[i]);
	    }
	    
	    // Enhanced for loop
	    
	    for(String s:name)
	    {
	    	System.out.println(s);

	    }
	}
}
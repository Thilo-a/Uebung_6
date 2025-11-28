package h3;

public class H3_main {

	public static void main(String[] args) {
		
		int a[] = {1,1,1};
		int b[] = {1,2,3};
		int c[] = {1,3,2};
		int d[] = {1,2};
		int e[] = {1,2,3};
		
		System.out.println(compareArraysVal(b,a));

	}
	
	public static boolean compareArraysVal(int []a , int []b) {
		if(a.length != b.length) {
			return false;
		}
		
		boolean[] tempA; 
		tempA = new boolean[a.length];
		
		boolean[] benutzt; 
		benutzt = new boolean[a.length];
		
		for(int i = 0; i < a.length; i++) {
			for(int z = 0; z < b.length; z++) {
				if(a[i] == b[z] && !benutzt[z]) {
					tempA[z] = true; 
					benutzt[z] = true; 
					break;
				}
				
			}
		}
		for(int x=0; x < tempA.length; x++) {
			if(tempA[x] != true) {
				return false;
			}
		}
		return true;
		
	}

}

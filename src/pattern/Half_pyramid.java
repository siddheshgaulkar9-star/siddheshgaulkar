package pattern;

public class Half_pyramid {

	public static void main(String[] args) {
		int c=6;
		for (int r=1;r<=c;r++) {
			for(int s=1;s<=r;s++) {
				System.out.print(" *");
				
			}
			int spaces = 2*(c-1);
			for (int j =1;j<=spaces ;j++){
				System.out.print(" ");
				
			}
			for(int j=1;j<=r;j++) {
				System.out.print("*");
			}
				System.out.println(" ");
			}
		for(int t=4;t>=1;t--) {
			for(int y=1;y<=t;y++) {
				System.out.print(" *");
				
			}
			int spaces = 2*(c-1);
			for (int j=1;j<=t;j++) {
				System.out.print(" ");
				
			}for (int j=1;j<=t;j++) {
				System.out.print("*");
			}
					System.out.println();
		}
		
			}
	}



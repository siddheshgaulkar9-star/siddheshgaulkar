package continuue;

public class while_loop {

	public static void main(String[] args) {
		// from 110 to 90
		// skips the number 100 and 105
		int b = 111;
		while (b>=91) {
			b--;
			if (b==100) {
				continue ;
			}
			if (b==105) {
				continue;
			}
			
		
		System.out.println(b);
	}

}
}

package jumping_statement;

public class Break_keyword {

	public static void main(String[] args) {
		for (int a = 1; a <= 10; a++) {
			System.out.println(a);
			if (a == 7) {
				break;
			}
		}
		System.out.println("----------while---------");
		int b = 1;
		while (b <= 10) {

			System.out.println(b);

		}
		b++;
	}

}

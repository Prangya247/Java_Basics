package basic_100_Java_Programs;

public class Stars1 {

	public static void main(String[] args) {
		int row, numberOfStars;
		for (row = 1; row <= 10; row++) {
			for (numberOfStars = 1; numberOfStars <= row; numberOfStars++) {
				System.out.print("*");
			}
			System.out.println(); // Go to next line
		} // TODO Auto-generated method stub

	}

}

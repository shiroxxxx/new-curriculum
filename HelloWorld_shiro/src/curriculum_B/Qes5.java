package curriculum_B;

public class Qes5 {
	
	public static void main(String[] args) {
		
		for (int j = 1; j <= 9; j++) {
			
			for (int i = 1; i <= 20; i++) {
				int result = i * j;
				
				System.out.print(String.format("%03d", i) + " * " + String.format("%03d", j) + " = " + String.format("%03d", result));
				
				if(i <= 19) {
					System.out.print("||");
				}
		}
		System.out.print("\n");
	}
}
}

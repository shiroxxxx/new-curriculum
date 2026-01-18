package curriculum_new_1_18;

import java.util.Random;

public class Curriculum_New_1_18 {

	// Q1：文字列と整数を受け取り「Hello JavaSE 11」と出力
	public static void printMessage(String str, int num) {
		System.out.println(str + " " + num);
	}

	// Q2：整数2つを受け取り、乗算して出力
	public static void calc(int a, int b) {
		System.out.println(a * b);
	}

	// Q3：整数配列を受け取り、順番に出力
	public static void printArray(int[] array) {
		for (int value : array) {
			System.out.println(value);
		}
	}

	// Q4：Q2のオーバーロード（小数2つを受け取り和算）
	public static void calc(double a, double b) {
		System.out.println(a + b);
	}

	// Q5：引数回数分、1〜100の乱数を配列に格納し出力、配列を返す
	public static int[] createRandomArray(int count) {
		Random rand = new Random();
		int[] array = new int[count];

		for (int i = 0; i < count; i++) {
			array[i] = rand.nextInt(100) + 1; // 1〜100（0は含まれない）
			System.out.println(array[i]);
		}
		return array;
	}

	// Q6：配列を受け取り平均値を出力し、平均値を返す
	public static double calcAverage(int[] array) {
		double sum = 0;
		for (int value : array) {
			sum += value;
		}
		double average = sum / array.length;
		System.out.println(average);
		return average;
	}

	// Q7：平均値が50以上ならtrue、それ以外はfalseを出力
	public static boolean isOverFifty(double average) {
		boolean result = average >= 50;
		System.out.println(result);
		return result;
	}

	public static void main(String[] args) {
		// Q1
		printMessage("Hello JavaSE", 11);

		// Q2
		calc(3, 5);

		// Q3
		int[] sampleArray = {1, 2, 3, 4, 5};
		printArray(sampleArray);

		// Q4
		calc(2.5, 3.5);

		// Q5
		int[] randomArray = createRandomArray(5);

		// Q6
		double average = calcAverage(randomArray);

		// Q7
		isOverFifty(average);
	}
}

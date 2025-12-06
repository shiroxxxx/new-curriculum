package curriculum_B;

import java.util.Scanner;

public class Qes7 {
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int n;
		
		//生徒の人数を入力
		do {
			System.out.println("生徒の人数を入力してください (２以上) : ");
			n = scanner.nextInt();
		} while(n < 2);
		
		//各教科の点数に入れれるようにする
		double totalEnglish = 0;
		double totalMath = 0;
		double totalScience = 0;
		double totalSocial = 0;
		
		//各生徒の平均点を格納
		double[] studentAverages = new double[n];
		
		//成績入力
		for (int i = 0; i < n; i++) {
            System.out.printf("%d人目の『英語』の点数を入力してください :", i + 1);
            double english = scanner.nextDouble();
            System.out.printf("%d人目の『数学』の点数を入力してください :", i + 1);
            double math = scanner.nextDouble();
            System.out.printf("%d人目の『理科』の点数を入力してください :", i + 1);
            double science = scanner.nextDouble();
            System.out.printf("%d人目の『社会』の点数を入力してください :", i + 1);
            double social = scanner.nextDouble();
            System.out.print("\n");
            
        // 各教科の合計を加算
        totalEnglish += english;
        totalMath += math;
        totalScience += science;
        totalSocial += social;
        
        // 生徒の平均を計算
        studentAverages[i] = (english + math + science + social) / 4.0;
		}
		
		System.out.print("\n");
		
		 // 各生徒の平均点を出力
        for (int i = 0; i < n; i++) {
            System.out.printf("%d人目の平均点は%.2f点です。\n", i + 1, studentAverages[i]);
        }
        
        System.out.println();

        // 各教科の平均点を計算・出力
        double avgEnglish = totalEnglish / n;
        double avgMath = totalMath / n;
        double avgScience = totalScience / n;
        double avgSocial = totalSocial / n;

        System.out.printf("英語の平均点は%.2f点です。\n", avgEnglish);
        System.out.printf("数学の平均点は%.2f点です。\n", avgMath);
        System.out.printf("理科の平均点は%.2f点です。\n", avgScience);
        System.out.printf("社会の平均点は%.2f点です。\n", avgSocial);

        // 全体の平均点（全科目すべての平均）
        double totalAverage = (avgEnglish + avgMath + avgScience + avgSocial) / 4.0;
        System.out.printf("全体の平均点は%.2f点です。\n", totalAverage);

        scanner.close();
	}
}


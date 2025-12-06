package curriculum_B;

import java.util.Random;
import java.util.Scanner;

public class Qes6 {
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		// 入力処理を行う
		String text = scanner.nextLine();
		
		// 入力した内容が"、"で区切られるようにする
		String[] kaden = text.split("、");

		// 1~11までランダムで数値を出力する
		Random r = new Random();
		int zaiko = r.nextInt(12);
		for (String score : kaden) {

		// 入力して指定された内容の家電とランダムで出した数字を出力
			switch (score) {
			case "パソコン":
			case "冷蔵庫":
			case "扇風機":
			case "洗濯機":
			case "加湿器":
				System.out.println(score + "の残り台数は" + zaiko + "台です");
				break;
				
		// テレビとディスプレイのみ最大個数の11個からランダムで出た数字から引いた数を出力
			case "テレビ":
			case "ディスプレイ":
				System.out.println(score + "の残り台数は" + (11 - zaiko) + "台です");
				break;
				
		// 上記の指定された家電以外を入力した場合のみ出力
			default:
				System.out.println("「 " + score + " 」は指定の商品ではありません");
				break;
			}
		}
		scanner.close();
	}
}

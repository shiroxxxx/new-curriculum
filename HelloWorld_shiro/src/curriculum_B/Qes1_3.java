package curriculum_B;

import java.util.Random;
import java.util.Scanner;

public class Qes1_3 {

      public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            // 入力処理を行う
            String text;

            // 名前入力の条件ループ
            while (true) {
                System.out.println("名前を入力してください");
                text = scanner.nextLine().trim();

                // 空白、未入力時最初のループに戻る
                if (text.isEmpty()) {
                    continue;
                }

                // 入力内容が11文字以上の場合最初のループに戻る
                if (text.length() >= 10) {
                    System.out.println("名前を10文字以内にしてください");
                    continue;
                }

                // 入力内容で半角英数字以外を検知した場合最初のループに戻る
                if (!text.matches("[a-zA-Z0-9]*")) {
                    System.out.println("半角英数字のみで名前を入力してください");
                    continue;
                }

                break;
            }

            // 条件と一致した場合、名前が確定
            System.out.println("ユーザー名「" + text + "」を登録しました");

            Random r = new Random();
            int jibun;
            int aite;
            int count = 0;
            String hand[]= {"グー","チョキ","パー"};

            while (true) {
                count++;
             jibun = r.nextInt(3); // 0以上3未満の乱数を生成
             aite = r.nextInt(3); // 0以上3未満の乱数を生成

             System.out.println(text + "の手は" + hand[jibun]);
             System.out.println("相手の手は" + hand[aite]);

             if (jibun == 1 && aite == 0) {
                 System.out.println("俺の勝ち！");
                 System.out.println("負けは次につながるチャンスです！");
                 System.out.println("ネバーギブアップ！");
             }else if (jibun == 2 && aite == 1) {
                 System.out.println("俺の勝ち！");
                 System.out.println("たかがじゃんけん、そう思っていないですか？");
                 System.out.println("それやったら次も、俺が勝ちますよ");
             }else if (jibun == 0 && aite == 2) {
                 System.out.println("俺の勝ち！");
                 System.out.println("なんで負けたか、明日まで考えといてください。");
                 System.out.println("そしたら何かが見えてくるはずです");
             }else if (jibun == aite) {
                 System.out.println("DRAW あいこ もう一回しましょう！");
             }else {
                 System.out.println("やるやん。");
                 System.out.println("次は俺にリベンジさせて");
                 System.out.println("勝つまでにかかった合計回数は" + count + "回です");
                 break;
             }
            }

            scanner.close();
        }
}

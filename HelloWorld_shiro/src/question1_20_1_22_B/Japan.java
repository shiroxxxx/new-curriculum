//処理用

package question1_20_1_22_B;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Japan {

    // フィールド変数
    private String country;
    private String food;
    private String category;

    // コンストラクタ（this使用）
    public Japan(String country, String food, String category) {
        this.country = country;
        this.food = food;
        this.category = category;
    }

    // 出力メソッド
    public void printMessage() {

        System.out.println("こんにちは！ここは" + this.country + "です！");
        System.out.println("この" + this.food + "はうまい");
        System.out.println(this.food + "は" + this.category + "です");

        // 現在日時取得
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");

        System.out.println("今の現在日時は" +
                now.format(formatter) + "です");
    }
}
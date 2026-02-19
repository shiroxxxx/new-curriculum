package question1_19;

public class Dog {

    // Q1：フィールドに動物の名前の変数を定義
    String name;

    // Q2：フィールドに動物の数の変数を定義
    int count;

    // Q3：「犬」を代入するコンストラクタ
    public Dog() {
        this.name = "犬";
    }

    // Q4：動物の数を引数で受け取るコンストラクタ
    public Dog(int count) {
        this.count = count;
    }
}
/*
 	
 	下記がコンソールに出力されるように作成してください
 	※thisとsetterとgetterとフィールドを使ってください
 	
  	動物名：ライオン
	体長：2.1m
	速度：80km/h
 	
 */

//実行用

package question_1_23_A;

import question_1_23_B.Animal;

public class Theme2 {

    public static void main(String[] args) {

        Animal animal = new Animal();

        // setterを使って値をセット
        animal.setName("ライオン");
        animal.setLength(2.1);
        animal.setSpeed(80);

        // getterを使って出力
        System.out.println("動物名：" + animal.getName());
        System.out.println("体長：" + animal.getLength() + "m");
        System.out.println("速度：" + animal.getSpeed() + "km/h");
    }
}
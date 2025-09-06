package curriculum;

public class Qes1_13 {

	public static void main(String[] args) {
		
		// 問一
		
		byte byte1;
		short short1;
		int int1;
		long long1;
		float float1;
		double double1;
		char char1;
		String String1;
		boolean boolean1;
		
		// 問二
		
		byte1 = 0;
		short1 = 0;
		int1 = 0;
		long1 = 0L;
		float1 = 0.0f;
		double1  = 0.0d;
		char1 = '\u0000';
		String1 = null;
		boolean1 = false;
		
		// 問三
		
		byte1 = 10;
		short1 = 100;
		int1 = 1000;
		long1 = 10000L;
		float1 = 9.5f;
		double1  = 10.5d;
		char1 = 'a';
		String1 = "ハロー";
		boolean1 = true;
		
		// 問四
		
		System.out.println(byte1+short1+int1+long1);
		System.out.println(byte1+byte1);
		System.out.println(char1+" "+String1+" "+boolean1);
		System.out.println(Math.round(byte1+short1+int1+long1+float1+double1));
		System.out.println(byte1*short1*int1*long1);
		System.out.println(double1/short1);
		System.out.println(byte1-short1);
		
		// 問五
		
		int num = 20;				
		int num1 = 23;				
		System.out.println("ハローJAVA"+(num+num1));				
		
		// 問六
		
		String name = "山田太郎";
		int age = 18;
		double height = 170.5;
		double weight = 62.2;
		String favorite ="寿司";
		
		System.out.println("始めまして"+ name +"です");
		System.out.println("年齢は"+ age +"歳です");
		System.out.println("身長は"+ height +"cmです");
		System.out.println("体重は"+ weight +"kgです");
		System.out.println("好きな食べ物は"+ favorite +"です");
		
		// 問七
		
		double height2 = 1.705;
		double bmi = weight / ( height2 * height2 );
		System.out.println("BMIは"+ bmi +"です");
		
		//問八
		
		name = "鈴木一郎";
		age = 24;
		height = 168.5;
		weight = 64.2;
		favorite ="オムライス";
		bmi = weight / ( ( height/100 ) * ( height/100 ) );
		double bmi2 ;
		bmi2 = (double)Math.round(bmi * 10)/10;
		
		System.out.println("始めまして"+ name +"です");
		System.out.println("年齢は"+ age +"歳です");
		System.out.println("身長は"+ height +"cmです");
		System.out.println("体重は"+ weight +"kgです");
		System.out.println("好きな食べ物は"+ favorite +"です");
		System.out.println("BMIは"+ bmi2 +"です");
		
		//問九
		
		age += age;
		height += height;
		weight += weight;
		bmi = weight / ( ( height/100 ) * ( height/100 ) );
		bmi2 = (double)Math.round(bmi * 100)/100;
		
		System.out.println("始めまして"+ name +"です");
		System.out.println("年齢は"+ age +"歳です");
		System.out.println("身長は"+ height +"cmです");
		System.out.println("体重は"+ weight +"kgです");
		System.out.println("好きな食べ物は"+ favorite +"です");
		System.out.println("BMIは"+ bmi2 +"です");
		
		//問十
		
		age = 24;
		System.out.println(25 <= age);
		
		//問十一
		
		height = 168.5;
		weight = 64.2;
		String age3 = Integer.toString(age);
		String height3 = Double.toString(height);
		String weight3 = Double.toString(weight);
		
		System.out.println(age3 + height3 + weight3);
		
		//問十二
		
		int age4 = Integer.parseInt(age3); 
		double height4 = Double.parseDouble(height3);
		int height5 = 0;
		height5 = (int)height4;
		System.out.println(age4);
		System.out.println(height5);
		
		//問十三
		
		System.out.println(25 == age4 || 160 <= height5);
	}
}
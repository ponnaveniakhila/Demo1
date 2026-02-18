package com.basics;

public class Task4 {
	String Student_name;
	char Student_gender;
	int  Student_id;
	int Student_age;
	int Maths ;
	int science;
	int social;
	int telugu;
	int english;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Task4 t= new Task4();
		Task4 t1= new Task4();
		t.Student_name="Akhila";
		t.Student_age=20;
		t.Student_id=1;
		t.Student_gender='M';
		t.Maths =87;
		t.science= 75;
		t.social=65;
		t.telugu=87;
		t.english=78;
		
		
		t1.Student_name="Maruthi";
		t1.Student_id=2;
		t1.Student_age=22;
		t1.Student_gender='F';
		t1.Maths =85;
		t1.science= 74;
		t1.social=64;
		t1.telugu=85;
		t1.english=77;
		
		t1.method1();
		t.method1();

	}
void method1() {
	int total =(Maths+science+social+telugu+english);
	int avg= total/5;
	System.out.println(Student_name);
	System.out.println(Student_id);
	System.out.println(Student_age);
	System.out.println(Student_gender);
	System.out.println(total);
	System.out.println(avg);
}
}

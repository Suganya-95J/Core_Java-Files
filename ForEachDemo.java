package com.java;

public class ForEachDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[]= {1,2,3,4};
		
		/*System.out.println("a[0] " + a[0]);
		System.out.println("a[1] " + a[1]);
		System.out.println("a[2] " + a[2]);
		System.out.println("a[3] " + a[3]);
		
		System.out.println("length:"+a.length);
		
		for(int i=0;i<a.length;i++) {
			System.out.println("i value is: "+ i + " " +"array Value is : "+a[i]);
			
		}*/
		
		for(int b : a) {
			System.out.println(b);
		}

	}

}

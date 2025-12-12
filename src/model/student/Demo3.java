package model.student;

import java.util.ArrayList;

public class Demo3 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<String> a = new ArrayList<String>();
		ArrayList<String> b = new ArrayList<String>();
		 a.add("E");
		 a.add("B");
		 a.add("A");
		 a.add("C");
		 a.add("A");
		 a.add("A");
		 a.add("");
		
		 for(int i=0;i<a.size();i++)
		 {  
			 boolean found = false;
			 for(int j=0;j<b.size();j++){
				 if(a.get(i).equals(b.get(j)))found=true;
			 }
			 if(!found)b.add(a.get(i));
		 }
		 
		 System.out.println("Size of a is" +a.size());
         System.out.println("Size of b is" +b.size());
         System.out.println("Size of b contains" +b.toString());
         
	}

}

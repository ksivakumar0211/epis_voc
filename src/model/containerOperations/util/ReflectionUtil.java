package model.containerOperations.util;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

import model.containerOperations.transaction.advancedContainers.AdvancedContainersEBean;
import model.containerOperations.transaction.sorEBean.SorEBean;

public class ReflectionUtil {
	
	public static Object objectToObject(Object first, Object second) {
		Class class1 = first.getClass();
		Class class2 = second.getClass();

		Method[] m1s = class1.getDeclaredMethods();
		
		for(Method m1:m1s){
			try {
			   String name1 = m1.getName();
			  // if(name1.startsWith("g") && name1.equals("getLog_sheet_no"))
			   {
				   //System.out.println(name1);
				   //System.out.println((m1.invoke(first, new Object[] {})));
				   String name2 = "s" + name1.substring(1, name1.length());
				   //System.out.println(name2);
				   
				@SuppressWarnings("unchecked")
				Method m2 = class2.getDeclaredMethod(name2, new Class[] { m1.invoke(first, new Object[] {}).getClass()});
				  
				   m2.invoke(second, m1.invoke(first, new Object[] {}));
			   }
			} catch (Exception e) {
				//e.printStackTrace();
			}
		}
		return second;
	}
	public static void main(String args[]){
		AdvancedContainersEBean advancedContainersEBean = new AdvancedContainersEBean();
		advancedContainersEBean.setLog_sheet_no("------------------scstescfgsgs");
		SorEBean sorEBean =  new SorEBean();
		sorEBean = (SorEBean)objectToObject(advancedContainersEBean, sorEBean);
		System.out.println();
	}
}

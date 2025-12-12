package controller.util;

import java.util.Calendar;
import java.util.Date;
import java.util.StringTokenizer;

/**
 * @author Achintya
 *
 */
public class ValidateUtil { 

	/**
	 * @author Achintya
	 * @param var		: Value of the Variable to be test.
	 * @param lblName	: Lable Name of the corresponding Variable.
	 * @param type		: Type of Test Required
	 * @return	(String): Return Error String iff the field does not passed in the test; Otherwie returns null.		
	 */
	public static String chkFld(String var,String lblName, String type)
	{
//		int typeLen = type.length();
		
		if(type.charAt(0) == 'M')
		{
			if(chkMandatory(var))
			{
				return MessageUtil.getFieldErrMessage(lblName,"M");					
			}
		}
		if(var != null && var.length() > 0)
		{
			if(type.contains("PF#")) /* For Positive Floating Pt. Number */
			{
				String mantissaExponent[] = (type.split("#"))[1].split(",");
				
				int mantissa = Integer.parseInt(mantissaExponent[0]) - Integer.parseInt(mantissaExponent[1]);
				int exponent = Integer.parseInt(mantissaExponent[1]);
				if(chkPostiveFloatingPtNo(var,mantissa,exponent))
					return MessageUtil.getFieldErrMessage(lblName,"PFR#"+mantissa+","+exponent);	
				else
					return null;
			}
			else if(type.contains("PI#")) /* For Positive Integer Number */
			{					
				int size = Integer.parseInt((type.split("#"))[1]);
				if(chkPostiveInteger(var,size))
					return MessageUtil.getFieldErrMessage(lblName,"PIR#"+size);	
				else
					return null;
			}
			else
				return null;	
		}// End of if block.
		
		return null;	
	}// End of Method.
	
	/**
	 * @author Achintya
	 * @purpose Mandatory Field Checking Method
	 * @param var : Value of the Variable to be test.
	 * @return    : True iff the variable doesn't passed in the test else False
	 */
	private static Boolean chkMandatory(String var)
	{
		if(var == null || var.length() <= 0)
		{			
			return true;
		}
		else
		{
			return false;
		}
	}// End of Method.
	
	
	/**
	 * @author Achintya
	 * @purpose Checks Positive Floating Point Number for given Mantissa and Exponent
	 * @param var		: Value of the Variable to be test.
	 * @param mantissa	: Range of the Mantissa.
	 * @param exponent	: Range of the Exponent.
	 * @return
	 */
	private static Boolean chkPostiveFloatingPtNo(String var,Integer mantissa,Integer exponent)
	{
		Boolean notInRange = false;
		Boolean nan = notInRange  = false;
		try
		{					
			Double doubleValue = Double.parseDouble(var);
			
			/* The following Code extracts the Mantissa and Exponent Part of a Floating Point Number. 
			 * expoMantissa[0] -> Mantissa 
			 * expoMantissa[1] -> Exponent 
			 * */
			StringTokenizer stringTokenizer = new StringTokenizer(var, ".");
			String[] expoMantissa = {"0","0"};
			if(expoMantissa.length > 0)
			{
				int i = 0;
				if(var.startsWith("."))
					i = 1;
				
				while (stringTokenizer.hasMoreTokens())
					expoMantissa[i++] = stringTokenizer.nextToken();
			}
			
			/* This field can take (mantissa.exponent) and +ve */
			if(expoMantissa[0].length() > mantissa || expoMantissa[1].length() > exponent || doubleValue < 0)
			{
				notInRange = true;
			}				
		}
		catch(NumberFormatException ne)
		{
			nan = true;
			//ne.printStackTrace();
		}			
		if (nan || notInRange) {
			return true;
		}
		else
		{
			return false;
		}
	}// End of Method.
	
	/**
	 * @author Achintya
	 * @purpose Checks Positive Integer for given Size
	 * @param var	: Value of the Variable to be test.
	 * @param len	: Length/Size of the given variable.
	 * @return		: True iff the variable doesn't passed in the test else False
	 */
	private static Boolean chkPostiveInteger(String var,int len)
	{
		Boolean nan = false;
		Boolean notInRange = false;
		
		try
		{					
			Integer.parseInt(var);
			
			if(var.length() > len || Integer.parseInt(var) < 0)
				notInRange = true;
		}
		catch(Exception ne)
		{
			nan = true;
			//ne.printStackTrace();
		}
		if(nan || notInRange)
			return true;
		else
			return false;
	}// End of Method.
	
	/**
	 * @author Achintya
	 * @param date1
	 * @param lblName1
	 * @param type
	 * @param date2
	 * @param lblName2
	 * @return
	 */
	public static String chkFld(Date date1,String lblName1, String type,Date date2, String lblName2)
	{		
		Calendar currentDate = Calendar.getInstance(); 
		
		String lblName = lblName1;
		if(type.charAt(0) == 'M') /* Checks Mandatory */
		{
			if(date1 == null)
			{
				return MessageUtil.getFieldErrMessage(lblName,"M");	
			}
		}
		
		String[] typeArry = null;
		if(type.contains("$"))
		{
			StringTokenizer stType = new StringTokenizer(type, "$");
			typeArry = new String[stType.countTokens()];
			if(typeArry.length > 0)
			{
				int i = 0;
				while (stType.hasMoreTokens())
					typeArry[i++] = stType.nextToken();
			}
		}
		if(type.endsWith("CD")) /* Current Date */
		{			
			/* Block Start
			 * Purpose: Set Time to 00:00:00.0 */
			currentDate.set( Calendar.HOUR_OF_DAY, 0 );
			currentDate.set( Calendar.MINUTE, 0 );
			currentDate.set( Calendar.SECOND, 0 );
			currentDate.set( Calendar.MILLISECOND, 0 );
			/* Block End*/
			
			date2 = currentDate.getTime();
		}
		else if(type.endsWith("CDT")) /* Current Date Time*/
		{			
			date2 = currentDate.getTime();
		}		
		else if(type.endsWith("UD") || type.endsWith("UDT")) /* User Defined Date */
		{
			lblName += "," + lblName2;
		}
		
		
		if(type.contains("D$LE") || type.contains("DT$LE")) // Checks Less than Equal to
		{
			if(date1 != null && date2 != null)
			{
				if(date2.compareTo(date1) < 0)		
					return MessageUtil.getFieldErrMessage(lblName,"D"+typeArry[1]);
			}
		}
		else if(type.contains("D$L") || type.contains("DT$L")) // Checks Less than 
		{
			if(date1 != null && date2 != null)
			{
				if(date2.compareTo(date1) <= 0)		
					return MessageUtil.getFieldErrMessage(lblName,"D"+typeArry[1]);
			}
		}
		else if(type.contains("D$GE") || type.contains("DT$GE")) // Checks Greater than Equal to
		{		
			if(date1 != null && date2 != null)
			{	
				if(date2.compareTo(date1) > 0)
					return MessageUtil.getFieldErrMessage(lblName,"D"+typeArry[1]);				
			}
		}
		else if(type.contains("D$G") || type.contains("DT$G")) // Checks Greater than
		{				
			if(date1 != null && date2 != null)
			{
				if(date2.compareTo(date1) >= 0)
					return MessageUtil.getFieldErrMessage(lblName,"D"+typeArry[1]);
			}
		}
		else if(type.contains("D$E") || type.contains("DT$E")) // Checks Equal to
		{		
			if(date1 != null && date2 != null)
			{
				if(!(date1.equals(date2)))
					return MessageUtil.getFieldErrMessage(lblName,"D"+typeArry[1]);
			}
		}
		
		return null;
	}
	
	
	/**
	 * @author Achintya
	 * @param var		: Value of the Variable to be test.
	 * @param lblName	: Lable Name of the corresponding Variable.
	 * @param type		: Type of Test Required
	 * @return	(String): Return Error String iff the field does not passed in the test; Otherwie returns null.		
	 */
	public static String chkFld(String firstVar,String firstLblName, String type,String secondVar,String secondLblName)
	{
//		String[] typePart = type.split("$");
		
		String[] typeArry = null;
		StringTokenizer stType = new StringTokenizer(type, "$");
		typeArry = new String[stType.countTokens()];
		if(typeArry.length > 0)
		{
			int i = 0;
						
			while (stType.hasMoreTokens())
				typeArry[i++] = stType.nextToken();
		}
		
		
		String lblName = firstLblName + "," + secondLblName;
		String decVar = null;
		
		if(type.contains("I"))
			decVar = "I";
		else if(type.contains("F"))
			decVar = "F";
		
		String returnedString = chkFld(firstVar,firstLblName,typeArry[0]);
		
		if(returnedString == null && chkFld(secondVar,secondLblName,typeArry[0]) == null)
		{
			if(compareBetweenTwoNumber(firstVar,secondVar,typeArry[1]))
			{
				return MessageUtil.getFieldErrMessage(lblName,decVar+typeArry[1]);
			}
		}
		
		return returnedString;
	}
	
	private static Boolean compareBetweenTwoNumber(String firstVal, String secondVal, String type)
	{
		Double firstValue = Double.parseDouble(firstVal);
		Double secondValue = Double.parseDouble(secondVal);
		
		
		if(type.equals("LE"))
		{
			if(firstValue > secondValue)
			{
				return true;
			}
		}
		if(type.equals("L"))
		{
			if(firstValue >= secondValue)
			{
				return true;
			}
		}
		
		if(type.equals("GE"))
		{
			if(firstValue < secondValue)
			{
				return true;
			}
		}
		if(type.equals("G"))
		{
			if(firstValue <= secondValue)
			{
				return true;
			}
		}
		
		if(type.equals("E"))
		{
			if(firstValue != secondValue)
			{
				return true;
			}
		}
		
		return false;
	}
	
	
	
	
	
	/**
	 * @author Achintya
	 * @purpose					: To retrieve error messages from common.
	 * @param fieldVal 			: Value of the given Variable for which error message is required
	 * @param lblNameOrTabName  : Label Name or Tab Name
	 * @param key				: Key Value
	 * @return					: Return Error String.
	 */
	
	public static String getValidateErrorMessage(String fieldVal,String lblNameOrTabName,String key)
	{
		if(key.contains("UNIQUE"))
		{
			return MessageUtil.getFieldErrMessage(lblNameOrTabName,"VIOUNIQ");
		}
		if(key.contains("M1DTL"))
		{
			return MessageUtil.getErrorMsg(lblNameOrTabName,"1DTLREQ");
		}
		if(key.contains("M1DOD"))
		{
			return MessageUtil.getErrorMsg(lblNameOrTabName,"1DODREQ");
		}
		if(key.contains("O1DTL"))
		{
			return MessageUtil.getErrorMsg(lblNameOrTabName,"O1DTLREQ");
		}
		
		return null;
	}
}// End of Class

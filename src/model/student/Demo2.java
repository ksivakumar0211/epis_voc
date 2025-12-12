package model.student;

import java.util.ArrayList;
import java.util.Hashtable;

public class Demo2 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
	/*String selectedEndorsementNumbersWithAgentcodeAndGLCode="12-13/0003/BHE|PC/0000007|R441,12-13/0003/BHE|PC/0000007|R442,12-13/0004/BHE|PC/0000009|R253" +
			",12-13/0001/WRE|PC/0000009|R255,12-13/0003/WRE|PC/0000009|R255        ";
*/	
	String selectedEndorsementNumbersWithAgentcodeAndGLCode = "12-13/0003/BHE|PC/0000007|R441,"+
															  "12-13/0003/BHE|PC/0000007|R441,"+
															  "12-13/0003/BHE|PC/0000007|R441,"+
															  "12-13/0003/BHE|PC/0000007|R441,"+
															  "12-13/0003/BHE|PC/0000007|R441,"+
															  "12-13/0003/BHE|PC/0000007|R441";
	
	System.out.println("selectedEndorsementNumbersWithAgentcodeAndGLCode: " + selectedEndorsementNumbersWithAgentcodeAndGLCode);
		
		Hashtable<String,ArrayList<String[]>> agentTable = new Hashtable<String,ArrayList<String[]>>();
		ArrayList agentIdList = new ArrayList();
		
		ArrayList<String[]> ary = null;
		for(String rec: selectedEndorsementNumbersWithAgentcodeAndGLCode.split(",")){
			String[] recAry = rec.split("[|]");
			if(agentTable.containsKey(recAry[1])){
				ary = agentTable.get(recAry[1]);
			}
			else{
				ary = new ArrayList<String[]>();
			}
			ary.add(recAry);
			agentTable.put(recAry[1], ary);
		}
		
		System.out.println("SIZE OF HASHTAble "+agentTable.size() );
		
		for(String agentCode: agentTable.keySet()){
		//	System.out.println("Agent Code: " + agentCode);
			agentIdList.add(agentCode);
		
			/*for(String[] strAry: agentTable.get(agentCode)){
				System.out.println("Rec: EndorsementNumber: " + strAry[0] + ", GLCode:" + strAry[2]);
			}*/
		}
		
		for(int i=0;i<agentIdList.size();i++)  // Loop No-1
		{
			String agentCode = (String)agentIdList.get(i);
			ArrayList<String[]> arr = new ArrayList<String[]>();
			arr = agentTable.get(agentCode);
			
			ArrayList<String[]> endWithWRE =   new ArrayList<String[]>();
			ArrayList<String[]> endWithOther =   new ArrayList<String[]>();

			for(int j=0;j<arr.size();j++) 	  // Loop No-2
			{

				if(((arr.get(j)[0]).substring(11)).equals("WRE"))   //endrs.substring(11)
			    {
			    	endWithWRE.add((String[])arr.get(j)) ;	
			    }
			    else{
			    	endWithOther.add((String[])arr.get(j));
			    }
				
			}  // End of Loop No-2
			
			
			 System.out.println(" With WRE :"+endWithWRE.size()+" For Agent "+agentCode );
			 System.out.println(" WithOut WRE :"+endWithOther.size()+" For Agent "+agentCode);
			 
			 for(int k=0;k<endWithWRE.size();k++) // Loop No -3
			 {  
				String firstBillNo; 
				String endrNumber = endWithWRE.get(k)[0];
				System.out.println(" endrNumber :"+ endrNumber);
				
				
			 } // end of Loop-3
			 
		/*	 ArrayList<String[]> sameEndrsNumber = new ArrayList<String[]>();
			 ArrayList<String[]> notSameEndrsNumber = new ArrayList<String[]>();
			
			 for(int l=0;l<endWithOther.size();l++) //Loop No -4
			 {
				 for(int m=0;m<endWithOther.size();m++)  // Loop No-5
				 {
					 if(endWithOther.get(l)[0].equals(endWithOther.get(m)[0]))
					 {
						 sameEndrsNumber.add((String[])endWithOther.get(l));
					 }else{
						 notSameEndrsNumber.add((String[])endWithOther.get(l));
					 }
					 
				 }  // End of Loop-5
				 System.out.println(" WithOut WRE and Same -->:"+sameEndrsNumber.size()+" For Agent "+agentCode);
				 System.out.println(" WithOut WRE and Not Same--> :"+notSameEndrsNumber.size()+" For Agent "+agentCode);
				 
			  
			
			 } */	 // End of Loop No -4
			 
			
			 
			// endWithWRE =null;endWithOther=null;
			 System.out.println("****************************");
			
		}// End of Loop No-1
	
		
		
		

	}

}

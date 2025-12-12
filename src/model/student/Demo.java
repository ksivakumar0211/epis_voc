package model.student;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

public class Demo {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] endorsementsWithAgentcodeWithGL = {"12-13/0003/BHE|PC/0000007|R441","12-13/0003/BHE|PC/0000007|R442","12-13/0003/BHE|PC/0000009|R253",
				"12-13/0003/BHE|PC/0000010|R253"};
		Hashtable<String,ArrayList> agentWiseTable = new Hashtable<String,ArrayList>();
		ArrayList difAgentIdist = new ArrayList();
		
		for(int i=0;i<endorsementsWithAgentcodeWithGL.length;i++)
		    {
			  ArrayList listHolder = new ArrayList();
			  
			  for(int j=0;j<endorsementsWithAgentcodeWithGL.length;j++)
			  {
				    if((endorsementsWithAgentcodeWithGL[i].split("[|]")[1]).equals(endorsementsWithAgentcodeWithGL[j].split("[|]")[1]))
				    {
				    	listHolder.add(endorsementsWithAgentcodeWithGL[i]);
				    }
			  }
			  
			  agentWiseTable.put((endorsementsWithAgentcodeWithGL[i].split("[|]")[1]), listHolder);
			  
			  listHolder = null;
		    }
		 	System.out.println("Size of hashtable "+ agentWiseTable.size());
		 	System.out.println(agentWiseTable);
		 
		 	for(String agentCode: agentWiseTable.keySet()){
				System.out.println("Agent Code: " + agentCode);
				difAgentIdist.add(agentCode);
				
			}

	
		 
	
	}

}

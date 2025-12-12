<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<%! int next=1; 
    int prev=1; 
%> 


<%@page language="java"
	import="java.sql.*,
                                java.util.ArrayList,
                                java.util.Hashtable,
                                controller.util.ControllerUtil,
 
                             java.util.StringTokenizer"%>
 <%
 	String v_them = "";
  model.util.SessionInfo sesInfo = 
  	(model.util.SessionInfo)request.getSession().getAttribute("sessionInfo");
  //model.sa.user.UserEBean1 usrInfo =sesInfo.getUserInfo();
model.systemAdministration.master.user.UserEBean usrInfo =sesInfo.getUserInfo();
  v_them=usrInfo.getTheme();
  if(v_them==null || v_them.length()<=0)
  	v_them="them_1";
 %>                               
                                
<link href="<%=request.getContextPath()%>/css/<%=v_them%>/common.css"
	rel="stylesheet" type="text/css">

<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Lookup...</title>
</head>
<body>
<%
  String contextPath=pageContext.getServletContext().getContextPath();
  //ArrayList<Hashtable<String,String>> lookupResult = 
  Object obj= ControllerUtil.getLookupResult(request,response); 
  if(obj== null){
	  
	  //@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ DEVELOPER : BASAK SUBHO : PURPOSE: Pagination @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@//	 	  
	  String columnNames=request.getParameter("columnNames");	
	  String fieldNames=request.getParameter("fieldNames") ;	
	  String textFieldNames=request.getParameter("textFieldNames");
	  String actionName=request.getParameter("actionName");
	  String task=request.getParameter("task");
	  String lookupID=request.getParameter("lookupID");
	  String pagination=request.getParameter("paginated").toString();
	  System.out.println("pagination :" +pagination);
	  
	  String highlightedColumnName= request.getParameter("highlightedColumnName");
	  String highlightedColumnValue= request.getParameter("highlightedColumnValue");
		  
	  String nexts=request.getParameter("nxt");
	  String prevs=request.getParameter("prev");
	  String srch=request.getParameter("srch");
	  System.out.println("srch :" +srch);
	  	  
	  if(nexts==null || nexts=="")
	  {
		 next=1; 
	   }
	  else
	  {
		  next=Integer.parseInt(nexts);
	  }
	  
	  if(prevs==null ||prevs=="")
	  { 
		 prev=1;
	  }
	  else
	  {
		  prev=Integer.parseInt(prevs);
	  }
	  
	  if(pagination.equalsIgnoreCase("true"))
		 {
			  
			  		  
			  out.println("<form>");
			  out.println("<input type=\"hidden\" name=\"task\" />");
			  out.println(" <input type=\"hidden\" name=\"indexs\" />");
			  out.println(" <input type=\"hidden\" name=\"paginated\" />");
			  out.println(" <input type=\"hidden\" name=\"columnNames\" />");
			  out.println(" <input type=\"hidden\" name=\"fieldNames\" />");
			  out.println(" <input type=\"hidden\" name=\"textFieldNames\" />");
			  out.println(" <input type=\"hidden\" name=\"actionName\" />");
			  out.println(" <input type=\"hidden\" name=\"highlightedColumnName\" />");
			  out.println(" <input type=\"hidden\" name=\"highlightedColumnValue\" />");
			  out.println(" <input type=\"hidden\" name=\"prev\" />");
			  out.println(" <input type=\"hidden\" name=\"nxt\" />");
			  out.println(" <input type=\"hidden\" name=\"srch\" />");
			  
			  String previous= Integer.toString(prev);
			  String nextSt= Integer.toString(next);
			  System.out.println("previous :" +previous);System.out.println("nextSt :" +nextSt);
			 	
			  String paramValue = Integer.toString(((next-prev)*10)-9);
			  System.out.println("paramValue :" +paramValue);
			  String paramValue1 = Integer.toString(((next)*10)+1);
			  System.out.println("paramValue1 :" +paramValue1);
			  if(srch==null || srch.equals(""))out.println("<h6><b><font color=\"blue\">Page No: "+next+"&nbsp; >> &nbsp;Records per page: 10</font></b></h6>" );
			  out.println("<div align=\"center\"> ");
			  int param=Integer.parseInt(paramValue);
		if(srch==null || srch.equals("")){  
						  if(param<1)
						  {
						    out.println("<a href=\"#\" style=\"text-align:left;\">Previous</a>");
						  }  
						  else
						  {
							  out.println("<a href=\"javascript:onSubmit( '"+ task +"','"+actionName+"','"+paramValue+"','"+pagination+"','"+columnNames+"','"+fieldNames+"','"+textFieldNames+"','"+highlightedColumnName+"','"+highlightedColumnValue+"','prev','"+nextSt+"','"+previous+"')\" style=\"text-align:left;\">Previous</a>");
							 
						  }
						   out.println("<a href=\"#\" style=\"text-align:left;\">Next</a>");
		               }
		else if(srch.equals("true")){
			    // DONT PRINT PREVIOUS AND NEXT LINK 
			out.println("<a href=\"javascript:backSearchPaginationClicked( '"+ task +"','"+actionName+"','1','"+pagination+"','"+columnNames+"','"+fieldNames+"','"+textFieldNames+"','"+highlightedColumnName+"','"+highlightedColumnValue+"')\">Back</a>");
		    }
			   System.out.println("next :" +next);System.out.println("prev :" +prev);
			   out.println("</form>");
			  
		}
	     out.println("<table align=\"center\" width=\"100%\">");
		 out.println("<tr align=\"center\"><td><h3><b>No Record(s) Found</h3> </b></td></tr>");
		 out.println("</table>");
	 //@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ DEVELOPER : BASAK SUBHO : PURPOSE: Pagination @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@//	 

  }else{ 
  ArrayList lookupResult = (ArrayList)obj;

  String columnNames=request.getParameter("columnNames");	
  String fieldNames=request.getParameter("fieldNames") ;	
  String textFieldNames=request.getParameter("textFieldNames");
  String actionName=request.getParameter("actionName");
  String task=request.getParameter("task");
  String lookupID=request.getParameter("lookupID");
  String pagination=request.getParameter("paginated").toString();
  System.out.println("pagination :" +pagination);
  
  String highlightedColumnName= request.getParameter("highlightedColumnName");
  String highlightedColumnValue= request.getParameter("highlightedColumnValue");
  
  
  
  // FOR SEARCH STASRT
  
  String searchFld  =request.getParameter("searchFld");
  String searchCond =request.getParameter("searchCond");
  String searchVal  =request.getParameter("searchVal");
  System.out.println("searchFld :" +searchFld);
  System.out.println("searchCond :" +searchCond);
  System.out.println("searchVal :" +searchVal);

  
  // FOR SEARCH END
  
          String nexts=request.getParameter("nxt");
		  String prevs=request.getParameter("prev");
		  String srch=request.getParameter("srch");
		  System.out.println("srch :" +srch);
		 		  
		  if(nexts==null || nexts=="")
		  {
			 next=1; 
		   }
		  else
		  {
			  next=Integer.parseInt(nexts);
		  }
		  
		  if(prevs==null ||prevs=="")
		  { 
			 prev=1;
		  }
		  else
		  {
			  prev=Integer.parseInt(prevs);
		  }
  
    
  StringTokenizer stColumnName;
  StringTokenizer stFieldNames ;
  StringTokenizer stPrimaryKeys; 
  
  int  oddEvenTracker=2;
  String rowBGColorODD="tableOddRow";
  String rowBGColorEVEN="tableEvenRow";
  String rowBGColor=rowBGColorEVEN;
  try{
	 stColumnName
               =new StringTokenizer(columnNames,",");
	 
	 stFieldNames
              =new StringTokenizer(fieldNames,",");
	
//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ DEVELOPER : BASAK SUBHO : PURPOSE: Pagination @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@//	
 out.println("<form>");
	 if(pagination.equalsIgnoreCase("true"))
	 {
		   
		  		  
		 
		  out.println("<input type=\"hidden\" name=\"task\" />");
		  out.println(" <input type=\"hidden\" name=\"indexs\" />");
		  out.println(" <input type=\"hidden\" name=\"paginated\" />");
		  out.println(" <input type=\"hidden\" name=\"columnNames\" />");
		  out.println(" <input type=\"hidden\" name=\"fieldNames\" />");
		  out.println(" <input type=\"hidden\" name=\"textFieldNames\" />");
		  out.println(" <input type=\"hidden\" name=\"actionName\" />");
		  out.println(" <input type=\"hidden\" name=\"highlightedColumnName\" />");
		  out.println(" <input type=\"hidden\" name=\"highlightedColumnValue\" />");
		  out.println(" <input type=\"hidden\" name=\"prev\" />");
		  out.println(" <input type=\"hidden\" name=\"nxt\" />");
		  out.println(" <input type=\"hidden\" name=\"srch\" />");
		  
		  out.println(" <input type=\"hidden\" name=\"searchFld\" />");
		  out.println(" <input type=\"hidden\" name=\"searchCond\" />");
		  out.println(" <input type=\"hidden\" name=\"searchVal\" />");
		  
		  String previous= Integer.toString(prev);
		  String nextSt= Integer.toString(next);
		  System.out.println("previous :" +previous);System.out.println("nextSt :" +nextSt);
		 	
		  String paramValue = Integer.toString(((next-prev)*10)-9);
		  System.out.println("paramValue :" +paramValue);
		  String paramValue1 = Integer.toString(((next)*10)+1);
		  System.out.println("paramValue1 :" +paramValue1);
		  out.println("<h6><b><font color=\"blue\">Page No: "+next+"&nbsp; >> &nbsp;Records per page: 10</font></b></h6>" );
		  out.println("<div align=\"center\"> ");
		  int param=Integer.parseInt(paramValue);
		 if(srch==null || srch.equals("")){
			 
			 if(param<1)
			  {
			    out.println("<a href=\"#\" style=\"text-align:left;\">Previous</a>");
			  }  
			  else
			  {
				  out.println("<a href=\"javascript:onSubmit( '"+ task +"','"+actionName+"','"+paramValue+"','"+pagination+"','"+columnNames+"','"+fieldNames+"','"+textFieldNames+"','"+highlightedColumnName+"','"+highlightedColumnValue+"','prev','"+nextSt+"','"+previous+"')\" style=\"text-align:left;\">Previous</a>");
			
			  }
			   out.println("<a href=\"javascript:onSubmit( '"+ task +"','"+actionName+"','"+paramValue1+"','"+pagination+"','"+columnNames+"','"+fieldNames+"','"+textFieldNames+"','"+highlightedColumnName+"','"+highlightedColumnValue+"','nxt','"+nextSt+"','"+previous+"')\" style=\"text-align:right;\">Next</a>");
			     
		   }else if(srch.equals("true"))
		 {    // DONT PRINT PREVIOUS AND NEXT LINK 
			   out.println("<a href=\"javascript:clearSearchPaginationClicked( '"+ task +"','"+actionName+"','1','"+pagination+"','"+columnNames+"','"+fieldNames+"','"+textFieldNames+"','"+highlightedColumnName+"','"+highlightedColumnValue+"')\">Back</a>");	  
		 }   
		   System.out.println("next :" +next);System.out.println("prev :" +prev);
		  
			
	 }	
	//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ DEVELOPER : BASAK SUBHO : PURPOSE: Pagination @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@//

// ****************************************************************************
// ***********************  SEARCH START  *************************************
// ****************************************************************************

	 if(searchFld!=null && searchVal!=null  && searchVal.length()>0){
		 request.getSession().setAttribute("_SYS_lookup_search_orig_data",obj);
		 
		 ArrayList hashtableArrLst = (ArrayList)obj;
		 ArrayList filteredArrLst = new ArrayList();
			
			if(searchCond!=null && searchCond.equals("s")){
				for(int i=0;hashtableArrLst!=null && i<hashtableArrLst.size();i++){
					
					Hashtable ht = (Hashtable)hashtableArrLst.get(i);
		            String val = (String)ht.get(searchFld);

		            if(val!=null && val.toUpperCase().startsWith(searchVal.toUpperCase())){            		
		            	filteredArrLst.add(ht);
		            }
				}
			}else if(searchCond!=null && searchCond.equals("i")){
				for(int i=0;i<hashtableArrLst.size();i++){
					
					Hashtable ht = (Hashtable)hashtableArrLst.get(i);
		            String val = (String)ht.get(searchFld);

		            if(val!=null && val.toUpperCase().indexOf(searchVal.toUpperCase())>=0){            		
		            	filteredArrLst.add(ht);
		            }
				}
			}
			
			lookupResult=filteredArrLst;
		 
		 
		 
	 }else{
		 Object ob = request.getSession().getAttribute("_SYS_lookup_search_orig_data");
         if(ob!=null){
		   request.getSession().setAttribute("req_lookup_result",obj);
		   lookupResult=(ArrayList)ob; 
         }
	 }

	
	 out.println("<table width=\"100%\">");
	 out.println("<tr><td>");
	
	 System.out.println("out :");
     int num_of_col = stColumnName.countTokens();
     out.println("<select name=\"_sys_lookup_search_fld\" style=\"width:100%\">");
 	 for(int i=0;i<num_of_col;i++){
 		String val = stColumnName.nextToken();
 		String inx = stFieldNames.nextToken();
 		 if(searchFld!=null && searchFld.equals(inx)) 
 			 out.println("<option value=\""+inx+"\" selected=\"selected\"  >"+val+"</option>");
 		 else
 		     out.println("<option value=\""+inx+"\">"+val+"</option>");
 	 }
     out.println("</select>");
        
   	 out.println("</td></tr>");
	 out.println("<tr><td>");
     out.println("<select name=\"_sys_lookup_search_cond\" style=\"width:100%\">");
 
 
  	if(searchCond!=null && searchCond.equals("i"))
 		 out.println("<option value=\"i\" selected=\"selected\">Includes</option>");
  	else
    	 out.println("<option value=\"i\">Includes</option>");
  
  
  	if(searchCond!=null && searchCond.equals("s"))
 		 out.println("<option value=\"s\"  selected=\"selected\">Starts with</option>");
  	else
	     out.println("<option value=\"s\" >Starts with</option>");
		    
	     out.println("</select>");
		 out.println("</td></tr>");
		//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ DEVELOPER : BASAK SUBHO : PURPOSE: Pagination SEARCH @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@//
		 if(pagination.equalsIgnoreCase("true"))
		 {
			   searchFld  =null;
			   searchCond =null;
			   searchVal  =null;
			 out.println("<tr><td>");
				
			 
			 out.println("<input type=\"text\" name=\"_sys_lookup_search_val\"  value=\""+(searchVal==null?"":searchVal)+"\" style=\"width:97%\" />");
		
			 out.println("</td></tr>");
			 out.println("<tr><td>");
		
			 if(searchFld!=null  && searchVal!=null && searchVal.length()>0)
				  out.println("<img border=\"0\" width=\"12\" height=\"14\" src=\""+contextPath+"/image/"+v_them+"/filterdData.png\" title=\"Filtered Data\">");
			
		  	 out.println("<a href=\"javascript:searchPaginationClicked('"+ task +"','"+actionName+"','1','"+pagination+"','"+columnNames+"','"+fieldNames+"','"+textFieldNames+"','"+highlightedColumnName+"','"+highlightedColumnValue+"','true')\">Search</a>");
		  	 out.println("<a href=\"javascript:clearSearchPaginationClicked( '"+ task +"','"+actionName+"','1','"+pagination+"','"+columnNames+"','"+fieldNames+"','"+textFieldNames+"','"+highlightedColumnName+"','"+highlightedColumnValue+"')\">Clear Search</a>");
			 out.println("</td></tr>");
			    //@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ DEVELOPER : BASAK SUBHO : PURPOSE: Pagination SEARCH @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@// 
		 }else{ //@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ PREVIOUS CODE FOR NORMAL LOOKUP !PAGINATION @@@@@@@@@@@@@@@@@@@@@
				 out.println("<tr><td>");
				
				 
				 out.println("<input type=\"text\" name=\"_sys_lookup_search_val\"  value=\""+(searchVal==null?"":searchVal)+"\" style=\"width:97%\" />");
			
				 out.println("</td></tr>");
				 out.println("<tr><td>");
			
				 if(searchFld!=null  && searchVal!=null && searchVal.length()>0)
					  out.println("<img border=\"0\" width=\"12\" height=\"14\" src=\""+contextPath+"/image/"+v_them+"/filterdData.png\" title=\"Filtered Data\">");
				
			  	 out.println("<a href=\"javascript:searchClicked()\">Search</a>");
			  	 out.println("<a href=\"javascript:clearSearchClicked()\">Clear Search</a>");
				 out.println("</td></tr>");
		    }//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ PREVIOUS CODE FOR NORMAL LOOKUP !PAGINATION @@@@@@@@@@@@@@@@@@@@@
		 out.println("</table>");
	 
// ****************************************************************************
// ***********************  SEARCH END  ***************************************
// ****************************************************************************
		 stColumnName
               =new StringTokenizer(columnNames,",");
	
     out.println("<table class=\"gridtable\" width=\"100%\">");
   
     out.println("<tr>");
     for(;stColumnName.hasMoreTokens();){
   	  out.println("<th class=\"tableheader\">"); 
   	  out.println(stColumnName.nextToken());
   	  out.println("</th>");
     }
     out.println("</tr>");
     
     for(int i=0;lookupResult!= null && i<lookupResult.size();i++){
   	  if(oddEvenTracker==2){rowBGColor=rowBGColorEVEN;}
   	  if(oddEvenTracker==1){rowBGColor=rowBGColorODD;}
   	  
   	  Hashtable ht = (Hashtable)lookupResult.get(i);
   	  
      out.println("<tr class=\""+rowBGColor+"\">");
      String pkValue="";
   	  stPrimaryKeys = new StringTokenizer(fieldNames,",");
   	  for(;stPrimaryKeys.hasMoreTokens();){
   		  String stringPKNames=(String)stPrimaryKeys.nextToken(); 
		  pkValue=pkValue+"^?~"+ ht.get(stringPKNames); 
		  
   	  }  
   	  if(pkValue.startsWith("^?~"))
		pkValue = pkValue.substring(3);
  	   
		stColumnName =new StringTokenizer(columnNames,",");
		stFieldNames = new StringTokenizer(fieldNames,",");
			
	    for(;stColumnName.hasMoreTokens();){   	  
	    	stColumnName.nextToken();
	      String stringFieldNames=(String)stFieldNames.nextToken(); 
	      out.println("<td class=\"tabledata\">"); 
	   	  //System.out.println("Input Col Nm="+highlightedColumnName+" Input Col Val="+highlightedColumnValue+" DB VAL="+ht.get(stringFieldNames));
	     if(!highlightedColumnName.equals("") && 
	   			  highlightedColumnName.equals(stringFieldNames)&& 
	   			    ht.get(stringFieldNames).equals(highlightedColumnValue)){// AB
	   		  out.println("<a href=\"javascript:lookupSelected('"+pkValue+"','"+textFieldNames+"')\"><font color='red'>"+ht.get(stringFieldNames)+"</font></a>");  
	   	  }else{// AB
	   	   	  out.println("<a href=\"javascript:lookupSelected('"+pkValue+"','"+textFieldNames+"')\">"+ht.get(stringFieldNames)+"</a>");
	   	  }// AB
	   	  out.println("</td>");
      }
	    
      out.println("</tr>");
      
   	  if(oddEvenTracker==1){
		oddEvenTracker=2;
	  }else{
	    oddEvenTracker=1;
	  }
    }
      
    out.println("</table>");
    out.println("</form>");  
  }catch(Exception e){
	e.printStackTrace();	
  }

 }%>

</body>

<script>
//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ DEVELOPER : BASAK SUBHO : PURPOSE: Pagination @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@// 
	 function onSubmit(task,actionName,index,pagination,columnNames,fieldNames,textFieldNames,highlightedColumnName,highlightedColumnValue,opr,next,prev){
	
		// alert(1);
	 	 var nexts=next;
		 var prevs=prev;
		 
		     if(opr=='prev')
		    	{
		    	  var n=parseInt(nexts)-1;nexts=n.toString();
		    	  var p=parseInt(prev);prevs=p.toString();
		    	  document.forms[0].elements['prev'].value=prevs;
		    	  document.forms[0].elements['nxt'].value=nexts;
		    	 
		    	}
		    if(opr=='nxt')
		    	{
		    	  var n=parseInt(nexts)+1;nexts=n.toString();
		    	  var p=parseInt(prev);prevs=p.toString();
		    	  document.forms[0].elements['prev'].value=prevs;
		    	  document.forms[0].elements['nxt'].value=nexts;
		    	} 
		    var action = actionName.split( "." );
		    document.forms[0].elements['task'].value=task;
			document.forms[0].action=action[0];
		    document.forms[0].elements['indexs'].value=index;
		    document.forms[0].elements['paginated'].value=pagination;
		    document.forms[0].elements['columnNames'].value=columnNames;
		    document.forms[0].elements['fieldNames'].value=fieldNames;
		    document.forms[0].elements['textFieldNames'].value=textFieldNames;
		    document.forms[0].elements['actionName'].value=actionName;
		    document.forms[0].elements['highlightedColumnName'].value=highlightedColumnName;
		    document.forms[0].elements['highlightedColumnValue'].value=highlightedColumnValue;
		    document.forms[0].elements['srch'].value=null;
		   	document.forms[0].submit() ;
	} 
	 function searchPaginationClicked(task,actionName,index,pagination,columnNames,fieldNames,textFieldNames,highlightedColumnName,highlightedColumnValue,srch)
	 {
		    var searchFld = document.getElementsByName("_sys_lookup_search_fld")[0].value;
			var searchCond = document.getElementsByName("_sys_lookup_search_cond")[0].value; 
	        var searchVal = document.getElementsByName("_sys_lookup_search_val")[0].value; 
	        var action = actionName.split( "." );
		    document.forms[0].elements['task'].value=task;
		   	document.forms[0].action=action[0];
		    document.forms[0].elements['indexs'].value=index;
			document.forms[0].elements['paginated'].value=pagination;
		    document.forms[0].elements['columnNames'].value=columnNames;
		    document.forms[0].elements['fieldNames'].value=fieldNames;
		    document.forms[0].elements['textFieldNames'].value=textFieldNames;
		    document.forms[0].elements['actionName'].value=actionName;
		    document.forms[0].elements['highlightedColumnName'].value=highlightedColumnName;
		    document.forms[0].elements['highlightedColumnValue'].value=highlightedColumnValue;
		    document.forms[0].elements['prev'].value='1';
	    	document.forms[0].elements['nxt'].value='1';
	    	document.forms[0].elements['searchFld'].value=searchFld;
		    document.forms[0].elements['searchCond'].value=searchCond;
		    document.forms[0].elements['searchVal'].value=searchVal;
		    document.forms[0].elements['srch'].value=srch;
		   	document.forms[0].submit() ;
	 }
	
	 function clearSearchPaginationClicked(task,actionName,index,pagination,columnNames,fieldNames,textFieldNames,highlightedColumnName,highlightedColumnValue)
	 {
			   
		        var searchFld = document.getElementsByName("_sys_lookup_search_fld")[0].value; 
		       	var searchCond = document.getElementsByName("_sys_lookup_search_cond")[0].value; 
		        var searchVal = document.getElementsByName("_sys_lookup_search_val")[0].value; 
		        var action = actionName.split( "." );
			    document.forms[0].elements['task'].value=task;
				document.forms[0].action=action[0];
			    document.forms[0].elements['indexs'].value=index;
			    document.forms[0].elements['paginated'].value=pagination;
			    document.forms[0].elements['columnNames'].value=columnNames;
			    document.forms[0].elements['fieldNames'].value=fieldNames;
			    document.forms[0].elements['textFieldNames'].value=textFieldNames;
			    document.forms[0].elements['actionName'].value=actionName;
			    document.forms[0].elements['highlightedColumnName'].value=highlightedColumnName;
			    document.forms[0].elements['highlightedColumnValue'].value=highlightedColumnValue;
			    document.forms[0].elements['prev'].value='1';
		    	document.forms[0].elements['nxt'].value='1';
		    	document.forms[0].elements['searchFld'].value=searchFld;
			    document.forms[0].elements['searchCond'].value=searchCond;
			    document.forms[0].elements['searchVal'].value=searchVal;
			    document.forms[0].elements['srch'].value=null;
			   	document.forms[0].submit() ;
		} 
	 
	 function backSearchPaginationClicked(task,actionName,index,pagination,columnNames,fieldNames,textFieldNames,highlightedColumnName,highlightedColumnValue)
	 {
			    var action = actionName.split( "." );
			    document.forms[0].elements['task'].value=task;
				document.forms[0].action=action[0];
			    document.forms[0].elements['indexs'].value=index;
			    document.forms[0].elements['paginated'].value=pagination;
			    document.forms[0].elements['columnNames'].value=columnNames;
			    document.forms[0].elements['fieldNames'].value=fieldNames;
			    document.forms[0].elements['textFieldNames'].value=textFieldNames;
			    document.forms[0].elements['actionName'].value=actionName;
			    document.forms[0].elements['highlightedColumnName'].value=highlightedColumnName;
			    document.forms[0].elements['highlightedColumnValue'].value=highlightedColumnValue;
			    document.forms[0].elements['prev'].value='1';
		    	document.forms[0].elements['nxt'].value='1';
		    	document.forms[0].elements['srch'].value=null;
			   	document.forms[0].submit() ;
		} 
//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ DEVELOPER : BASAK SUBHO : PURPOSE: Pagination @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@//	
	function lookupSelected(val,fldnames){
       
		var valTokens = val.split( "^?~" );
		
		<%
		String st = (String)request.getAttribute("Lookup_Disable_Value");// "2###10";
		if(st!=null){
			String[] stary =  st.split("###");
			for(int i=1;i<stary.length;i++){
				out.print("if(valTokens["+stary[0] +"]=='"+stary[i] +"'){alert('Cannot select \""+stary[i] +"\"');return;}");
			}
		}
		%>
		
		var fldNamesTokens = fldnames.split( "," );
		for ( var i = 0; i < fldNamesTokens.length; i++ )
		{
			var val = valTokens[i];
			if(val==undefined)val="";
			parent.document.forms[0].elements[fldNamesTokens[i]].value=val;
		}
	    parent.lookupClose();
	    return;
   }
   function closeLookUp(){
	  
       parent.lookupClose();
	   return;
   }
   function searchClicked(){
	  
       var searchTask="lookupSearch";
       
	   var searchFld = document.getElementsByName("_sys_lookup_search_fld")[0].value; 
	   var searchCond = document.getElementsByName("_sys_lookup_search_cond")[0].value; 
	   var searchVal = document.getElementsByName("_sys_lookup_search_val")[0].value; 

	   parent.showLookupForSearch(searchFld,searchCond,searchVal);
	   return;
   }

   function clearSearchClicked(){
	   
	   parent.showLookupForSearch(null,null,null);
	   return;
   }
   
   setTimeout(function() { document.getElementsByName('_sys_lookup_search_val')[0].focus(); }, 10);
   
   
</script>
</html>
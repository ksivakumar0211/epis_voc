<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<%@page language="java"
	import="java.sql.*,
                                java.util.ArrayList,
                                java.util.Hashtable,
                                controller.util.ControllerUtil,
                                java.util.StringTokenizer"%>
 <%
 	//System.out.println( request.getParameter("fieldNames") );

  ArrayList slist = (ArrayList)request.getAttribute("sessVer_MLOV");
  
  
  ArrayList list = new ArrayList();
  if(slist!=null && slist.size()>0){

 	 String[] attribs=request.getParameter("fieldNames").split("[,]");
 	 java.lang.reflect.Method[] ma = slist.get(0).getClass().getMethods();
 	 System.out.println( slist.get(0).getClass().getName() );
 	 ArrayList mlist = new ArrayList();
 	 for(int i=0; i<attribs.length; i++){
 		 for(int j=0; j<ma.length; j++ ){
 	 if(("get"+attribs[i]).equalsIgnoreCase(ma[j].getName())){
 		 mlist.add(ma[j]);
 	 }
 		 }
 	 }
 	 for(int i=0;i<slist.size();i++){
 		 Object ob = slist.get(i);
 		 String data = ((java.lang.reflect.Method)mlist.get(0)).invoke(ob,null).toString();
 		 for(int j=1; j<mlist.size(); j++){
 	 		data = data + "," + ((java.lang.reflect.Method)mlist.get(j)).invoke(ob,null);
 		 }
 		 System.out.println(data);
 		 list.add(data);
 	 }
 	 
  }
  
  
  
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
<div id=ldiv style='overflow:auto;height:100px'>

<%
  //ArrayList<Hashtable<String,String>> lookupResult = 
  Object obj= ControllerUtil.getLookupResult(request,response); 
  if(obj== null){
  
%>
No Data
<%}else{ 
  ArrayList lookupResult = (ArrayList)obj;

  String columnNames=request.getParameter("columnNames");	
  String fieldNames=request.getParameter("fieldNames") ;	
  String textFieldNames=request.getParameter("textFieldNames");
  String actionName=request.getParameter("actionName");
  String task=request.getParameter("task");
  String lookupID=request.getParameter("lookupID");
    
  StringTokenizer stColumnName;
  StringTokenizer stFieldNames ;
  StringTokenizer stPrimaryKeys; 
  
  int  oddEvenTracker=2;
  String rowBGColorODD="tableOddRow";
  String rowBGColorEVEN="tableEvenRow";
  String rowBGColor=rowBGColorEVEN;
  try{
	 
	 ArrayList elist =  (ArrayList)session.getAttribute("CHK_LIST");
	 if(elist==null)elist=new ArrayList();
		 
	 stColumnName
               =new StringTokenizer(columnNames,",");

	 //out.println("<br><br>");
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
		  pkValue=pkValue+"####"+ ht.get(stringPKNames); 
   	  }  
   	  if(pkValue.startsWith("####"))
		pkValue = pkValue.substring(4);
  	   
	//  for(;stFieldNames.hasMoreTokens();){
		stColumnName =new StringTokenizer(columnNames,",");
		stFieldNames = new StringTokenizer(fieldNames,",");
		int fld_count = 0;
	    for(;stColumnName.hasMoreTokens();){   	  
	    	
	    	String checked="";
	    	String pk = pkValue;
	    	if(list.size()>0 &&  list.contains(pk))checked = "checked disabled";
	    	
	    	stColumnName.nextToken();
	      	String stringFieldNames=(String)stFieldNames.nextToken(); 
	   	  	out.println("<td class=\"tabledata\">"); 
	   	  	String chk = "";
	   	  	if(fld_count==0)chk = "<input name=CHK type=checkbox "+checked+" value='"+pkValue.replaceAll("'", "&QUOTE;") +"' >";
	   	  	out.println(chk+ht.get(stringFieldNames));
	   	  	out.println("</td>");
	   	 	fld_count++;
      }
      out.println("</tr>");
      
   	  if(oddEvenTracker==1){
		oddEvenTracker=2;
	  }else{
	    oddEvenTracker=1;
	  }
    }
      
    out.println("</table>");
	   
  }catch(Exception e){
	e.printStackTrace();	
  }

 }%>

</div>
<table width=100% ><tr><td align=center>
<input type=button class=button value='All' onclick='select_all()'>
<input type=button class=button value='None' onclick='deselect_all()'>
<input type=button class=button value='OK' onclick='fn()'>
</td></tr></table>
</body>

<script>
document.getElementById('ldiv').style.height=(parent.g_height)+'px';

function select_all()
{
	var elems = document.getElementsByName('CHK');
	for(var i=0;i<elems.length;i++)	{
		elems[i].checked=true;
	}
}

function deselect_all()
{
	var elems = document.getElementsByName('CHK');
	for(var i=0;i<elems.length;i++)	{
		if(elems[i].disabled==false)
			elems[i].checked=false;
	}
}

function fn()
{
	var elems = document.getElementsByName('CHK');
	var mdata = "";
	for(var i=0;i<elems.length;i++)	{
		if(elems[i].checked && elems[i].disabled==false)
			mdata =  mdata + elems[i].value + "|";
	}
	if(mdata.length>0) {
		mdata = mdata.substring(0,mdata.length-1);
		mdata = "|" + mdata;
	}
	mdata = "DATA" + mdata;
	mdata = mdata.replace(/&QUOTE;/g,"'");
	<%
		String field=request.getParameter("textFieldNames");
		String ftask=request.getParameter("task");
		out.print("parent.document.forms[0].elements['"+field+"'].value=mdata;");
		out.print("parent.document.forms[0].elements['task'].value='"+ftask+"';");
	%>
	parent.document.forms[0].submit();
	parent.lookupClose();
}



	function lookupSelected(val,fldnames){
		
		var valTokens = val.split( "," );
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
</script>
</html>
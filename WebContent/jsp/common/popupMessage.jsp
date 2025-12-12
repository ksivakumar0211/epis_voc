

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>


<html>
<script src="<%=request.getContextPath()%>/js/PopupMessage.js"></script>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>
<%
	String v_them = "";
model.util.SessionInfo sesInfo = 
	(model.util.SessionInfo)request.getSession().getAttribute("sessionInfo");
//model.sa.user.UserEBean1 usrInfo =sesInfo.getUserInfo();
model.systemAdministration.master.user.UserEBean usrInfo =sesInfo.getUserInfo();

v_them=usrInfo.getTheme();
if(v_them==null || v_them.length()<=0)
	v_them="them_1";

java.util.ArrayList popMsgLst = (java.util.ArrayList)request.getSession().getAttribute("POPUP_MESSAGE");
String popMsgType= (String)request.getSession().getAttribute("POPUP_MESSAGE_TYPE");

request.getSession().setAttribute("POPUP_MESSAGE",null);//AB
request.getSession().setAttribute("POPUP_MESSAGE_TYPE",null);//AB

String set=(String)request.getSession().getAttribute("POPUP_CONFIRM_BOX");//Subhajit Basak Added this function :Dated :19/11/2012 :Starts
String task =(String)request.getSession().getAttribute("TASK");
System.out.println(" set:"+ set);
if(set==null)
{
	set="";
}//Subhajit Basak Added this function :Dated :19/11/2012 :End

%>
<link href="<%=request.getContextPath()%>/css/<%=v_them%>/common.css"
	rel="stylesheet" type="text/css">
<body class="popupMessageBGColor" >
<%
if(popMsgLst!=null && popMsgLst.size()>0){
%>
<table width=100%>
	<tr>
		<td width=100>
<%
			if(popMsgType!=null && popMsgType.equals("ERR")){
%>
        	<img src="<%=request.getContextPath()%>/image/<%=v_them%>/error_icon.PNG" alt="Close" title="Close" />
<%
			}else if(popMsgType!=null && popMsgType.equals("SUCC")){
%>
            	<img src="<%=request.getContextPath()%>/image/<%=v_them%>/success_icon.PNG" alt="Close" title="Close" />
<%
		    }else if(popMsgType!=null && popMsgType.equals("INFO")){ 
%>    
            	<img src="<%=request.getContextPath()%>/image/<%=v_them%>/information_icon.PNG" alt="Close" title="Close" />   	
<%
		    }else if(popMsgType!=null && popMsgType.equals("LEFT")){ 
%>    
            	<img src="<%=request.getContextPath()%>/image/<%=v_them%>/information_icon.PNG" alt="Close" title="Close" />   	
<%
			}
%>				

		</td>

		<td>
		   <table>
<%
		       for(int x=0;x<popMsgLst.size();x++) {
		           String s = (String)popMsgLst.get(x);
%>
		     <%		     if(popMsgType!=null && popMsgType.equals("LEFT")){ %>
 				<tr><td align="left">
<%		     }   else  { %>
		     <tr><td align="center">
<%		     } %>
		     <span class="popupMessageTextStyle">
  			  <%=s %>
  			  </span>
  			</td></tr>
  			  <%}%>
  			</table>
		</td>
	</tr>
	<% 
	  if(set.equals("_CONFIRM_BOX"))//Subhajit Basak Added this function :Dated :19/11/2012:start
	  {
		  request.getSession().setAttribute("POPUP_CONFIRM_BOX", "");
	%>
	
	 <tr >   
	   
	    <td colspan=2 align=center >
			   <input type="Submit" value='Yes' onclick="yesSubmit();">
			   <input type=button value='No' onclick=window.parent.popupMessageClose()> 
	    </td>
	    <td><input id="task" name="task" type="hidden" value='<%=task%>'> </td>
	 </tr>
	
	
	<%
	  }
	  else if(set.equals("_STEP_BOX"))//SOUMITA CHANDA Added this function :Dated :12/09/2018:start
      {
          request.getSession().setAttribute("POPUP_CONFIRM_BOX", "");
          %>
          <tr>
              <td colspan=2 align=center>
                  <input type=button value='OK' onclick="yesSubmit();">
              </td>
              <td><input id="task" name="task" type="hidden" value='<%=task%>'> </td>
          </tr>
          
      <%
      }//SOUMITA CHANDA Added this function :Dated :12/09/2018:end
	  else
	  {
	%>
	
	<tr><td colspan=2 align=center><input type=button value='OK' onclick=window.parent.popupMessageClose()></td></tr>
	<%
	  }//Subhajit Basak Added this function :Dated :19/11/2012:end
	%>
</table>
<%
}else{
%>
  NO Message To Disply
<%
}

// in fire fox this page is submitted twice
// to handle this situation---
// ***********************************************************************************

//System.out.println("aaaa");
String ua = request.getHeader( "User-Agent" );
boolean isFirefox = ( ua != null && ua.indexOf( "Firefox/" ) != -1 );
boolean isMSIE = ( ua != null && ua.indexOf( "MSIE" ) != -1 );
response.setHeader( "Vary", "User-Agent" );
if(isFirefox){
	//System.out.println("aaaa Fire Fox");
	if(request.getSession().getAttribute("POPUP_MESSAGE_INVOKE_COUNT")!=null){
		//System.out.println("aaaa Fire Fox 2");
		request.getSession().setAttribute("POPUP_MESSAGE",null);//AB: need to remove
		request.getSession().setAttribute("POPUP_MESSAGE_TYPE",null);//AB: need to remove
		request.getSession().setAttribute("POPUP_MESSAGE_INVOKE_COUNT",null);
	}else{
		//System.out.println("aaaa Fire Fox 1");
		request.getSession().setAttribute("POPUP_MESSAGE_INVOKE_COUNT","1");
	}

}else{
	//System.out.println("aaaa others");
	request.getSession().setAttribute("POPUP_MESSAGE",null);//AB: need to remove
	request.getSession().setAttribute("POPUP_MESSAGE_TYPE",null);//AB: need to remove
}


%>
</body>

<script type="text/javascript"> //Subhajit Basak Added this function :Dated :19/11/2012
function yesSubmit()
{
	
	//
	var task = document.getElementById('task').value;
	//alert(task);
	var selfUrl = unescape(parent.window.location.pathname);  // alert(selfUrl);  
	selfUrl=selfUrl+"?task="+task;
	//alert(selfUrl);
	//parent.location.reload(true);      
	parent.window.location.replace(selfUrl);      
	parent.window.location.href = selfUrl; 
	window.parent.popupMessageClose();
	//window.location.reload(true);
}


</script>
</html>

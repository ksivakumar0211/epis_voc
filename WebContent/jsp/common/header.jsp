<%@page import="controller.util.ControllerUtil"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
	<%@page errorPage="sessionOutErrorPage.jsp" %>

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<%
  out.print("<script>var contextPath = '"+ request.getContextPath() +"'</script>");
%>

<script type="text/javascript">


var berthCodesInHeader = 
//['FJ','SBI','BNOI','BNOII','BNOIII','BNOIV','BNOV','BNOVI','BNOVIIA','BNOVIII','BNOIX','CJI','OJ','CJII','OTP'];
["FJ","SBI","I","II","III","IV","V","VI","VII","VIII","IX","CJI","OJ","CJII","OR"];

function setShowGrid()
{
	for(var i=0;i<$('.fancyTable').length;i++){
		var id = $('.fancyTable')[i].getAttribute('id');
		if(id!=null && id.indexOf('show_tbl_')==0)
			$('#'+id).fixedHeaderTable({ altClass: 'odd',footer: true });
	}
}
var tabberOptions = {'onClick':function(){
	setTimeout('setShowGrid()',100);	
}};
</script>

<script src="<%=request.getContextPath()%>/js/lookup.js"></script>
<script src="<%=request.getContextPath()%>/js/common.js"></script>
<script src="<%=request.getContextPath()%>/js/calendar.js"></script>
<script src="<%=request.getContextPath()%>/js/PopupMessage.js"></script>
<script src="<%=request.getContextPath()%>/js/tabber.js"></script>
<script src="<%=request.getContextPath()%>/js/date.js"></script>

<script src="<%=request.getContextPath()%>/js/jquery-1.7.2.js"></script>
<script src="<%=request.getContextPath()%>/js/jquery.fixedheadertable.js"></script>
<link href="<%=request.getContextPath()%>/css/fixedheadertable/960.css" rel="stylesheet" media="screen" />
<link href="<%=request.getContextPath()%>/css/fixedheadertable/myTheme.css" rel="stylesheet" media="screen" />
<link href="<%=request.getContextPath()%>/css/fixedheadertable/defaultTheme.css" rel="stylesheet" media="screen" />

<style type="text/css">@media print{  body * { visibility:hidden; }  #section_to_print, #section_to_print * {  visibility:visible; }   #section_to_print {  position:absolute;  left:0;  top:0;} }</style>	
<style type="text/css">@media screen{ #section_to_print, #section_to_print * {  display:none; }}</style>	



<style type="text/css">
.handPointer {cursor:pointer}
</style>
<%
	

Object obPageName=ControllerUtil.getPageName(request);
String strpageName="";
if(obPageName!=null)
	strpageName=(String)obPageName;

String v_them = "";
model.util.SessionInfo sesInfo = controller.util.ControllerUtil.getSessionInfo(request);
model.systemAdministration.master.user.UserEBean usrInfo =sesInfo.getUserInfo();
String agentAddEditSuccessMessage = (String)request.getAttribute("_AGENT_ADD_EDIT_SUCC_MESSAGE");
String agentAddEditErrorMessage = (String)request.getAttribute("_AGENT_ADD_EDIT_ERR_MESSAGE");

String usrNm = usrInfo.getUser_name();
String selectedZoneName = usrInfo.getSelectedZoneName();

v_them=usrInfo.getTheme();
if(v_them==null || v_them.length()<=0)
	v_them="them_1";
//int messNum=usrInfo.getNumberOfMessage();
int messNum=3;

 /*if(agentAddEditSuccessMessage == null && agentAddEditErrorMessage == null){
		if(usrInfo.getAgent_cd()==null || 
		  (usrInfo.getAgent_status()!=null && (!usrInfo.getAgent_status().equalsIgnoreCase("A")))
		  )
		{
	
		ControllerUtil.enableViewMode(request);
		//request.setAttribute("IS_AGENT_APPLIED_AND_APPROVED",false);
		ControllerUtil.setPageErrorMessage(request,"First Apply For Agent and get it Approved and Loggin Again...");
		}
 }*/

//Object obPageErrMsg=request.getAttribute("pageErrMsg");
//Object obPageSuccMsg=request.getAttribute("pageSuccMsg");

Object obPageErrMsg=ControllerUtil.getPageErrorMessage(request,response);
Object obPageSuccMsg=ControllerUtil.getPageSuccessMessage(request,response);

String pageErrMsg="",pageSuccMsg="";
if(obPageErrMsg!=null)
   pageErrMsg=(String)obPageErrMsg;
if(obPageSuccMsg!=null)
   pageSuccMsg=(String)obPageSuccMsg;
%>
<link href="<%=request.getContextPath()%>/css/tabber.css"
	rel="stylesheet" type="text/css">	
<link href="<%=request.getContextPath()%>/css/calendar.css"
	rel="stylesheet" type="text/css">	
<link href="<%=request.getContextPath()%>/css/<%=v_them%>/common.css"
	rel="stylesheet" type="text/css">
<link href="<%=request.getContextPath()%>/css/basic.css"
	rel="stylesheet" type="text/css">	
<div>
<table width="100%" align="center">
<tr><td>
	<table height="10%" width="100%" align="right"
		bgcolor="#A8BEDB" cellpadding="0" cellspacing="0">
		<tr>
			<td align="left" width="33%" >
				<font color="blue" size="2" class="welcomeText"> <span ondblclick="showServerLog()">Welcome</span>  <%= usrNm%></font>
			</td>
			<td align="center" width="33%">
				<font color="blue" size="2" class="welcomeText">Zone: <%= selectedZoneName %></font>
			</td>
			
			 <td align="right">
			    <!-- 
			    <img class="handPointer" src="<%=request.getContextPath()%>/image/<%=v_them%>/Home-icon.png" onclick="reloadParentPage();" title="Home"/>
			 	<img class="handPointer" src="<%=request.getContextPath()%>/image/<%=v_them%>/refresh-icon.png" onclick="window.location.reload(true);" title="Refresh"/>
			     -->
			 	<a href="javascript:reloadParentPage()" class="welcomeText">Home</a>&nbsp;&nbsp;			
			 	<a href="javascript:window.location.reload(true);" class="welcomeText">Refresh</a>&nbsp;&nbsp;			
			 	<a href="LoginAction.action?task=logOut" class="welcomeText">Logout</a>&nbsp;&nbsp;&nbsp;&nbsp;			
			 </td>
		</tr>
	</table>
</td></tr>
<tr><td>
	<table width="100%" >
    <tr>
    	<td align=center>
    	    <%
    	    	String[] bcAry = strpageName.split("[.]");
    	     	String bcrum = bcAry[bcAry.length-1];
    	       	if(bcAry.length>1){
    	       		bcrum=bcAry[bcAry.length-2]+" >> " + bcrum;
    	       	}
    	    %>
     		<span class="pageLabel"><b><%=bcrum %></b></span>    	
	 	</td>
	</tr>
	
	 <%   if(obPageErrMsg!=null && obPageSuccMsg!=null){%>
	         <tr> 
	      <td align="center" >
	         <span class="pageSuccMsg"><%=pageSuccMsg %></span>  
	         <span class="pageErrMsg"><%=pageErrMsg %></span>
	      </td>
	   	  
	        </tr>
	<%   }else{ %>

	 <%  if(obPageErrMsg!=null){%>
	         <tr> 
	<%		 out.print("<td  align=\"center\" class=\"pageErrMsg\">"+pageErrMsg+"</td>");%>
	        </tr>
	<%   }	 
	     else if(obPageSuccMsg!=null){ 
		 %>
		 <tr> 
		 <%
		  out.print("<td align=\"center\" class=\"pageSuccMsg\">"+pageSuccMsg+"</td>");
	    %>
	    </tr>
	    <%	 
	 }
	}
	 %>


	 </table> 
</td></tr>
</table>
</div>
<div id="dhtmltooltip"></div>
<script> 
<%
Object tabIndex = request.getAttribute("SYS_TAB_ACTIVE_TAB");
if(	tabIndex!=null){
	out.println( "setTab('tabberidx',"+(String)tabIndex+");" );
}
%>

function reloadParentPage() {
	//parent.window.location.reload(true);// NOT WORKING IN FFOX
	var selfUrl = unescape(parent.window.location.pathname);     
	parent.location.reload(true);      
	parent.window.location.replace(selfUrl);      
	parent.window.location.href = selfUrl; 
} 

// Purpose:For Mouse Over Function in TextBox : Starts//
// E.G: <s:textfield onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" name="bean.vessel_name" size="30" maxlength="35"/> //
// Use onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"
var offsetxpoint=-60; //Customize x offset of tooltip
var offsetypoint=20 ;//Customize y offset of tooltip
var ie=document.all;
var ns6=document.getElementById && !document.all;
var enabletip=false;
if (ie||ns6)
var tipobj=document.all? document.all["dhtmltooltip"] : document.getElementById? document.getElementById("dhtmltooltip") : "";

function ietruebody(){
return (document.compatMode && document.compatMode!="BackCompat")? document.documentElement : document.body;
}

function showTextToolTip(thetext, thewidth){

if(thetext!='')
	{
		thecolor='#ffe';
		if (ns6||ie){
		if (typeof thewidth!="undefined") tipobj.style.width=thewidth+"px";
		if (typeof thecolor!="undefined" && thecolor!="") tipobj.style.backgroundColor=thecolor;
		tipobj.innerHTML=thetext;
		enabletip=true;
		return false;
		}
	}
}

function positiontip(e){
if (enabletip){
var curX=(ns6)?e.pageX : event.clientX+ietruebody().scrollLeft;
var curY=(ns6)?e.pageY : event.clientY+ietruebody().scrollTop;
//Find out how close the mouse is to the corner of the window
var rightedge=ie&&!window.opera? ietruebody().clientWidth-event.clientX-offsetxpoint : window.innerWidth-e.clientX-offsetxpoint-20;
var bottomedge=ie&&!window.opera? ietruebody().clientHeight-event.clientY-offsetypoint : window.innerHeight-e.clientY-offsetypoint-20;

var leftedge=(offsetxpoint<0)? offsetxpoint*(-1) : -1000

//if the horizontal distance isn't enough to accomodate the width of the context menu
if (rightedge<tipobj.offsetWidth)
//move the horizontal position of the menu to the left by it's width
tipobj.style.left=ie? ietruebody().scrollLeft+event.clientX-tipobj.offsetWidth+"px" : window.pageXOffset+e.clientX-tipobj.offsetWidth+"px";
else if (curX<leftedge)
tipobj.style.left="5px";
else
//position the horizontal position of the menu where the mouse is positioned
tipobj.style.left=curX+offsetxpoint+"px";

//same concept with the vertical position
if (bottomedge<tipobj.offsetHeight)
tipobj.style.top=ie? ietruebody().scrollTop+event.clientY-tipobj.offsetHeight-offsetypoint+"px" : window.pageYOffset+e.clientY-tipobj.offsetHeight-offsetypoint+"px";
else
tipobj.style.top=curY+offsetypoint+"px";
tipobj.style.visibility="visible";
}
}

function hideTextToolTip(){
if (ns6||ie){
enabletip=false;
tipobj.style.visibility="hidden";
tipobj.style.left="-1000px";
tipobj.style.backgroundColor='';
tipobj.style.width='';
}
}

document.onmousemove=positiontip;
// Purpose:For Mouse Over Function in TextBox : Ends //

$(document).ready(function() {
	var sp = document.getElementById('section_to_print');
	if(sp!=null){
	//	var r=confirm("Do you want to print?")
	//	if (r==true){
			window.print();
	//	}
	}
});

function showServerLog(){
	<%
	try{
		String paths = this.getServletContext().getRealPath(".");
		String path = 
		paths.substring(0,paths.indexOf("server")+7)+
		paths.substring( paths.indexOf("server")+7,  paths.indexOf("\\", paths.indexOf("server")+8))+
		"\\log\\server.log";
		out.print("var path = '"+path.replaceAll("\\\\","/") +"'");
	}catch(Exception e){}
	%>
	$.post("LoginAction.action", { task: "getLog", PATH: path, LINES: 500 },
		function(log) {
		log_popUp(log);
		}
	);
}	

</script>



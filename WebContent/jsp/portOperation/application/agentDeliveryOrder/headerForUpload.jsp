<%@page import="controller.util.ControllerUtil"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>



<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<script src="<%=request.getContextPath()%>/js/lookup.js"></script>
<script src="<%=request.getContextPath()%>/js/common.js"></script>
<script src="<%=request.getContextPath()%>/js/calendar.js"></script>
<script src="<%=request.getContextPath()%>/js/PopupMessage.js"></script>
<script src="<%=request.getContextPath()%>/js/tabber.js"></script>

<%
	out.print("<script>var contextPath = '"+ request.getContextPath() +"'</script>");
	
	Object obPageName=ControllerUtil.getPageName(request);
	String strpageName="";
	if(obPageName!=null)
		strpageName=(String)obPageName;
	
	String v_them = "";
	model.util.SessionInfo sesInfo = 
		(model.util.SessionInfo)request.getSession().getAttribute("sessionInfo");
	model.systemAdministration.master.user.UserEBean usrInfo =sesInfo.getUserInfo();
	
	String usrNm = usrInfo.getUser_name();
	
	v_them=usrInfo.getTheme();
	if(v_them==null || v_them.length()<=0)
		v_them="them_1";
	//int messNum=usrInfo.getNumberOfMessage();
	int messNum=3;
	
	Object obPageErrMsg=request.getAttribute("pageErrMsg");
	Object obPageSuccMsg=request.getAttribute("pageSuccMsg");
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
		background="<%=request.getContextPath()%>/image/<%=v_them%>/header_shed2.bmp"
		bgcolor="" cellpadding="0" cellspacing="0">
		<tr>
			<td align="left"><font color="blue" size="2" class="welcomeText"> Hi <%= usrNm%></font>
			</td>
				<%-- 
			<td align="right">
				<%if(messNum >0){ %> 
						<font class="pendingJobYES" size="3"> 
				<% 
				}else{
				%> 
						<font class="pendingJobNO" size="2"> 
				<% }%> 
						You Have <%= messNum%> Pending job </font>
			</td>
			<td align="right">
				<img src="<%=request.getContextPath()%>/image/<%=v_them%>/home-16.gif" />
				<img src="<%=request.getContextPath()%>/image/<%=v_them%>/back.gif" onclick="history.back()"/>
				</td>
			--%>
			<td align="right">
			    <img class="handPointer" src="<%=request.getContextPath()%>/image/<%=v_them%>/Home-icon.png" onclick="reloadParentPage();" title="Home"/>
			 	<img class="handPointer" src="<%=request.getContextPath()%>/image/<%=v_them%>/refresh-icon.png" onclick="window.location.reload(true);" title="Refresh"/>
			 	<a href="LoginAction.action?task=namLogOut"><span class="logoutText">Logout</span></a>			
			 </td>
				
		</tr>
	</table>
</td></tr>
<tr><td>
	<table width="100%">
    <tr>
    	<td>
     		<span class="pageLabel"><%=strpageName %></span>
	 	</td>
	</tr>
	
	 </table> 
</td></tr>
</table>
<br>
</div>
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
</script>
<%@page import="java.util.Collections"%>
<%@page import="java.util.ArrayList"%>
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
java.util.ArrayList listPageErrMsg = (java.util.ArrayList)request.getAttribute("pageErrMsgList");

String pageErrMsg="",pageSuccMsg="",pageErrMsgList="";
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
<div style="height:200px;overflow: auto;">
<table width="100%" align="center">

<tr><td>
	<table width="100%">
    <tr> 
	<td>
	
	
	 <% 
	
	 
	 if(obPageErrMsg!=null){ out.print("<td  align=\"left\" class=\"pageErrMsg\">"+pageErrMsg+"</td>");}
	 out.println("<table>");
	 if(listPageErrMsg != null){
		 for(int i = 0;i<listPageErrMsg.size();i++){
			 pageErrMsg = (String)listPageErrMsg.get(i);
			
			 out.println("<tr>");
			 out.print("<td  align=\"left\" class=\"pageErrMsg\">"+pageErrMsg+"</td>");
			 out.println("</tr>");
			 
		 }
		
	 }
 //   if(obPageSuccMsg!=null){ out.print("<td align=\"left\" class=\"pageSuccMsg\">"+pageSuccMsg+"</td>");}
	 out.println("</table>");
	
	
	 %>
	
	
	 </td>
	 </tr>
	 </table> 
</td></tr>
</table>
</div>
<br>
<jsp:include page="/jsp/common/footer.jsp"  />
</div>

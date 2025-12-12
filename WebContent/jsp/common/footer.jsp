<%@page import="controller.util.ControllerUtil"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
	<%@ page import="java.util.*,java.text.*"%>



<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<script src="<%=request.getContextPath()%>/js/lookup.js"></script>
<script src="<%=request.getContextPath()%>/js/common.js"></script>
<script src="<%=request.getContextPath()%>/js/calendar.js"></script>
<script src="<%=request.getContextPath()%>/js/PopupMessage.js"></script>
<script src="<%=request.getContextPath()%>/js/tabber.js"></script>
<%
	out.print("<script>var isPageViewModeEnabled = '"+ request.getAttribute("_PAGE_VIEW_MODE_ENABLED") +"'</script>");
Object isPageViewModeEnabled = request.getAttribute("_PAGE_VIEW_MODE_ENABLED");
Object obPageName=ControllerUtil.getPageName(request);
String strpageName="";
if(obPageName!=null)
	strpageName=(String)obPageName;

String v_them = "";
model.util.SessionInfo sesInfo = 
	(model.util.SessionInfo)request.getSession().getAttribute("sessionInfo");
//model.sa.user.UserEBean1 usrInfo =sesInfo.getUserInfo();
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
	obPageErrMsg=(String)obPageErrMsg;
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
		
<div class="footer" >
<table width="100%" align="center" >
<tr><td>
	<table height="15%" width="100%" align="right"
		background="<%=request.getContextPath()%>/image/<%=v_them%>/header_shed2.bmp"
		bgcolor="" cellpadding="0" cellspacing="0">
		<tr>
		  <td align="left"><font color="blue" size="2" class="welcomeText"> Created and Maintained By:&nbsp &copy; Data-Core India &reg; 2006-<%=Calendar.getInstance().get(Calendar.YEAR)%></font>
			</td>
		</tr>
	</table>
</td></tr>
<tr><td>

</td></tr>
</table>
<br>
<br>
</div>
<% if(isPageViewModeEnabled != null && ((String)isPageViewModeEnabled).equals("true")){ %>
<script> changeInputsR();</script>
<%} %>
<script>
changeButtonStyleClass();
function changeButtonStyleClass()
{
	var els = document.getElementsByTagName('input');
	var lookup='b_';
	var searchButton='search_';
	var clearButton='clear_';
	for(var i=0;i<els.length;i++ )
	{
	    if(els[i].type=='button'|| els[i].type=='submit' )
	    {
	    	var elsId=els[i].id;
	    	if(els[i].className=='' && elsId.indexOf(lookup) == -1 && elsId.indexOf(searchButton) == -1 && elsId.indexOf(clearButton) == -1  && els[i].value != '...')
	    		els[i].className='button_example';
	    }
	    //alert(els[i]);
	}
}
</script>

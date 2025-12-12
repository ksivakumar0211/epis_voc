<%@page import="controller.util.ControllerUtil"%>
<%@ page import="java.util.*,java.text.*"%>
<%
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

<%
model.util.SessionInfo sesInfo = controller.util.ControllerUtil.getSessionInfo(request);
model.systemAdministration.master.user.UserEBean usrInfo =sesInfo.getUserInfo();
String agentAddEditSuccessMessage = (String)request.getAttribute("_AGENT_ADD_EDIT_SUCC_MESSAGE");
String agentAddEditErrorMessage = (String)request.getAttribute("_AGENT_ADD_EDIT_ERR_MESSAGE");
String usrNm = usrInfo.getUser_name();
String selectedZoneName = usrInfo.getSelectedZoneName();
String v_them=usrInfo.getTheme();
if(v_them==null || v_them.length()<=0)v_them="them_1";
%>
<html>
<head>
	<link href="<%=request.getContextPath()%>/css/<%=v_them%>/common.css" rel="stylesheet" type="text/css">
</head>
<body marginwidth="0px" marginheight="0px" style="margin:0px;padding:0px" >
<table style= "padding:0px;margin:0px;margin-top:2px;cellspacing:0px;cellpadding:0px;height:10px;width:100%;text-align:right" background="<%=request.getContextPath()%>/image/<%=v_them%>/header_shed2.bmp" >
		<tr>
			<td align="left">
				<font size="2" class="welcomeText"> Welcome  <%= usrNm%></font>
			</td>
			<td align="center">
				<font size="2" class="welcomeText">Zone: <%= selectedZoneName %></font>
			</td>
			 <td align="right">
			    <img class="handPointer" src="<%=request.getContextPath()%>/image/<%=v_them%>/Home-icon.png" onclick="reloadParentPage();" title="Home"/>
			 	<img class="handPointer" src="<%=request.getContextPath()%>/image/<%=v_them%>/refresh-icon.png" onclick="window.location.reload(true);" title="Refresh"/>
			 	<a href="LoginAction.action?task=logOut"><span class="logoutText">Logout</span></a>			
			 </td>
		</tr>
</table> 
<form id=frm action="/birtweb/frameset" method="post" target=repFrm>
	<input  type='hidden' name='__title' value=' '>
	<%
		@SuppressWarnings("unchecked")	
		java.util.Enumeration<String> parameterList = request.getParameterNames();
		while( parameterList.hasMoreElements() )
		{
			String name = parameterList.nextElement().toString();
			String value = request.getParameter( name );
			if(name.equals("__report"))value="epis_voc/"+value;
			out.println("<input type='hidden' name='"+name+"'  value='"+value+"'>");
		}
	%>
</form>

<iframe id='repFrm' name='repFrm' style='border-color: white; overflow: auto; position: absolute; top: 25px; left: 0%; width: 100%; height:90%;' src=''></iframe>
			
<script type="text/javascript">

function genFormDate(prefix,sufix){
	var mthNames = ["Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec"];
	var formObj = document.getElementById( "frm" );
	var oParams = formObj.elements;
	for(var i=0;i<oParams.length;i++){
		 if(oParams[i].value!=null && oParams[i].value.length==10){
		        try{
		            
		        	var da = oParams[i].value.split("-");
		        	var dv = mthNames[da[1]-1]+" " + da[0] + ", " + da[2];
		        	if(prefix=="" && sufix==""){
		        		oParams[i].value = dv;
		        	}
		        	else{
			        	var paramd = document.createElement( "INPUT" );
			            paramd.type = "HIDDEN";
			            paramd.name= prefix+oParams[i].name+sufix;
			            paramd.value= dv;
			            formObj.appendChild( paramd );
		        	}
		        }
		        catch(e){ alert(e); }
		    }
	}
}
genFormDate('','_date');
document.getElementById( 'frm' ).submit();
</script>
</body>
</html>
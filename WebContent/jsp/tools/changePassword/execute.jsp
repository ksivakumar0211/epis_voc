<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
		<link rel="shortcut icon"
			href="<%=request.getContextPath()%>/favicon.ico">
		<link rel="icon" href="<%=request.getContextPath()%>/favicon.ico"
			type="image/ico">

<title>ePIS VOC</title>
	</head>
	<body>
		<jsp:include page="/jsp/common/header.jsp" />
		<s:form action="ChangePasswordAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="changePasswordSave" />
			<s:hidden name="pk" value="" />		
			
			<div align="center" >
				<div align="left" style="width:99%" id="tabberidx" class="tabber">
				
					<!-- *** User Details Tab Starts Here *** -->
					<div class="tabbertab" style="height:300px;overflow:auto">
						
						<!-- Header PK Filed - Start -->
					    <s:hidden name="bean.user_id" />					    
					    <!-- Header PK Filed - End -->
					    
					    <!-- Header Filed - Start -->
					    <s:hidden name="bean.active_flag" />					    
					    <!-- Header Filed - End -->
					    	
						<H2>User Details</H2>
						<table>			
							<!-- R1 Start -->
							<tr>
								<td><g:Fieldlabel text="User Type" /></td>
								<td>					
									<s:select name="bean.ext_int_flag" label="User Type"
										list="extIntFlagDesc" listKey="key" listValue="value" headerKey="I"
										disabled="true"
									/>
									<s:hidden name="bean.ext_int_flag" />
								</td>
							</tr>
							<!-- R1 End -->	
						
							<!-- R2 Start -->
							<tr>
								<td><g:Fieldlabel text="User Name" isRequired="true" /></td>
								<td>
									<s:fielderror fieldName="bean.user_name" /> 
									<s:textfield name="bean.user_name" size="35" maxlength="100" readonly="true" cssClass="readOnlyTextBox"/> 
									<s:hidden name="bean.employee_roll" />
								</td>								
							</tr>
							<!-- R2 End -->
							
							<!-- R3 Start -->
							<tr>
								<td><g:Fieldlabel text="Login ID" isRequired="true" /></td>
								<td>
								    <s:fielderror fieldName="bean.login_id" /> 
								    <s:textfield name="bean.login_id" size="35" maxlength="20" readonly="true" cssClass="readOnlyTextBox" />
								</td>
							</tr>
							<!-- R3 End -->
							
							<!-- R4 Start -->
							<tr>
								<td><g:Fieldlabel text="Old Password" isRequired="true" /></td>
								<td>
								    <s:fielderror fieldName="bean.oldPassword" /> 
								    <s:password name="bean.oldPassword" size="35" maxlength="200" />								    
								</td>
							</tr>
							<!-- R4 End -->
							
							<!-- R5 Start -->
							<tr>
								<td><g:Fieldlabel text="New Password" isRequired="true" /></td>
								<td>
								    <s:fielderror fieldName="bean.login_password" /> 
								    <s:password name="bean.login_password" size="35" maxlength="200" onKeyUp="checkPassword(this.value)" />
								    <g:Fieldlabel text="(Minimum Six alphanumeric characters.)" />
								    <div id="prog_bar">									     
									</div>	
								</td>
							</tr>
							<!-- R5 End -->
							
							<!-- R6 Start -->
							<tr>
								<td><g:Fieldlabel text="Re-enter New Password" isRequired="true" /></td>
								<td>
								    <s:fielderror fieldName="bean.reEnterLoginPassword" /> 
								    <s:password name="bean.reEnterLoginPassword" size="35" maxlength="200" />
								</td>
							</tr>
							<!-- R6 End -->
							
							<!-- R7 Start -->
							<tr>
								<td><g:Fieldlabel text="Email ID" isRequired="false"/></td>
								<td>
								    <s:fielderror fieldName="bean.email_id" /> 
								    <s:textfield name="bean.email_id" size="35" maxlength="100" />
								</td>
							</tr>
							<!-- R7 End -->
							
							<!-- R8 Start -->
							<tr>
								<td><div style='display:none'><g:Fieldlabel text="Theme" /></div></td>
								<td><div style='display:none'>					
									<s:select name="bean.theme" label="Theme"
										list="themeDesc" listKey="key" listValue="value" headerKey="them_1"
									/></div>
								</td>
							</tr>
							<!-- R8 End -->
						</table>
					</div>
					<!-- *** User Details Tab Ends Here *** -->
					
					<!-- *** Zone Details Tab Starts Here *** -->					    
					<div class="tabbertab" style="height:300px;overflow:auto">
					
						<!-- Detail (Zone) PK Filed - Start -->
						<s:hidden name="selectedUserDetailZoneEBean.user_id" />
						<s:hidden name="selectedUserDetailZoneEBean.zone_id" />						    
						<!-- Detail (Zone) PK Filed - End -->
						<H2>Zone Details</H2>						
						
						<g:Grid tableLabel="Zone List"
						    fieldNames="zoneDesc,defaultZoneDesc"
							columnNames="Zone,Default Zone"
							columnLengths="10,10"
							hyperLinkdField="" primaryKeys="zone_id"
							actionName="ChangePasswordAction.action" task="onGridClickForZoneOnEditPage" 
							gridID="zone_grid_id"
					        tableHeightInPx="250"
						/>	
	
					</div>
				</div>
			</div>
			<table width=100% >
				<tr>
					<%-- <td align=right><g:SubmitButton buttonId="tools.changePassword.execute.save" buttonLabel="Save"/></td> --%>
					<td align=center colspan="4">
						<input type="submit" value="Save" />
					</td>
				</tr>			
			</table>			
			<%
				String userNameEqualsPassword = (String)request.getSession().getAttribute("LOGINID_EQUALS_PASSWORD");
				if(!(userNameEqualsPassword.equals("true")))
				{	
			%>
				<g:PopupMessage height="100" width="60" top="70" left="140"/>
			<%
				}
				else
				{
			%> 
				<g:PopupMessage height="100" width="60" top="70" left="320"/>
			<%
				}
			%>
		</s:form>
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>
	<script>
		magicDiv("bean.ext_int_flag",false,"Z","userDetails_div");	
		
		function extIntFlagChanged()
		{			
			magicDiv("bean.ext_int_flag",false,"Z","userDetails_div");
			
			var extIntFlg = document.forms[0].elements['bean.ext_int_flag'].value;
						
			if(extIntFlg == 'E')
			{
				document.forms[0].elements['bean.user_name'].value = '';
				document.forms[0].elements['bean.user_name'].readOnly = false;
				document.forms[0].elements['bean.user_name'].className = '';
				document.forms[0].elements['bean.employee_roll'].value = '';
			}
			else
			{
				document.forms[0].elements['bean.user_name'].value = '';
				document.forms[0].elements['bean.user_name'].readOnly = true;
				document.forms[0].elements['bean.user_name'].className = 'readOnlyTextBox';
				document.forms[0].elements['bean.employee_roll'].value = '';
			}
		}
		
		/* The following code block Checks Password Strength - Start */
		function checkPassword(x)
		{
			var level = 0;
			var p1 = /[a-z]/;
			var p2 = /[A-Z]/;
			var p3 = /[0-9]/;
			var p4 = /[\!\@\#\$\%\^\&\*\(\)\-\_\=\+\[\{\]\}\|\\\;\:\'\"\,\<\.\>\/\?\`\~]/;
			
			if(x.length>=8)
		    	level++;
		 	if(p1.test(x))
		    	level++;
		  	if(p2.test(x))
		    	level++;
		  	if(p3.test(x))
		    	level++;
		  	if(p4.test(x))
		    	level++;
		  	prog_bar(level,0,5,224,5,"#0066FF","#99FFFF");
		}
		function prog_bar(cur_val,min_val,max_val,width,height,border,fill)
		{
			var str = "",res = 0;
			if(cur_val>=min_val && cur_val<=max_val)
			{
				if(min_val<max_val)
				{
			    	res = ((cur_val-min_val)/(max_val-min_val))*100;
					res = Math.floor(res);
			  	}
			  	else
			  	{
			    	res = 0;
			  	}
		}
		else
		{
			res = 0;
		}
			if(res<=40)
				fill = "#FF0000";
			else if(res<=80)
				fill = "#FFFF00";
			else
				fill = "#00FF00";
			
			str = str + "<div style=\"border:"+border+" solid thin; width:"+width+"px; height:"+height+"px;\">";
			str = str + "<div style=\"background-color:"+fill+"; width:"+res+"%; height:"+height+"px;\">";
			str = str + "</div></div>";
			
			if(res<=40)
				str = str + "Weak";
			else if(res<=60)
				str = str + "Good";
			else if(res<=80)
				str = str + "Strong";
			else
				str = str + "Excellent";
			
			document.getElementById("prog_bar").innerHTML = str;
		}
		/* The following code block Checks Password Strength - End */
	</script>
</html>
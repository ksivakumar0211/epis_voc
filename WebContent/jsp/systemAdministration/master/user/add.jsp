<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
	</head>
	<body>
		<jsp:include page="/jsp/common/header.jsp" />
		<s:form action="UserAction"  method="POST">
		
			<s:hidden name="task" value="addSave" />
			<s:hidden name="pk" value="" />		
			<s:hidden name="lpk" value="" />
			
			<div align="center" >
				<div align="left" style="width:99%" id="tabberidx" class="tabber">
				
					<!-- *** User Details Tab Starts Here *** -->
					<div class="tabbertab" style="height:300px;overflow:auto">
						<H2>User Details</H2>
						<table>		
							<!-- R1 Start -->
							<tr>
								<td><g:Fieldlabel text="User Type" /></td>
								<td>					
									<s:select name="bean.ext_int_flag" label="User Type"
										list="extIntFlagDesc" listKey="key" listValue="value" headerKey="I"
										onchange="extIntFlagChanged()"
									/>
								</td>
							</tr>
							<!-- R1 End -->	
								
							<!-- R2 Start -->
							<tr>
								<td><g:Fieldlabel text="User Name" isRequired="true" /></td>
								<td>
									
										<s:fielderror fieldName="bean.user_name" />										
										<s:textfield name="bean.user_name" size="35" maxlength="100" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>										
										<s:hidden name="bean.employeeRollOrAgentCd" />
																		    
										<g:Lookup 
											  lookupID="lookup_userName"											  
									          fieldNames="userName,employeeRollOrAgentCd,designation_name,designation_id"									          
											  columnNames="'+lbls+'"											 
										      textFieldNames="bean.user_name,bean.employeeRollOrAgentCd,bean.designation_name,bean.designation_id"
										      actionName="UserAction.action" task="lookupUserName" 
											  lookupTitle="User Name"
										      height="200"
										      width="500"											      
										      
										      paramFieldNames="User Type"
										      paramLists="bean.ext_int_flag"										     
										/>
								</td>
							</tr>
							<tr >
							<td ><div id="visible"><g:Fieldlabel text="Designation" isRequired="false" /></div></td>
							<td ><div id="visible1"><s:textfield name="bean.designation_name" size="35" maxlength="100" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>										
								<s:hidden name="bean.designation_id" /></div></td>
							</tr>
							
							<!-- R2 End -->
							
							<!-- R3 Start -->
							<tr>
								<td><g:Fieldlabel text="Login ID" isRequired="true" /></td>
								<td>
								    <s:fielderror fieldName="bean.login_id" /> 
								    <!-- Achintya Start - 01032013 
	    			   					 Type of Change: Login ID should be editable 
	    			   					 Change Request given by: Nirmal Da  -->
	    			   				<!-- 
	    			   				<s:textfield name="bean.login_id" size="35" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
	    			   				 -->
								    <s:textfield name="bean.login_id" size="35" maxlength="20" />
								    <!-- Achintya End - 01032013 -->
								</td>
							</tr>
							<!-- R3 End -->
							
							<!-- R4 Start -->
							<tr>
								<td><g:Fieldlabel text="Password" isRequired="true" /></td>
								<td>
								    <s:fielderror fieldName="bean.login_password" /> 
								    <s:password name="bean.login_password" size="35" maxlength="200" onKeyUp="checkPassword(this.value)" />
								    <g:Fieldlabel text="(Minimum Six alphanumeric characters.)" />
								    <div id="prog_bar">									     
									</div>								   
								</td>
								
							</tr>
							<!-- R4 End -->
							
							<!-- R5 Start -->
							<tr>
								<td><g:Fieldlabel text="Re-enter Password" isRequired="true" /></td>
								<td>
								    <s:fielderror fieldName="bean.reEnterLoginPassword" /> 
								    <s:password name="bean.reEnterLoginPassword" size="35" maxlength="200" />
								</td>
							</tr>
							<!-- R5 End -->
							
							<!-- R6 Start -->
							<tr>
								<td><g:Fieldlabel text="Email ID" isRequired="false" /></td>
								<td>
								    <s:fielderror fieldName="bean.email_id" /> 
								    <s:textfield name="bean.email_id" size="35" maxlength="100" />
								</td>
							</tr>
							<!-- R6 End -->
							
							<!-- R7 Start -->
							<tr>
								<td><g:Fieldlabel text="Theme" /></td>
								<td>					
									<s:select name="bean.theme" label="Theme"
										list="themeDesc" listKey="key" listValue="value" headerKey="them_1"
									/>
								</td>
							</tr>
							<!-- R7 End -->				
						</table>
					</div>
					<!-- *** User Details Tab Ends Here *** -->
					
					<!-- *** Zone Details Tab Starts Here *** -->
					<div class="tabbertab" style="height:300px;overflow:auto">
						<H2>Zone Details</H2>						
						<table>
							<!-- D1R1 Start -->
							<tr>
								<td><g:Fieldlabel text="Zone" isRequired="true" /></td>
								<td width="300">
									<s:fielderror fieldName="selectedUserDetailZoneEBean.zone_id" />
									<s:textfield name="selectedUserDetailZoneEBean.zoneDesc" size="25" readonly="true"
										         cssClass="readOnlyTextBox" />
									
									<s:hidden name="selectedUserDetailZoneEBean.zone_id"/>
										         
									<g:Lookup 
											  lookupID="lookup_zones"
									          fieldNames="zone,zone_id"
											  columnNames="Zone"
										      textFieldNames="selectedUserDetailZoneEBean.zoneDesc,selectedUserDetailZoneEBean.zone_id"
										      actionName="UserAction.action" task="lookupZones" 
											  lookupTitle="zones"
										      height="200"
										      width="230"
									/>
								</td>
								
								<td><g:Fieldlabel text="Default Zone" /></td>
								<td>					
									<s:select name="selectedUserDetailZoneEBean.default_zone" label="Default Zone"
										list="defaultZoneDesc" listKey="key" listValue="value" headerKey="Y"
									/>
								</td>
							</tr>
							<!-- D1R1 End -->							
						</table>
						
						<table width="100%">
							<tr>
							 	<td align="right">
							 		<g:MultiEntryButton task="onOkClickForZoneOnAddPage" buttonId="systemAdministration.master.user.add.zone.ok" buttonLabel="OK" gridID="zone_grid_id" />
								</td>
						 	</tr>	 
						</table>
	
						<g:Grid tableLabel="Zone List"
						    fieldNames="zoneDesc,defaultZoneDesc"
							columnNames="Zone,Default Zone"
							columnLengths="10,10"
							hyperLinkdField="zoneDesc" primaryKeys="zone_id"
							actionName="UserAction.action" task="onGridClickForZoneOnAddPage" 
							gridID="zone_grid_id"
					        tableHeightInPx="190"
						/>	
	
					</div>
				</div>
			</div>
			<table width=100% >
				<tr>
					<td align=right><g:SubmitButton buttonId="systemAdministration.master.user.add.save" buttonLabel="Save"/></td>
				</tr>		
				<tr>
					<td align="right">			     
						<g:QuickLink text="Back to User Show" 
				                 task="show" />	          
					</td>
				</tr>
			</table>			
			<g:PopupMessage height="100" width="40" top="70" left="140"/> 
		</s:form>
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>
	<script>
	    var lbls = 'User Name,Employee Roll,Designation';
	    /* This function invokes after closing the LOV(s). */
	    function afterLookup(lookupID)
	    {	
	    	if(lookupID == 'lookup_userName')
	    	{	
	    		var extIntFlg = document.forms[0].elements['bean.ext_int_flag'].value;
	    		
	    		if(extIntFlg == 'I')
	    		{
	    			document.forms[0].elements['bean.login_id'].value = document.forms[0].elements['bean.employeeRollOrAgentCd'].value;
	    			
	    			/* Achintya Start - 01032013 
	    			   Type of Change: Login ID should be editable 
	    			   Change Request given by: Nirmal Da */
	    			/* document.forms[0].elements['bean.login_id'].readOnly = true;
					document.forms[0].elements['bean.login_id'].className = 'readOnlyTextBox'; */
					/* Achintya End - 01032013 */
	    		}
	    		else
	    		{
	    			document.forms[0].elements['bean.login_id'].value = '';
	    			document.forms[0].elements['bean.login_id'].readOnly = false;
					document.forms[0].elements['bean.login_id'].className = '';
	    		}
	    				
	    	}
	    }
	    
	    /* This function invokes after closing the LOV(s)by Clicking on the Close Button. */
		function afterLookupCancel(lookupID){
			document.forms[0].elements['bean.login_id'].value = '';
		}
		
		function extIntFlagChanged()
		{			
			/* magicDiv("bean.ext_int_flag",false,"Z","userDetails_div"); */
			
			var extIntFlg = document.forms[0].elements['bean.ext_int_flag'].value; 
			var trId1=document.getElementById('visible');
			var trId2=document.getElementById('visible1');
						
			document.forms[0].elements['bean.user_name'].value = '';
			document.forms[0].elements['bean.employeeRollOrAgentCd'].value = '';
			document.forms[0].elements['bean.login_id'].value = '';
			
			if(extIntFlg == 'E')
			{
				lbls = 'User Name';
				trId1.style.display='none';
				trId2.style.display='none';
				document.forms[0].elements['bean.login_id'].readOnly = false;
				document.forms[0].elements['bean.login_id'].className = '';
			}
			else
			{
				lbls = 'User Name,Employee Roll,Designation';
				trId1.style.display='inline-block';
				trId2.style.display='inline-block';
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
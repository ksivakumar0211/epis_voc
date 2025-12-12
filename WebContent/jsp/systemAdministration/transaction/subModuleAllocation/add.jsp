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
		<s:form action="SubModuleAllocationAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="addSave" />
			<s:hidden name="pk" value="" />		
			
			<table>								
				<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="User Name" isRequired="true" /></td>
					<td width="500px">
						<s:fielderror fieldName="bean.user_id" /> 
						<s:textfield name="bean.loginId" size="20" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>
						<s:textfield name="bean.userName" size="35" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>
						
						<s:hidden name="bean.user_id" />
						
						<g:Lookup 
							lookupID="lookup_user"
							fieldNames="login_id,user_name,user_id"
							columnNames="Login ID,User Name"
							textFieldNames="bean.loginId,bean.userName,bean.user_id"
							actionName="SubModuleAllocationAction.action" task="lookupUser" 
							lookupTitle="User"
							height="200"
							width="500"											     
						/>	
					</td>
				
					<td><g:Fieldlabel text="Module" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.module_id" /> 
						<s:textfield name="bean.moduleDesc" size="30" readonly="true" cssClass="readOnlyTextBox" />
						
						<s:hidden name="bean.module_id" />
						
						<g:Lookup 
							lookupID="lookup_module"
							fieldNames="english,module_id"
							columnNames="Module"
							textFieldNames="bean.moduleDesc,bean.module_id"
							actionName="SubModuleAllocationAction.action" task="lookupModule" 
							lookupTitle="Module"
							paramFieldNames="User Name"
							paramLists="bean.user_id"
							height="200"
							width="270"											     
						/>	
					</td>
				</tr>
				<!-- R1 End -->
				
				
				<!-- R2 Start -->
				<tr>
					<td><g:Fieldlabel text="Sub Module" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.parentpageid" /> 
						<s:textfield name="bean.subModuleDesc" size="30" readonly="true" cssClass="readOnlyTextBox" />
						
						<s:hidden name="bean.parentpageid" />
						
						<g:Lookup 
							lookupID="lookup_subModule"
							fieldNames="english,pageid"
							columnNames="Module"
							textFieldNames="bean.subModuleDesc,bean.parentpageid"
							actionName="SubModuleAllocationAction.action" task="lookupSubModule" 
							lookupTitle="Sub Module"
														
							paramFieldNames="User Name,Module"
							paramLists="bean.user_id,bean.module_id"
							
							height="200"
							width="270"											     
						/>	
					</td>
				<!-- R2 End -->
				<tr>
					<td>
						<!-- 
							This Empty Column is used here to Create a tiny gap between the text filed and Save Button 
						-->
					</td>
				</tr>			
				<tr>
					
					<td colspan="6" align="right">
						<g:SubmitButton buttonId="systemAdministration.transaction.subModuleAllocation.add.save" buttonLabel="Save" />
					</td>
				</tr>
			</table>
		</s:form>
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Sub Module Allocation Show" 
				                 task="show" />	          
				</td>
			</tr>
		</table>
		
		<g:Grid tableLabel="User Sub Module Allocation:"
		    fieldNames="loginId,userName,moduleDesc,subModuleDesc"
			columnNames="Login ID,User Name,Module,Sub Module"
			columnLengths="20,20,20,20"
			hyperLinkdField="" primaryKeys="user_id,module_id,parentpageid"
			actionName="SubModuleAllocationAction.action" task=""
			tableHeightInPx="345"
		 />
			
		<jsp:include page="/jsp/common/footer.jsp"  />
	</body>
</html>
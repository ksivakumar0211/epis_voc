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
		<s:form action="UserRoleAllocationAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="allocateDeallocateSave" />
			<s:hidden name="pk" value="" />	
			<s:hidden name="lpk" value="" />		
			
			<table>							
				<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="Role" isRequired="true" /></td>
					<td width="500px">
						<s:fielderror fieldName="bean.role_id" />
						<s:textfield name="bean.roleDesc" size="35" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>
						
						<s:hidden name="bean.role_id" />
						
						<g:Lookup 
							lookupID="lookup_role"
							fieldNames="role_desc,role_id"
							columnNames="Role"
							textFieldNames="bean.roleDesc,bean.role_id"
							actionName="UserRoleAllocationAction.action" task="lookupRole" 
							lookupTitle="Role"
							height="200"
							width="500"											     
						/>	
					</td>
					
					<td>
					<g:MultiLookup
							lookupID="lookup_user"
						    fieldNames="login_id,employee_roll,user_name,designation_name,user_id"
							columnNames="Login ID,Employee Role,User Name,Designation"
							actionName="UserRoleAllocationAction.action" task="multiLookupUser" 
							lookupTitle="User"
							height="300"
							width="800"
							buttonLabel="User List"
							primaryKeys="login_id,employee_roll,user_name,designation_name,user_id"
							
							paramFieldNames="Role"
							paramLists="bean.role_id"							
						/>
					</td>
				 </tr>
				
			</table>
			
			<g:Grid tableLabel="User List: "
				fieldNames="loginID,userName"
				columnNames="Login ID,User Name"
				columnLengths="10,10"
				hyperLinkdField="" primaryKeys="userid,role_id"
				actionName="UserRoleAllocationAction.action" task="" 
				gridID="user_grid_id"
				tableHeightInPx="300"
				
				deleteLinkAccessID="systemAdministration.transaction.userRoleAllocation.allocateOrDeallocate.delete"
				deleteLink="UserRoleAllocationAction.action"
				deleteLinkTask="delete"
				deleteLinkToolTip="Click to Delete this User"
				deleteLinkConfirmationMsg="Sure To Delete?"
				
				
			/>	
			
			<table width=100% >
				<tr>
					<td align=right><g:SubmitButton buttonId="systemAdministration.transaction.userRoleAllocation.allocateOrDeallocate.save" buttonLabel="Save"/></td>
				</tr>	
			</table>	
		</s:form>		
		<jsp:include page="/jsp/common/footer.jsp"  />
		
		
		<script>
		
		function afterLookup(lookupID)
		{
			if(lookupID=='lookup_role'){
				document.forms[0].elements['task'].value='populateUsers';	
				document.forms[0].submit();
			}
		}
		
		</script>
		
	</body>
</html>
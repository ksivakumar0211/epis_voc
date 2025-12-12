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
		<s:form action="UserRightsAllocationAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="showAccessKeys" />
			<s:hidden name="pk" value="" />		
			
			<table>								
				<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="User Name" isRequired="true" /></td>
					<td width="500px">
						<s:fielderror fieldName="bean.userid" /> 
						<s:textfield name="bean.loginId" size="20" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>
						<s:textfield name="bean.userName" size="35" readonly="true" cssClass="readOnlyTextBox" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>
						
						<s:hidden name="bean.userid" />
						
						<g:Lookup 
							lookupID="lookup_user"
							fieldNames="login_id,user_name,user_id"
							columnNames="Login ID,User Name"
							textFieldNames="bean.loginId,bean.userName,bean.userid,bean.moduleDesc,bean.moduleId,bean.subModuleDesc,bean.subModuleId,bean.pageName,bean.pageId"
							actionName="UserRightsAllocationAction.action" task="lookupUser" 
							lookupTitle="User"
							height="200"
							width="500"											     
						/>	
					</td>
				
					<td><g:Fieldlabel text="Module" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.moduleId" /> 
						<s:textfield name="bean.moduleDesc" size="35" readonly="true" cssClass="readOnlyTextBox" />
						
						<s:hidden name="bean.moduleId" />
						
						<g:Lookup 
							lookupID="lookup_module"
							fieldNames="english,module_id"
							columnNames="Module"
							textFieldNames="bean.moduleDesc,bean.moduleId,bean.subModuleDesc,bean.subModuleId,bean.pageName,bean.pageId"
							actionName="UserRightsAllocationAction.action" task="lookupModule" 
							lookupTitle="Module"
							paramFieldNames="User Name"
							paramLists="bean.userid"
							height="200"
							width="270"											     
						/>	
					</td>
				</tr>
				
				<tr>
					<td><g:Fieldlabel text="Sub Module" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.subModuleId" /> 
						<s:textfield name="bean.subModuleDesc" size="35" readonly="true" cssClass="readOnlyTextBox" />
						
						<s:hidden name="bean.subModuleId" />
						
						<g:Lookup 
							lookupID="lookup_subModule"
							fieldNames="english,pageid"
							columnNames="Module"
							textFieldNames="bean.subModuleDesc,bean.subModuleId,bean.pageName,bean.pageId"
							actionName="UserRightsAllocationAction.action" task="lookupSubModule" 
							lookupTitle="Sub Module"
							
							paramFieldNames="User Name,Module"
							paramLists="bean.userid,bean.moduleId"
							
							height="200"
							width="270"											     
						/>	
					</td>
					
					<td><g:Fieldlabel text="Page" isRequired="true" /></td>
					<td colspan="4">
						<s:fielderror fieldName="bean.pageId" /> 
						<s:textfield name="bean.pageName" size="35" readonly="true" cssClass="readOnlyTextBox" />
						
						<s:hidden name="bean.pageId" />
						<s:hidden name="parentPageDesc" />
						<s:hidden name="pageName" />
						<%--
						<g:Lookup 
							lookupID="lookup_page"
							fieldNames="parentPageDesc,english,pageid,pageNameWithParentPageDesc"
							columnNames="Parent Page,Page"
							textFieldNames="parentPageDesc,pageName,bean.pageId,bean.pageName"
							actionName="UserRightsAllocationAction.action" task="lookupPage" 
							lookupTitle="Page"
                            paramFieldNames="User Name,Module,Sub Module"
                            paramLists="bean.userid,bean.moduleId,bean.subModuleId"						
							height="200"
							width="350"											     
						/>	
						 --%>
						 
						<g:Lookup 
							lookupID="lookup_page"
							fieldNames="english,pageid"
							columnNames="Page"
							textFieldNames="bean.pageName,bean.pageId"
							actionName="UserRightsAllocationAction.action" task="lookupPage" 
							lookupTitle="Page"
                            paramFieldNames="User Name,Module,Sub Module"
                            paramLists="bean.userid,bean.moduleId,bean.subModuleId"						
							height="200"
							width="350"											     
						/>	
					</td>
				</tr>
			</table>
			<g:PopupMessage height="110" width="40" top="70" left="140"/> 
		</s:form>
		<br>
		<br>
		
		<g:Grid tableLabel="User Rights Allocation:"
		    fieldNames="access_key_desc,grantAccessKeyStatus"
			columnNames="Access Key,Grant"
			columnLengths="52,5"
			hyperLinkdField="" primaryKeys="access_key,userId,srlNo,userName,module_id,moduleDesc,paramPageID,pageDesc,loginId,subModuleId,subModuleDesc"
			actionName="UserRightsAllocationAction.action" task=""
			
			searchPageResultName="allocateOrDeallocate"
			
			extraHyperLinks="UserRightsAllocationAction.action,allocateUserRights,Allocate,Are You sure to Allocate?,systemAdministration.transaction.userRightsAllocation.allocateOrDeallocate.allocateHyperLink,Click to Allocate||UserRightsAllocationAction.action,deAllocateUserRights,De-allocate,Are You sure to De-allocate?,systemAdministration.transaction.userRightsAllocation.allocateOrDeallocate.deAllocateHyperLink,Click to De-allocate"
			extraHyperLinksWidth="8"
			extraHyperLinksColumnConditions="grantAccessKeyStatus,Yes||grantAccessKeyStatus,No"
			
			conditionalFormatting="grantAccessKeyStatus:SEE,Yes,,Green@SEE,No,,Red"
			
			tableHeightInPx="350"
		 />
			
		<jsp:include page="/jsp/common/footer.jsp"  />
	</body>
	<script>

		/* This function invokes after closing the LOV(s). */
		function afterLookup(lookupID)
		{    
			var userId = document.forms[0].elements['bean.userid'].value;
			var moduleId = document.forms[0].elements['bean.moduleId'].value;
			var pageId = document.forms[0].elements['bean.pageId'].value;
			
			if(pageId != '' && lookupID=="lookup_page")
				document.forms[0].submit();
			else if(moduleId != '' && lookupID=="lookup_module")
				document.forms[0].submit();			
			else if(userId != '' && lookupID=="lookup_user")
				document.forms[0].submit();
			//Code Added on 07-12-2012
			else if(userId != '' && lookupID=="lookup_subModule")
				document.forms[0].submit();
			
		}
		/* This function invokes after closing the LOV(s)by Clicking on the Close Button. */
		function afterLookupCancel(lookupID){
			document.forms[0].submit();
		}	
	</script>
</html>
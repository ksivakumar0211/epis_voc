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
		<s:form action="PageAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="editSave" />
			<s:hidden name="pk" value="" />		
			
			<table>			
			
				<!-- Hidden Field (PK) - Start -->
				<s:hidden name="bean.pageid" />
				<!-- Hidden Field (PK) - End -->
				
				<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="Module" isRequired="true" /></td>
					<td width="400px">
						<s:fielderror fieldName="bean.module_id" /> 
						<s:textfield name="bean.moduleDesc" size="35" readonly="true" cssClass="readOnlyTextBox" /> 
						
						<s:hidden name="bean.module_id" />
						
						<g:Lookup 
							lookupID="lookup_module"
							fieldNames="english,module_id"
							columnNames="Module Name"
							textFieldNames="bean.moduleDesc,bean.module_id,bean.parentPageDesc,bean.parentpageid"
							actionName="PageAction.action" task="lookupModule" 
							lookupTitle="Module"
							height="200"
							width="270"											     
						/>	
					</td>
					
					<td><g:Fieldlabel text="Parent Page"  /></td>
					<td>
					    <s:fielderror fieldName="bean.parentpageid" /> 
					    <s:textfield name="bean.parentPageDesc" size="50" readonly="true" cssClass="readOnlyTextBox" />
					    <s:hidden name="bean.parentpageid" />
					    
					    <s:hidden name="parentPageDesc" />
						<s:hidden name="pageName" />
					    
					    <g:Lookup 
							lookupID="lookup_parentPage"
							fieldNames="parentPageDesc,english,pageid,pageNameWithParentPageDesc"
							columnNames="Parent Page,Page"
							textFieldNames="parentPageDesc,pageName,bean.parentpageid,bean.parentPageDesc"
							actionName="PageAction.action" task="lookupParentPage" 
							lookupTitle="Page"
							paramFieldNames="Module"
							paramLists="bean.module_id"							
							height="200"
							width="350"											     
						/>
					</td>	
				</tr>
				<!-- R1 End -->
				
				<!-- R2 Start -->
				<tr>
					<td><g:Fieldlabel text="Menu Order" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.morder" /> 
						<s:textfield name="bean.morder" size="10" maxlength="10" cssClass="rightToLeft" />
					</td>
					
					<td><g:Fieldlabel text="Page Name" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.english" /> 
						<s:textfield name="bean.english" size="35" maxlength="200" />
					</td>
				</tr>
				<!-- R2 End -->
				
				<!-- R3 Start -->
				<tr>
					<td><g:Fieldlabel text="Page URL" /></td>
					<td>
						<s:fielderror fieldName="bean.pageurl" /> 
						<s:textfield name="bean.pageurl" size="60" maxlength="100" />
					</td>
					
					<td><g:Fieldlabel text="Access Key" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.access_key" /> 
						<s:textfield name="bean.accessKeyDesc" size="60" readonly="true" cssClass="readOnlyTextBox" />
						<s:hidden name="bean.access_key" />
						
						<g:Lookup 
							lookupID="lookup_accessKey"
							fieldNames="access_key_desc,access_key"
							columnNames="Access Key"
							textFieldNames="bean.accessKeyDesc,bean.access_key"
							actionName="PageAction.action" task="lookupAccessKey" 
							lookupTitle="Access Key"
							paramFieldNames="Module"
							paramLists="bean.module_id"							
							height="200"
							width="500"											     
						/>
					</td>
				</tr>
				<!-- R3 End -->
			
				<tr>
					<td colspan="6" align="right">
						<g:SubmitButton buttonId="systemAdministration.master.page.edit.save" buttonLabel="Save" />
					</td>
				</tr>
			</table>
		</s:form>
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Page Show" 
				                 task="show" />	          
				</td>
			</tr>
		</table>			
		<jsp:include page="/jsp/common/footer.jsp"  />
	</body>
</html>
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
		<s:form action="AccessKeyAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="editSave" />
			<s:hidden name="pk" value="" />		
			
			<table>			
			
				<!-- Hidden Fileds - Start -->
				<s:hidden name="bean.master_id" />				
				<!-- Hidden Fileds - End -->		
								
				<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="Module" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.module_id" /> 
						<s:textfield name="bean.moduleDesc" size="30" readonly="true" cssClass="readOnlyTextBox" />
						
						<s:hidden name="bean.module_id" />
						
						<g:Lookup 
							lookupID="lookup_module"
							fieldNames="english,module_id"
							columnNames="Module Name"
							textFieldNames="bean.moduleDesc,bean.module_id,bean.parentPageDesc,bean.parentPageID,bean.pageDesc,bean.pageid"
							actionName="AccessKeyAction.action" task="lookupModule" 
							lookupTitle="Module"
							height="200"
							width="270"											     
						/>	
					</td>
				</tr>
				<!-- R1 End -->
				
				<!-- R2 Start -->
				<tr>
					<td><g:Fieldlabel text="Parent Page" /></td>
					<td>
						<s:fielderror fieldName="bean.parentPageID" /> 
						<s:textfield name="bean.parentPageDesc" size="30" readonly="true" cssClass="readOnlyTextBox" />
						
						<s:hidden name="bean.parentPageID" />
						
						<g:Lookup 
							lookupID="lookup_parentPage"
							fieldNames="english,pageid"
							columnNames="Page Name"
							textFieldNames="bean.parentPageDesc,bean.parentPageID,bean.pageDesc,bean.pageid"
							actionName="AccessKeyAction.action" task="lookupParentPage" 
							lookupTitle="Parent Page"
							paramFieldNames="Module"
							paramLists="bean.module_id"
							height="200"
							width="270"											     
						/>	
					</td>
				</tr>
				<!-- R2 End -->
				
				<!-- R3 Start -->
				<tr>
					<td><g:Fieldlabel text="Page" /></td>
					<td>
						<s:fielderror fieldName="bean.pageid" /> 
						<s:textfield name="bean.pageDesc" size="30" readonly="true" cssClass="readOnlyTextBox" />
						
						<s:hidden name="bean.pageid" />
						
						<g:Lookup 
							lookupID="lookup_page"
							fieldNames="english,pageid"
							columnNames="Page Name"
							textFieldNames="bean.pageDesc,bean.pageid"
							actionName="AccessKeyAction.action" task="lookupPage" 
							lookupTitle="Page"
							paramFieldNames="Parent Page,"
							paramLists="bean.parentPageID,bean.module_id"
							height="200"
							width="270"											     
						/>	
					</td>
				</tr>
				<!-- R3 End -->
				
				
				<!-- R2 Start -->
				<tr>
					<td><g:Fieldlabel text="Access Key" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.access_key" /> 
						<s:textfield name="bean.access_key" size="100" maxlength="100" readonly="true" cssClass="readOnlyTextBox" />
					</td>
				</tr>
				<!-- R2 End -->
				
				<!-- R3 Start -->
				<tr>
					<td><g:Fieldlabel text="Access Key Description" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.access_key_desc" /> 
						<s:textfield name="bean.access_key_desc" size="100" maxlength="200" />
					</td>
				</tr>
				<!-- R3 End -->
				
				<tr>
					<td colspan="6" align="right">
						<g:SubmitButton buttonId="systemAdministration.master.accessKey.edit.save" buttonLabel="Save" />
					</td>
				</tr>
			</table>
		</s:form>
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Access Key Show" 
				                 task="show" />	          
				</td>
			</tr>
		</table>
		
			
		<jsp:include page="/jsp/common/footer.jsp"  />
	</body>
</html>
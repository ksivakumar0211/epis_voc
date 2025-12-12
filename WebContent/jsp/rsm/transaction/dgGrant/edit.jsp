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
	
	<s:form action="DGGrantAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" /><s:hidden name="lpk" value="" />		
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<s:fielderror fieldName="bean.vcn" /> 
				<s:hidden name="bean.is_loaded" />
				<s:hidden name="bean.is_unloaded" />
				<s:hidden name="bean.is_shifted_to_storage" />
				
				<td><g:Fieldlabel text="VCN" isRequired="true" /></td>
				<td width="350">
					<s:textfield name="bean.vcn" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
				
				<td><g:Fieldlabel text="Activated" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.active_notification" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
			
			</tr>
			
			<tr>
				
				<td><g:Fieldlabel text="UN No" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.imdg_un_no" size="30" maxlength="200" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
				
				<td><g:Fieldlabel text="Type" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.import_or_export" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
				
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="PCS-Consignment" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.ca_code_pcs" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
			
				<td><g:Fieldlabel text="Agent-Consignment" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.ca_code_agent" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
			</tr>
			
			<tr>
						
				<td><g:Fieldlabel text="Grant Status" isRequired="false" /></td>
				<td width="350">
						<s:select name="bean.grant_permission" label="Grant Status"
								list="activeStatusList" listKey="key" listValue="value" headerKey=""
								headerValue="select"  onchange="magicDiv('bean.grant_permission','','','grant status')"
						/>
				</td>
				
				<td><g:Fieldlabel text="DG Location" isRequired="false" /></td>
				<td><s:textfield name="bean.location_name" size="20" maxlength="100" readonly="true" cssClass="readOnlyTextBox" /></td>
			</tr>
			
			<!-- R1 End -->
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="rsm.transaction.dgGrant.edit.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	
		
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Grant DG Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>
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
	<s:form action="TermsConditionAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />		
		
		<table>			
			<!-- R1 Start -->
			<tr>
			<td><g:Fieldlabel text="Terms & Condition Code" isRequired="true" /></td>
				<td width="350">
					<s:textfield name="bean.terms_condt_cd" size="12" readonly="true"
						         cssClass="readOnlyTextBox"/>
				</td>
				
				<td><g:Fieldlabel text="Service Type" isRequired="true"/></td>
				<td width = "210">
					<s:textfield name="bean.service_type_desc" size="20" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.service_type_cd"/>
					<!-- g:Lookup 
							  lookupID="lookupService"
					          fieldNames="service_type_desc,service_type_cd"
							  columnNames="Service"
						      textFieldNames="bean.service_type_desc,bean.service_type_cd"
						      actionName="TermsConditionAction.action" task="lookUpService" 
							  lookupTitle="Service Type"
						      height="200"
						      width="270"
					/-->
				</td>
				<td><g:Fieldlabel text="Vessel Type"/></td>
				<td width = "210">
					<s:textfield name="bean.vsl_type_name" size="20" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.vsl_type_cd"/>
					<!-- g:Lookup 
							  lookupID="lookupService"
					          fieldNames="service_type_desc,service_type_cd"
							  columnNames="Service"
						      textFieldNames="bean.service_type_desc,bean.service_type_cd"
						      actionName="TermsConditionAction.action" task="lookUpService" 
							  lookupTitle="Service Type"
						      height="200"
						      width="270"
					/-->
				</td>
				</tr>
				<!-- R1 End -->
				<!-- R2 Start -->
				<tr>
				<td><g:Fieldlabel text="Terms & Condition Detail" isRequired="true" /></td>
				<td>
				    <s:fielderror fieldName="bean.terms_condt_detail" /> 
				    <s:textarea name="bean.terms_condt_detail" cols="25" />
				</td>
				
				<td><g:Fieldlabel text="Active" /></td>
				<td>
					<s:select name="bean.del_flag" label="Active"
						list="delFlagDesc" listKey="key" listValue="value" headerKey="N"
					/>
				</td>	
			</tr>
			
			<!-- R2 End -->
			
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="vessel.master.termsCondition.edit.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Terms & Condition Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>
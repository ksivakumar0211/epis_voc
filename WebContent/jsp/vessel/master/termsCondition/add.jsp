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
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />		
		
		<table>			
			<!-- R1 Start -->
			<tr>	
				
				<td><g:Fieldlabel text="Service Type" isRequired="true"/></td>
				<td width = "210">
				<s:fielderror fieldName="bean.service_type_cd" /> 
					<s:textfield name="bean.service_type_desc" size="20" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.service_type_cd"/>
					<g:Lookup 
							  lookupID="lookupServiceType"
					          fieldNames="service_type_desc,service_type_cd"
							  columnNames="Service Type"
						      textFieldNames="bean.service_type_desc,bean.service_type_cd"
						      actionName="TermsConditionAction.action" task="lookUpServiceType" 
							  lookupTitle="Service Type" 
						      height="300"
						      width="370"
					/>
				</td>
				<td><g:Fieldlabel text="Vessel Type"/></td>
				<td width = "210">
					<s:textfield name="bean.vsl_type_name" size="20" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.vsl_type_cd"/>
					<g:Lookup 
							  lookupID="lookupService"
					          fieldNames="vsl_type_name,vsl_type_cd"
							  columnNames="Vessel Type"
						      textFieldNames="bean.vsl_type_name,bean.vsl_type_cd"
						      actionName="TermsConditionAction.action" task="lookUpVesselType" 
							  lookupTitle="Vessel Type"
						      height="300"
						      width="400"
					/>
				</td>
				</tr><tr>
				<td><g:Fieldlabel text="Terms & Condition Detail" isRequired="true" /></td>
				<td>
				    <s:fielderror fieldName="bean.terms_condt_detail" /> 
				    <s:textarea name="bean.terms_condt_detail" cols="25"/>
				</td>	
			</tr>
			<!-- R1 End -->
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="vessel.master.termsCondition.add.save" buttonLabel="Save" />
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
	
	<g:Grid tableLabel="Terms & Condition added by this user after his/her last login"
	    fieldNames="terms_condt_detail,service_type_desc,delFlagDesc"
		columnNames="Terms & Condition Detail,Service Type,Active"
		columnLengths="20,20,10"
		hyperLinkdField="terms_condt_detail" primaryKeys="terms_condt_cd"
		actionName="TermsConditionAction.action" task="edit" />
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>
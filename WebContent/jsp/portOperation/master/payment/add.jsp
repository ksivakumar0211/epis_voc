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
	<s:form action="PaymentAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />
		<table>			
			<!-- R1 Start -->
			<tr>
				<td width="150"><g:Fieldlabel text="Charge Description" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.chrge_desc" /> 
					<s:textfield name="bean.chrge_desc" size="35" maxlength="100"/> 
				</td>
				
				<td width="100"><g:Fieldlabel text="Charge Base" isRequired="false" /></td>
				<td width="150">
				    <s:fielderror fieldName="bean.chrge_base" /> 
				    <s:textfield name="bean.chrge_base" size="22" maxlength="21" cssClass="rightToLeft" />
				</td>
			</tr>
			<!-- R2 Start -->
			<tr>
				<td width="150"><g:Fieldlabel text="Charge Percentage" isRequired="false" /></td>
				<td width="150">
				    <s:fielderror fieldName="bean.chrge_percent" /> 
				    <s:textfield name="bean.chrge_percent" size="10" maxlength="6" cssClass="rightToLeft" />
				    <g:Fieldlabel text=" % " isRequired="false" />
				</td>
				
				<td width="100"><g:Fieldlabel text="Upper Limit" isRequired="false" /></td>
				<td width="150">
				    <s:fielderror fieldName="bean.upper_limit" /> 
				    <s:textfield name="bean.upper_limit" size="16" maxlength="15" cssClass="rightToLeft" />
				</td>
			</tr>
			<!-- R3 Start -->
			<tr>
				<td width="150"><g:Fieldlabel text="Lower Limit" isRequired="false" /></td>
				<td width="150">
				    <s:fielderror fieldName="bean.lower_limit" /> 
				    <s:textfield name="bean.lower_limit" size="16" maxlength="15" cssClass="rightToLeft" />
				</td>
				
				<td width="150"><g:Fieldlabel text="Effect From Date" isRequired="true" /></td>
				<td width="150">
					<s:fielderror fieldName="bean.effect_from_dt_s" />
					<s:textfield name="bean.effect_from_dt_s" size="12" readonly="true"
						         cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.effect_from_dt_s',false,'dd-mm-yyyy')">
				</td>
			</tr>
			<!-- R4 Start -->
			<tr>
				<td width="150"><g:Fieldlabel text="Service Id" isRequired="false" /></td>
				<td width = "150">
					<s:fielderror fieldName="bean.service_id" /> 					
					<s:textfield name="bean.service_id" size="15" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<!--<s:hidden name="bean.service_id"/>-->				
					<g:Lookup 
							  lookupID="lookUpService"
					          fieldNames="service_cd,service_desc"
							  columnNames="Service Id,Service Description"
						      textFieldNames="bean.service_id,bean.service_desc"
						      actionName="PaymentAction.action" task="lookUpService" 
							  lookupTitle="Service"
						      height="250"
						      width="350"
					/>
				</td>
			
				<td width="150"><g:Fieldlabel text="Service Description" isRequired="false" /></td>
				<td width="150">
				    <s:fielderror fieldName="bean.service_desc" /> 
				    <s:textfield name="bean.service_desc" size="30" maxlength="10" readonly="true"
						         cssClass="readOnlyTextBox"/>
				</td>
			 </tr>
			 <!-- R5 Start -->
			 <tr>
				<td width="150"><g:Fieldlabel text="GL Account" isRequired="false" /></td>
				<td width="150">
				    <s:fielderror fieldName="bean.gl_account" /> 
				    <s:textfield name="bean.gl_account" size="10" maxlength="10" />
				</td>	
			 
				<td width="100"><g:Fieldlabel text="Fiscal Year" isRequired="false" /></td>
				<td width="150">
				    <s:fielderror fieldName="bean.fiscal_year" /> 
				    <s:textfield name="bean.fiscal_year" size="10" maxlength="10" />
				</td>
			 </tr>
			 <!-- R6 Start -->
			 <tr>
				<td width="150"><g:Fieldlabel text="Cost Center" isRequired="false" /></td>
				<td width="150">
				    <s:fielderror fieldName="bean.cost_center" /> 
				    <s:textfield name="bean.cost_center" size="10" maxlength="10" />
				</td>	
			 
				<td width="150"><g:Fieldlabel text="Company Code" isRequired="false" /></td>
				<td width="150">
				    <s:fielderror fieldName="bean.company_code" /> 
				    <s:textfield name="bean.company_code" size="10" maxlength="10" />
				</td>
			</tr>
			<!-- R1 End company_code-->
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="portOperation.master.payment.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Payment Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Payment added by this user after his/her last login"
	    fieldNames="chrge_desc,chrge_base,chrge_percent,upper_limit,lower_limit,effect_from_dt_s,service_desc,gl_account,fiscal_year,cost_center,company_code,delFlagDesc"
		columnNames="Charge Description,Charge Base,Charge %,Upper Limit,Lower Limit,Effect From Date,Service Description,GL A/c,Fiscal Yr.,Cost Center,Company Code,Active"
		columnLengths="10,18,7,13,13,7,10,7,7,7,7,5"
		hyperLinkdField="chrge_desc" primaryKeys="chrge_id"
		actionName="PaymentAction.action" task="edit" alternetText="No Payment Found"
		conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
		/> 
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>
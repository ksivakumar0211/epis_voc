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
	
	<s:form action="RentalChargesAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />		
		<s:hidden name="bean.rent_id" />
		<s:hidden name="bean.gl_value" />
		<s:hidden name="bean.loading_status" />
		<s:hidden name="bean.start_day" />
		<s:hidden name="bean.end_day" />
		<s:hidden name="bean.free_days" />
		
		<s:hidden name="bean.effective_from" />
		<s:hidden name="bean.effective_to" />
		
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Container size (in foot)" isRequired="true" /></td>
				<td width="350">
						<s:textfield name="bean.ct_length_in_foot" size="20" maxlength="20" readonly="true"  cssClass="readOnlyTextBox"/>
				</td>
				<td><g:Fieldlabel text="Origin (Vessel Type)" isRequired="true" /></td>
				<td width="350">
						<s:textfield name="bean.origin" size="20" maxlength="20" readonly="true"  cssClass="readOnlyTextBox"/>
						
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Movement" isRequired="true" /></td>
				<td>
					<s:textfield name="bean.movement" size="20" maxlength="20" readonly="true"  cssClass="readOnlyTextBox"/>
				</td>
				
				<td><g:Fieldlabel text="Security Wall" isRequired="true" /></td>
				<td>
					<s:textfield name="bean.security_wall" size="20" maxlength="20" readonly="true"  cssClass="readOnlyTextBox"/>
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Days Slab" isRequired="true" /></td>
				<td width="350">
					<s:textfield name="bean.days_slab" size="20" maxlength="20" readonly="true"  cssClass="readOnlyTextBox"/>
				</td>
				
				<td width="100px"><g:Fieldlabel text="Terminal Operator" /></td>
				<td>
					<s:fielderror fieldName="bean.terminal_operator" />
				    <s:select name="bean.terminal_operator" label="Operator"
						list="terminalOperatorDesc" listKey="key" listValue="value" headerKey="SICAL"
					/>
				</td>

			</tr>
			<tr>
				<td><g:Fieldlabel text="Rate per day" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.rate_per_day" /> 
					<s:textfield name="bean.rate_per_day" size="10" maxlength="10"/> 
				</td>
				<td><g:Fieldlabel text="Currency" isRequired="true" /></td>
				<td width="350">
						<s:select name="bean.currency" label="Currency"
								list="currencyList" listKey="key" listValue="value" 
								headerKey="USD" headerValue="USD" 
						/>
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Active" /></td>
				<td>
					<s:select name="bean.del_flag" label="Active"
						list="delFlagDesc" listKey="key" listValue="value" headerKey="N"
					/>
				</td>
			</tr>
			<!-- R1 End -->
		
			<tr>
				<td colspan="4" align="right">
					<%-- <g:SubmitButton buttonId="containerOperations.master.rent.add.save" buttonLabel="Save" /> --%>
					<!-- Access key modified on 16.09.2013,according to the Access allocation (nirmalendu da)-->
					<g:SubmitButton buttonId="containerOperations.master.rent.edit.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	
		
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Container Rental Charges Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>
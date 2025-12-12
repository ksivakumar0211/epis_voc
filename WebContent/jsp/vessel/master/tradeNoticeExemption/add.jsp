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
	<s:form action="TradeNoticeExemptionAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />	
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Exemption Details" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.exemp_details" /> 
					<s:textfield name="bean.exemp_details" size="30" maxlength="256"
					onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"/> 
				</td>
				<td><g:Fieldlabel text="Valid From" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.valid_from_s" /> 
					<s:textfield name="bean.valid_from_s" size="17" readonly="true" cssClass="readOnlyTextBox" />
					<input type=button class=calB onclick="g_Calendar.show(event,'bean.valid_from_s',true,'dd-mm-yyyy')" >
				</td>
			</tr>
			<!-- R1 End -->
			<!-- R2 Start -->
			<tr>
				<td><g:Fieldlabel text="Valid Upto" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.valid_upto_s" /> 
					<s:textfield name="bean.valid_upto_s" size="17" readonly="true" cssClass="readOnlyTextBox" />
					<input type=button class=calB onclick="g_Calendar.show(event,'bean.valid_upto_s',true,'dd-mm-yyyy')" >
				</td>
				<td><g:Fieldlabel text="Exemption (%)" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.rate_per" /> 
					<s:textfield name="bean.rate_per" size="8" maxlength="5"/> 
				</td>
			</tr>
			<!-- R2 End -->
			<!-- R3 Start -->
			<tr>
				<td><g:Fieldlabel text="Remarks" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.remarks" /> 
					<s:textfield name="bean.remarks" size="30" maxlength="30"/> 
				</td>
			</tr>
			<!-- R3 End -->
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="vessel.master.tradeNoticeExemption.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Exemption Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Exemption added by this user after his/her last login"
	    fieldNames="exemp_details,valid_from_s,valid_upto_s,rate_per"
		columnNames="Exemption Details,Valid From,Valid Upto,Exemption (%)"
		columnLengths="30,10,10,10"
		hyperLinkdField="exemp_details" 
		primaryKeys="exemp_cd"
		actionName="TradeNoticeExemption.action" 
		task="edit"
		tableHeightInPx="300" />
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>
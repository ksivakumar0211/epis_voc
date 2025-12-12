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
	<s:form action="IPATargetAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />
		<table>	
		<!-- Hidden - PK -->
		<s:hidden name="bean.target_id" />
		<!-- Hidden - PK -->		
			<!-- R1 Start -->
			<tr>
				<td width="150"><g:Fieldlabel text="Target Year" isRequired="true" /></td>
				<td width="250">
					<s:fielderror fieldName="bean.target_year" /> 
					<s:textfield name="bean.target_year" size="10" maxlength="4"/> 
				</td>
				
				<td width="150"><g:Fieldlabel text="Target Month" isRequired="true" /></td>
				<td width="250">
					<s:select name="bean.target_month_id" label="Target Month"
					list="targetMonthDesc" listKey="key" listValue="value" headerKey="N" onChange="setMonth();"
					/>
					<s:hidden name="bean.target_month" />
					
				</td>
		
		<!--  Commented By Soumita on 25.01.2013  -->		
				<!-- <td width="150"><g:Fieldlabel text="Target From Date" isRequired="true" /></td>
				<td width="200">
					<s:fielderror fieldName="bean.target_frm_dt_s" />
					<s:textfield name="bean.target_frm_dt_s" readonly="true" size="15"
						         cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.target_frm_dt_s',false,'dd-mm-yyyy')">
				</td>
			</tr> -->
			<!-- R2 Start -->
			<!-- <tr>
				<td><g:Fieldlabel text="Target To Date" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.target_to_dt_s" /> 
					<s:textfield name="bean.target_to_dt_s" readonly="true" size="15"
						         cssClass="readOnlyTextBox" />					
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.target_to_dt_s',false,'dd-mm-yyyy')">
				</td>
				
				<td><g:Fieldlabel text="Principle Common Id" isRequired="false" /></td>
				<td>
				    <s:fielderror fieldName="bean.principle_comm_id" /> 
				    <s:textfield name="bean.principle_comm_id" size="20" maxlength="10" />
				</td>	
			 </tr>
			 								
			<!-- R3 Start --> 
			<tr>	
				<td><g:Fieldlabel text="Cargo Type Code" isRequired="false" /></td>
					<td width="250">
						<s:fielderror fieldName="bean.cargo_type_cd" /> 
						<s:textfield name="bean.cargoTypeDesc" size="15" readonly="true" cssClass="readOnlyTextBox"/> 
						<s:hidden name="bean.cargo_type_cd" />
						
						<g:Lookup 
								lookupID="lookupCargoType"
								fieldNames="cargo_type_cd,cargo_type_desc"
								columnNames="Cargo Type Code,Cargo Type Description"
								textFieldNames="bean.cargo_type_cd,bean.cargoTypeDesc"
								actionName="IPATargetAction.action" 
								task="lookupCargoType" 
								lookupTitle="Cargo Type"
								height="200"
								width="500"
						/>
					</td>	
				<td><g:Fieldlabel text="Quantity" isRequired="false" /></td>
				<td>
				    <s:fielderror fieldName="bean.quantity" /> 
				    <s:textfield name="bean.quantity" size="18" maxlength="15" cssClass="rightToLeft" />
				</td>
			</tr>
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="portOperation.transaction.ipaTarget.edit.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to IPA Target Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
		
	<jsp:include page="/jsp/common/footer.jsp"  />
	<!--  Added By Soumita on 25.01.2013  -->
	<script>
	function setMonth()
	{
		var month=document.forms[0].elements['bean.target_month_id'].value;
		if(month=="01")
			month="APR";
		if(month=="02")
			month="MAY";
		if(month=="03")
			month="JUN";
		if(month=="04")
			month="JUL";
		if(month=="05")
			month="AUG";
		if(month=="06")
			month="SEP";
		if(month=="07")
			month="OCT";
		if(month=="08")
			month="NOV";
		if(month=="09")
			month="DEC";
		if(month=="10")
			month="JAN";
		if(month=="11")
			month="FEB";
		if(month=="12")
			month="MAR";
		document.forms[0].elements['bean.target_month'].value=month;
		}
	getMonth();
	function getMonth()
	{
		var month=document.forms[0].elements['bean.target_month'].value;
		if(month=="APR")
			month="01";
		if(month=="MAY")
			month="02";
		if(month=="JUN")
			month="03";
		if(month=="JUL")
			month="04";
		if(month=="AUG")
			month="05";
		if(month=="SEP")
			month="06";
		if(month=="OCT")
			month="07";
		if(month=="NOV")
			month="08";
		if(month=="DEC")
			month="09";
		if(month=="JAN")
			month="10";
		if(month=="FEB")
			month="11";
		if(month=="MAR")
			month="12";
		document.forms[0].elements['bean.target_month_id'].value=month;
	}
	</script>
</body>

</html>
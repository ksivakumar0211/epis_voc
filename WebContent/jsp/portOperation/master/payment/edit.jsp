<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">	
</head>
<body onload="validateDate()">

	<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="PaymentAction" enctype="multipart/form-data" method="POST" >
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		
		<table>		
			<!-- PK Filed (Hidden) - Start --> 
		    <s:hidden name="bean.chrge_id" />		
		    <!-- PK Filed (Hidden) - End -->
				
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
			</tr>
			<!-- R4 Start -->
			<tr>	
				<td width="150"><g:Fieldlabel text="Effect From Date" isRequired="true" /></td>
				<td width="150">
					<s:fielderror fieldName="bean.effect_from_dt_s" />
					<s:textfield name="bean.effect_from_dt_s" size="12" readonly="true"
						         cssClass="readOnlyTextBox" />					 
					<!-- <input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.effect_from_dt_s',false,'dd-mm-yyyy')"> -->
				</td>
				
				<td width="100"><g:Fieldlabel text="Effect To Date" isRequired="false" id="toDt"/></td>
				<td width="150">
					<s:fielderror fieldName="bean.effect_to_dt_s" />
					<s:textfield name="bean.effect_to_dt_s" size="12" readonly="true"
						         cssClass="readOnlyTextBox" />					 
					<input type=button class=calB id="effectToDate"
					onclick="g_Calendar.show(event,'bean.effect_to_dt_s',false,'dd-mm-yyyy')">
				</td>
			</tr>
			<!-- R5 Start -->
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
			 <!-- R6 Start -->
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
			 <!-- R7 Start -->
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
			<tr>
				<td width="100"><g:Fieldlabel text="Active" />	</td>
				<td width="150">
					<s:fielderror fieldName="bean.del_flag" /> 
					<s:select name="bean.del_flag" label="Active" 
						list="delFlagDesc" listKey="key" listValue="value" headerKey="Y"
						 onchange="ToDateChanged()"/>
				</td>	
			</tr>		
			<!-- <tr><td>(To Inactive the Record)</td></tr>-->
			<!-- R1 End company_code-->
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="portOperation.master.payment.edit.save" buttonLabel="Save" />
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
	
			
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
	<script type="text/javascript" language="javascript">
	function ToDateChanged(){
		
		var active = document.forms[0].elements['bean.del_flag'].value;		
				
		if(active == 'N'){			
			var elem = document.getElementById("effectToDate");
			elem.style.display = "block";
			//document.forms[0].elements['bean.effect_to_dt_s'].readOnly = true;
			
		}
		else 					
			{
			var elem = document.getElementById("effectToDate");
			elem.style.display = "none";
			document.forms[0].elements['bean.effect_to_dt_s'].value = "";
			//document.forms[0].elements['bean.effect_to_dt_s'].readOnly = false;
			//var elem2 = document.getElementById("toDt");			
			//elem2.style.isRequired="true";
		}
	}
	
	</script>


</html>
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
	
	<s:form action="RentalChargeAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />	
		<s:hidden name="lpk" value="" />
		<s:hidden name="dtlBean.cfs_date"/>	
		<s:hidden name="dtlBean.assessment_date"/>	
		<s:hidden name="dtlBean.currency"/>	
		<s:hidden name="dtlBean.remarks"/>	
		<s:hidden name="dtlBean.transaction_type_id"/>	
		<s:hidden name="dtlBean.service_charge"/>	
		<s:hidden name="dtlBean.hours"/>	
		<s:hidden name="dtlBean.assessment_no"/>	
		<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Assessment No." isRequired="false" /></td>
				<td width="350">
						<s:textfield name="bean.assessment_no" size="20" maxlength="20" readonly="true"  cssClass="readOnlyTextBox"/>
				</td>
				<td><g:Fieldlabel text="Assessment Date" isRequired="false" /></td>
				<td width="350">
						<s:textfield name="bean.assessment_date_s" size="20" maxlength="20" readonly="true"  cssClass="readOnlyTextBox"/>
						
				</td>
			</tr>
			
			<tr>
			<td><g:Fieldlabel text="Agent" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.agent_name" /> 
					<s:textfield name="bean.agent_name" size="20"  readonly="true"  cssClass="readOnlyTextBox" id="agent_name_id"/>
					<s:hidden name="bean.agent_cd" id="agent_cd_id"/>
			   </td>
			   <td><g:Fieldlabel text="VCN" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.vcn" /> 
					<s:textfield name="bean.vcn" size="20" maxlength="20" readonly="true"  cssClass="readOnlyTextBox" id="vcn_id"/>
			   </td>
			</tr>
			<tr>
			
				
			<td>  <g:Fieldlabel text="Vessel Number" isRequired="false" /></td>
			<td> 
			<s:fielderror fieldName="bean.vessel_number" /> 
			<s:textfield name="bean.vessel_number" readonly="true"  cssClass="readOnlyTextBox" size="20"/>
			</td>
			
			  <td><g:Fieldlabel text="Vessel Name" isRequired="false" /></td>
			
			<td> 
			<s:fielderror fieldName="bean.vessel_name" /> 
			<s:textfield name="bean.vessel_name" readonly="true"  cssClass="readOnlyTextBox" size="20"/>
			</td>
			   
			
			</tr>
			<tr>
			<td>  <g:Fieldlabel text="Container No." isRequired="false" /></td>
			<td> 
			
			<s:textfield name="bean.container_no" readonly="true"  cssClass="readOnlyTextBox" size="20"/>
			</td>
			<td><g:Fieldlabel text="Container size(in foot)" isRequired="false" /></td>
			<td> 
			<s:textfield name="dtlBean.container_length_in_foot" readonly="true"  cssClass="readOnlyTextBox" size="20"/>
			</td>
			</tr>
			<tr>
			
			<td><g:Fieldlabel text="Cont. Log Srl No." isRequired="false" /></td>
			
			<td> 
			<s:textfield name="bean.cont_log_srlno" readonly="true"  cssClass="readOnlyTextBox" size="20"/>
			</td>	
			<td>  <g:Fieldlabel text="Log Sheet No." isRequired="false" /></td>
			<td> 
			
			<s:textfield name="bean.log_sheet_no" readonly="true"  cssClass="readOnlyTextBox" size="20"/>
			</td>
			
			</tr>
			
			<tr>
			
			<td><g:Fieldlabel text="Consumption Date" isRequired="false" />
							</td>
							<td width="300"><s:fielderror
									fieldName="dtlBean.service_consumed_date_s" /> <s:textfield
									name="dtlBean.service_consumed_date_s" size="27" maxlength="16"
									readonly="true" cssClass="readOnlyTextBox" id="start_date_id" /> 
									<!-- <input type=button class=calB onclick="g_Calendar.show(event,'dtlBean.service_consumed_date_s',true,'dd-mm-yyyy')"> -->
			</td>
			<td><g:Fieldlabel text="CFS No." isRequired="false" /></td>
			
			<td> 
			<s:textfield name="dtlBean.cfs_no" readonly="false"  cssClass="readOnlyTextBox" size="20"/>
			</td>
			
			</tr>
			<tr>
			<td>  <g:Fieldlabel text="Actual Date In" isRequired="false" /></td>
			<td> 
			
			<s:textfield name="dtlBean.actualDateIn" readonly="true"  cssClass="readOnlyTextBox" size="20"/>
			</td>
			<td><g:Fieldlabel text="Actual Date Out" isRequired="false" /></td>
			<td> 
			<s:textfield name="dtlBean.actualDateOut" readonly="true"  cssClass="readOnlyTextBox" size="20"/>
			</td>
			</tr>
			<tr>
			<td>  <g:Fieldlabel text="Expected Date In" isRequired="false" /></td>
			<td> 
			
			<s:textfield name="dtlBean.expectedDateIn" readonly="true"  cssClass="readOnlyTextBox" size="20"/>
			</td>
			<td><g:Fieldlabel text="Expected Date Out" isRequired="false" /></td>
			<td> 
			<s:textfield name="dtlBean.expectedDateOut" readonly="true"  cssClass="readOnlyTextBox" size="20"/>
			</td>
			</tr>
			<tr>
			<td>  <g:Fieldlabel text="Consumption Status" isRequired="false" /></td>
			<td> 
			<s:select name="dtlBean.service_consumed" label="Operation" list="yesNoList" listKey="key" listValue="value" headerKey="Yes" id="consume_flag_id" />
			</td>
			</tr>
			<%-- <tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="containerOperations.transaction.rentalCharge.edit.save"  buttonLabel="Save" />
				</td>
			</tr> --%>
			
			
			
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
<script>
var v=document.getElementById("consume_flag_id").value;
if(v=="Yes" || v=="No")
document.getElementById("consume_flag_id").disabled=true;
else
	document.getElementById("consume_flag_id").disabled=false;
</script>
</html>
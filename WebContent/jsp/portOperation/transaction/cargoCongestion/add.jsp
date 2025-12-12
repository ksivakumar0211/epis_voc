<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="CargoCongestionAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />
		<table>			
		<!-- R1 Start -->
		<tr>
			<td width="150" height="30"><g:Fieldlabel text="IA EA Number" isRequired="true" /></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.ia_ea_no" />
				<s:textfield name="bean.ia_ea_no" size="25" readonly="true" cssClass="readOnlyTextBox" />
	         
				<g:Lookup 
						  lookupID="lookup_IAEANumber"
				          fieldNames="ia_ea_no,item_no,store_order_id,occupancy_id"
						  columnNames="IA EA Number,Item Number,Store Order Id,Occupency Id"
					      textFieldNames="bean.ia_ea_no,bean.item_no,bean.store_order_id,bean.occupency_id"
					      actionName="CargoCongestionAction.action" task="lookupIaEaNumber" 
						  lookupTitle="IA/EA Number"
					      height="300"
					      width="630"
				/>	         
			</td>
			<td width="150" height="30"><g:Fieldlabel text="Item Number" isRequired="true"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.item_no" /> 
				<s:textfield name="bean.item_no" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
		</tr>
		<!-- R1 Ends -->	
		<!-- R2 Starts -->
		<tr>
			<td width="150" height="30"><g:Fieldlabel text="Store Order Id" isRequired="true"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.store_order_id" /> 
				<s:textfield name="bean.store_order_id" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
			<td width="150" height="30"><g:Fieldlabel text="Occupency Id" isRequired="true"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.occupency_id" /> 
				<s:textfield name="bean.occupency_id" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
		</tr>
		<!-- R2 Ends -->	
		<!-- R3 Starts -->
		<tr>	
			<td><g:Fieldlabel text="Congestion Date" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.congestion_date_s" />
				<s:textfield name="bean.congestion_date_s" readonly="true" cssClass="readOnlyTextBox" />					 
				<input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.congestion_date_s',false,'dd-mm-yyyy')">
			</td>
			<td width="150" height="30"><g:Fieldlabel text="Port Equipment Used" isRequired="true" /></td>
			<td width="350" height="30">
			    <s:select name="bean.port_equip_used_flg" label="Active"
					list="equipDesc" listKey="key" listValue="value" headerKey="Y" onchange="enableDisable()"/>
			</td>
		</tr>
		<!-- R3 Ends -->
		<!-- R4 Starts -->
		<tr>	
			<td width="150" height="30"><g:Fieldlabel text="Handling Charge" isRequired="false"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.handling_charge" /> 
				<s:textfield name="bean.handling_charge" size="25" maxlength="16"/> 
			</td>
		</tr>
		<!-- R4 Ends -->
		</table>
		<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="portOperation.transaction.cargoCongestion.add.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Cargo Congestion Show" task="show" />	          
			</td>
		</tr>
		</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
</s:form>	
<jsp:include page="/jsp/common/footer.jsp"  />	

<script type="text/javascript">
enableDisable();
function enableDisable()
{
	var equipFlg = document.forms[0].elements['bean.port_equip_used_flg'].value;
	if(equipFlg == 'N')
	{
		document.forms[0].elements['bean.handling_charge'].value='';
		document.forms[0].elements['bean.handling_charge'].readOnly=true;
		document.forms[0].elements['bean.handling_charge'].className ='readOnlyTextBox';
	}
	if(equipFlg == 'Y')
	{
		document.forms[0].elements['bean.handling_charge'].readOnly='';
		document.forms[0].elements['bean.handling_charge'].className ='';
	}
}
</script>	
			
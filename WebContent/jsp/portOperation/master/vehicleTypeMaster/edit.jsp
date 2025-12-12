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
	<s:form action="VehicleTypeMasterAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="Vehicle Type Id" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.veh_type_id" /> 
					<s:textfield name="bean.veh_type_id" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
	
				<td><g:Fieldlabel text="Vehicle Type" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.veh_type" />
					<s:textfield name="bean.veh_type" size="20" maxlength="50"/>				 					
				</td>
			</tr>
			<!-- R1 End -->
			<!-- R2 Start -->
			<tr>
			  <td><g:Fieldlabel text="Carrying Capacity" isRequired="true" /></td>
				<td>
				    <s:fielderror fieldName="bean.carrying_capacity" /> 
				    <s:textfield name="bean.carrying_capacity" size="20" maxlength="20" />
				</td>
				<td><g:Fieldlabel text="UOM" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.uom_cd" /> 
					<s:textfield name="bean.uom_desc" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox" isRequired="true"/>
					<s:hidden name="bean.uom_cd" />
					<g:Lookup 
							lookupID="lookup_uomcd"
							fieldNames="uom_desc,uom_cd"
							columnNames="UOM DESC,UOM CD"
							textFieldNames="bean.uom_desc,bean.uom_cd"
							actionName="VehicleTypeMasterAction.action" 
							task="lookUpUomCd" 
							lookupTitle="UOM"
							height="200"
							width="350"											     
					/>		
				</td>
			</tr>
			 <!-- R2 End -->
			 <!-- R3 Start -->
			 <tr>
				 <td><g:Fieldlabel text="Toll Amount" isRequired="false" /></td>
				<td>
				    <s:fielderror fieldName="bean.toll_amt" /> 
				    <s:textfield name="bean.toll_amt" size="20" maxlength="9"  />
				</td>
				<td><g:Fieldlabel text="Currency CD" isRequired="false" /></td>
				<td>
				    <%-- <s:fielderror fieldName="bean.currency_cd" />  --%>
				    <s:select name="bean.currency_cd" label="Currency" list="currencyCodeDesc" listKey="key" listValue="value" headerKey="I"/>
				</td>
			 </tr>
			 <!-- R3 End -->
			 <!-- R4 Start -->
			 <tr>
			  <td><g:Fieldlabel text="Active Flag" isRequired="false" /></td>
				<td>
			    	<s:select name="bean.active_flag" label="Active" list="activeFlagDesc" listKey="key" listValue="value" headerKey="Y"/>
			   </td>
			  <td><g:Fieldlabel text="Monthly Toll Amount" isRequired="false" /></td>
				<td>
				    <s:fielderror fieldName="bean.monthly_toll_amt" /> 
				    <s:textfield name="bean.monthly_toll_amt" size="20" maxlength="20" />
				</td>
			 </tr>
			<!-- R4 End -->
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="portOperation.master.vehicleTypeMaster.edit.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Vehicle Type Master Show Page" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<%-- <g:Grid tableLabel="Vehicle Type Master"
	    fieldNames="veh_type_id,veh_type,uom_cd,toll_amt,monthly_toll_amt,currencyCodeDesc,carrying_capacity,activeFlagDesc"
		columnNames="Vehicle Type Id,Vehicle Type,UOM CD,Toll Amount,Monthly Toll Amount,Currency CD,Carrying Capacity,Active Flag"
		columnLengths="20,20,20,10,10,20,20,10"
		hyperLinkdField="veh_type_id" primaryKeys="veh_type_id"
		actionName="VehicleTypeMasterAction.action" task="edit" alternetText="No Vehicle Type Master Found"
		
		/>  --%>
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>
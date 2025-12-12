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
	<s:form action="CommodityWiseTrafficDatumAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td width = "200"><g:Fieldlabel text="Type Of Cargo" isRequired="true"/></td>
				<td width = "250">
					<s:fielderror fieldName="bean.cargo_cd" /> 
					<s:textfield name="bean.cargoDesc" size="25" readonly="true"
						         cssClass="readOnlyTextBox"/>
					<s:hidden name="bean.cargo_cd"/>
					<g:Lookup 
							  lookupID="lookUp_ManCargoType"
					          fieldNames="cargo_cd_desc,cargo_cd"
							  columnNames="Type Of Cargo"
						      textFieldNames="bean.cargoDesc,bean.cargo_cd"
						      actionName="CommodityWiseTrafficDatumAction.action" task="lookupManCargoType" 
							  lookupTitle="Type Of Cargo"
						      height="250"
						      width="300"
					/>
				</td>
				<td width = "150"><g:Fieldlabel text="Operation Type" isRequired="true" /></td>
				<td width = "100">
					<!--<s:fielderror fieldName="bean.name_of_commodity" /> 
					<s:textfield name="bean.name_of_commodity" size="50" maxlength="100"/>-->
					<s:fielderror fieldName="bean.operation_type" /> 
					<s:select name="bean.operation_type" label="Operation Type"
						list="operationTypeDesc" listKey="key" listValue="value" headerKey="S"
					/>					
				</td>
			</tr>
			<!-- R1 End -->
			
			<!-- R2 Start -->
			<tr>
				<td width = "200"><g:Fieldlabel text="Datum" isRequired="true" /></td>
				<td width="150">
				    <s:fielderror fieldName="bean.datum" /> 
				    <s:textfield name="bean.datum" size="10" maxlength="5"  cssClass="rightToLeft" />
				</td>
			</tr>
			<!-- R2 End -->
			
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="chlp.master.commodityWiseTrafficDatum.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Commodity Wise Traffic Datum Show"
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Commodity Wise Traffic Datum added by this user after his/her last login:"
	    fieldNames="cargoDesc,operationTypeDesc,datum,actDeactFlagDesc"
		columnNames="Type Of Cargo,Operation Type,Datum,Active"
		columnLengths="20,20,20,20"
		hyperLinkdField="cargoDesc" primaryKeys="commodity_id"
		actionName="CommodityWiseTrafficDatumAction.action" task="edit" 
		
		conditionalFormatting="actDeactFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
		/>
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>
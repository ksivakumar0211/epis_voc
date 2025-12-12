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
<s:form action="TransshipmentPermitApplicationAction" method="POST">

	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	
	<!-- PK -->
		<s:hidden name="bean.chpoi13_document_number" />
		<s:hidden name="bean.chpoi13_amendment_number" />
	<!-- PK -->
	<div align="center">
			<div align="left" style="width:99%;"  id="tabberidx"  >
			<div  style="height:350px; overflow:auto">
		<table>
		<!-- <H2>Transshipment Permit Application Add Page</H2> -->
		<tr>
			<td width="150"><g:Fieldlabel text="Custom House Code" isRequired="true"/></td>
			<td width="150">
				<s:fielderror fieldName="bean.custom_house_code" /> 
				<s:textfield name="bean.custom_house_code" size="20" maxlength="6"/> 
			</td>
		</tr>							
			
		<tr>
			<td width="150"><g:Fieldlabel text="SMTP No." isRequired="true"/></td>
			<td width="150">
				<s:fielderror fieldName="bean.smtp_no" /> 
				<s:textfield name="bean.smtp_no" size="10" maxlength="7" cssClass="rightToLeft" /> 
			</td>
			
			<td width="150"><g:Fieldlabel text="SMTP Date" isRequired="true"/></td>
			<td width="150">
				<s:fielderror fieldName="bean.smtp_date_s" /> 
				<s:textfield name="bean.smtp_date_s" size="15" cssClass="readOnlyTextBox" readonly="true"/> 
				<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.smtp_date_s',false,'dd-mm-yyyy')">		
			</td>
		</tr>
										
		<tr>
			<td width="150"><g:Fieldlabel text="IGM No." isRequired="true"/></td>
			<td>
				<s:fielderror fieldName="bean.igm_no" /> 
				<s:textfield name="bean.igm_no" size="10" maxlength="7" cssClass="rightToLeft" /> 
			</td>
			
			<td width="150"><g:Fieldlabel text="IGM Date" isRequired="true"/></td>
			<td>
				<s:fielderror fieldName="bean.igm_date_s" /> 
				<s:textfield name="bean.igm_date_s" cssClass="readOnlyTextBox" readonly="true" size="15" /> 
				<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.igm_date_s',false,'dd-mm-yyyy')">
			</td>			
		</tr>
										
		<tr>			
			<td width="150"><g:Fieldlabel text="Destination Code" isRequired="true" /></td>
			<td><s:fielderror fieldName="bean.destination_code" /> 
			<s:textfield name="bean.port_nm" size="14"	maxlength="6" readonly="true" cssClass="readOnlyTextBox" />
			<s:hidden name="bean.destination_code" />
			<g:Lookup
					lookupID="lookup_destinationCode" 
					fieldNames="port_nm,pcs_port_cd,port_cd"
					columnNames="Port Name,Pcs Port Code"
					textFieldNames="bean.port_nm,bean.pcs_port_cd,bean.destination_code"
					actionName="TransshipmentPermitApplicationAction.action"
					task="lookupDestinationCode" 
					lookupTitle="Destination Code"
					height="200" 
					width="270" /> 
			</td>
							
			<td width="150"><g:Fieldlabel text="PCS Port Code" /></td>
			<td><s:textfield name="bean.pcs_port_cd" size="20"
						maxlength="30" readonly="true" cssClass="readOnlyTextBox" /></td>
		
		</tr>
							
		<tr>			
			<td width="150"><g:Fieldlabel text="Carrier Code" isRequired="false"/></td>
			<td>
				<s:fielderror fieldName="bean.carrier_code" /> 
				<s:textfield name="bean.carrier_code" size="20" maxlength="10"/> 
			</td>
			
			<td><g:Fieldlabel text="Bond No." isRequired="true"/></td>
			<td>
				<s:fielderror fieldName="bean.bond_no" /> 
				<s:textfield name="bean.bond_no" size="20" maxlength="10"/> 
			</td>
		</tr>
		
		<tr>			
			<td width="150"><g:Fieldlabel text="Line No." isRequired="true"/></td>
			<td>
				<s:fielderror fieldName="bean.line_no" /> 
				<s:textfield name="bean.line_no" size="10" maxlength="4" cssClass="rightToLeft" /> 
			</td>			
											
			<td width="150"><g:Fieldlabel text="Sub Line No." isRequired="false"/></td>
			<td>
				<s:fielderror fieldName="bean.sub_line_no" /> 
				<s:textfield name="bean.sub_line_no" size="10" maxlength="4" cssClass="rightToLeft" /> 
			</td>
		</tr>
							
		<tr>	
			<td width="150"><g:Fieldlabel text="Consignee Name" isRequired="true"/></td>
			<td>
				<s:fielderror fieldName="bean.consignee_name" /> 
				<s:textfield name="bean.consignee_name" size="20" maxlength="10"/> 
			</td>
			
			<td width="150"><g:Fieldlabel text="Cargo Description" isRequired="true"/></td>
			<td>
				<!--<s:fielderror fieldName="bean.cargo_description" /> 
				<s:textfield name="bean.cargo_description" size="30" maxlength="175"/> -->
				<s:fielderror fieldName="bean.cargo_description" labelposition="left" requiredposition="right" />
				<s:textarea name="bean.cargo_description" cols="25" rows="3" onkeypress="imposeTextAreaMaxLength(event, this, 250);" 
										id="cargoDesc" /> 
			</td>			
		</tr>
										
		<tr>		
			<td><g:Fieldlabel text="Container No." isRequired="false"/></td>
			<td>
				<s:fielderror fieldName="bean.container_no" /> 
				<s:textfield name="bean.container_no" size="20" maxlength="11"/> 
			</td>
		</tr>
		
		<tr>	
			<td width="150"><g:Fieldlabel text="Container Type" isRequired="false"/></td>
			<td width="350">
				<s:fielderror fieldName="bean.container_type" /> 
				<s:textfield name="bean.ctr_desc" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
				<s:hidden name="bean.container_type" />
						<g:Lookup 
							lookupID="lookup_containertype"
							fieldNames="ctr_desc,pcs_ctr_iso_cd,ctr_iso_cd" 
							columnNames="Container Type,Pcs Ctr Iso Code"
							textFieldNames="bean.ctr_desc,bean.pcs_ctr_iso_cd,bean.container_type"
							actionName="TransshipmentPermitApplicationAction.action" 
							task="lookUpContainerType" 
							lookupTitle="Container Type"
							height="200"
							width="350"											     
						/>	
				</td>
		
			<td width="190"><g:Fieldlabel text="Pcs Ctr Iso Code" isRequired="false"/></td>
			<td>				
				<s:textfield name="bean.pcs_ctr_iso_cd" readonly="true" cssClass="readOnlyTextBox" size="20"/> 
			</td>
		</tr>
		
		<tr>	
	
			<td><g:Fieldlabel text="Seal No." isRequired="false"/></td>
			<td>
				<s:fielderror fieldName="bean.seal_no" /> 
				<s:textfield name="bean.seal_no" size="18" maxlength="15"/> 
			</td>
						
			<td width="150"><g:Fieldlabel text="No. of Packages" isRequired="false"/></td>
			<td>
				<s:fielderror fieldName="bean.no_of_packages" /> 
				<s:textfield name="bean.no_of_packages" size="15" maxlength="8" cssClass="rightToLeft" /> 
			</td>
		</tr>
		
		<tr>	
			<td width="150"><g:Fieldlabel text="Unit of Packages" isRequired="true" /></td>
					<td width="350">
						<s:fielderror fieldName="bean.unit_of_packages" /> 
						<s:textfield name="bean.pcs_uom_cd" size="15" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name = "bean.unit_of_packages" />
						<g:Lookup 
							  lookupID="lookup_unitofpackages"
					          fieldNames="pcs_uom_cd,uom_desc,uom_cd"
							  columnNames="Unit of Packages,UOM Desc"
						      textFieldNames="bean.pcs_uom_cd,bean.uom_desc,bean.unit_of_packages"
						      actionName="TransshipmentPermitApplicationAction.action" 
						      task="lookUpUnitOfPackage" 
							  lookupTitle="Unit of Packages"
						      height="200"
						      width="270"
						/>
					
			</td>
								
			<td width="150"><g:Fieldlabel text="UOM Description" isRequired="false"/></td>
			<td width="150"><s:fielderror fieldName="bean.uom_desc" />				
				<s:textfield name="bean.uom_desc" readonly="true" cssClass="readOnlyTextBox" size="20" /> 
			</td>
		</tr>
		
		<tr>	
			<td width="150"><g:Fieldlabel text="Gross Qty or Volume" isRequired="false"/></td>
			<td width="150">
				<s:fielderror fieldName="bean.gross_qty_vol" /> 
				<s:textfield name="bean.gross_qty_vol" size="20" maxlength="20" cssClass="rightToLeft" /> 
			</td>
			</tr>
			<tr>
		</tr>
		
		<tr>				
			<td width="150"><g:Fieldlabel text="Unit of Qty or Volume" isRequired="true" /></td>
			<td width="250">
						<s:fielderror fieldName="bean.unit_of_qty" /> 
						<s:textfield name="bean.pcs_uom_cd1" size="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name = "bean.unit_of_qty" />
						<g:Lookup 
							  lookupID="lookup_unitofqty"
					          fieldNames="uom_desc,pcs_uom_cd,uom_cd"
							  columnNames="PCS Uom Code,UOM Description"
						      textFieldNames="bean.pcs_uom_cd1,bean.uom_desc1,bean.unit_of_qty"
						      actionName="TransshipmentPermitApplicationAction.action" 
						      task="lookUpUnitOfQty" 
							  lookupTitle="Quantity"
						      height="200"
						      width="270"
						/>
					
					</td>
			
			
			<td width="150"><g:Fieldlabel text="UOM Description" isRequired="false" /></td>
			<td width="250"><s:fielderror fieldName="bean.uom_desc1" /> 
				<s:textfield name="bean.uom_desc1" size="25" readonly="true" cssClass="readOnlyTextBox" />
			</td>
		</tr>
		
		<tr>							
			<td width="230"><g:Fieldlabel text="Terminal Operator Code" isRequired="false"/></td>
			<td width="150">
				<s:fielderror fieldName="bean.terminal_op_code" /> 
				<s:textfield name="bean.pcs_party_cd" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
				<s:hidden name="bean.terminal_op_code" />	
				 <g:Lookup 
							lookupID="lookup_terminalopcd"
							fieldNames="pcs_party_cd,agent_nm,party_cd" 
							columnNames="Pcs Party Cd,Agent Name"
							textFieldNames="bean.pcs_party_cd,bean.agent_nm,bean.terminal_op_code"
							actionName="TransshipmentPermitApplicationAction.action" 
							task="lookUpTerminalOperatorCode" 
							lookupTitle="Terminal"
							height="200"
							width="350"											     
						/>		
			
			</td>
			
			<td width="150"><g:Fieldlabel text="Agent Name" isRequired="false" /></td>
					<td width="350"><s:fielderror fieldName="bean.agent_nm" /> 
						<s:textfield name="bean.agent_nm" size="25" readonly="true" cssClass="readOnlyTextBox" />
			</td>
		</tr>
		
		<tr>	 				
			<td><g:Fieldlabel text="Status" isRequired="false" /></td>
			<td><s:select name="bean.status_flag" label="Active"
					list="statusFlagDesc" listKey="key" listValue="value" headerKey="D"
				/>
			</td>
		</tr>		
		</table>
		</div></div>		
		</div>
		
		
	<table width=100% >
	<tr>
			<td align=right><g:SubmitButton buttonId="portOperation.application.transshipmentPermitApplication.edit.save" buttonLabel="Save"/></td>
	</tr>		
	<tr>
		<td align="right">			     
				<g:QuickLink text="Back to Transshipment Permit Approval Application Show" task="show" />	          
		</td>
	</tr>
	</table> 
		
		
		<%-- <g:Grid tableLabel="Transshipment Permit Application"
	    fieldNames="chpoi13_document_number,smtp_no,smtp_date,igm_no,igm_date,cargo_description,container_no"
		columnNames="Document Number,SMTP No,SMTP Date,IGM No,IGM Dt,Cargo Description,Container No"  
		columnLengths="15,15,15,15,15,15,15"
		hyperLinkdField="chpoi13_document_number" primaryKeys="chpoi13_document_number,chpoi13_amendment_number"
		actionName="TransshipmentPermitApplicationAction.action" task="edit" 
		gridID="transshipmentPermitApplicationOrder_grid_id" 
        tableHeightInPx="160"        
        
		deleteLink="TransshipmentPermitApplicationAction.action"
		deleteLinkTask="onGridDeleteClickForTransshipmentPermitApplication"
		deleteLinkToolTip="Click to Delete this Transshipment Permit Application"
		deleteLinkConfirmationMsg="Sure To Delete Parmanently ?"
		/>	 --%>
	
	
</s:form>
<jsp:include page="/jsp/common/footer.jsp"  />
</body>


<%-- <script>
function afterDateTimePicker(fld)
{
	/* if(fld == "bean.smtp_date")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var delDt = document.forms[0].elements['bean.smtp_date'].value;
		var diffVal = getDateTimeDiff(curDtTimeFormat,delDt);
		if(diffVal >= 0)
		{
			alert("Smtp Date must be Less Than or Equal To Current Date Time");
			document.forms[0].elements['bean.smtp_date'].value = '';
		}	
	} */
	if(fld == "bean.igm_date_s")
	{
		var ct = new Date();
		//DateTime Format: "DD-MM-YYYY HH:MM"
		var curDtTimeFormat = ct.getDate() + "-" + (ct.getMonth() + 1) + "-" + ct.getFullYear() + " " + ct.getHours() + ":" + ct.getMinutes();
		
		var igmDt = document.forms[0].elements['bean.igm_date_s'].value;
		var diffVal = getDateTimeDiff(curDtTimeFormat,igmDt);
		if(diffVal > 0)
		{
			alert("IGM Date must be Less Than or Equal To Current Date Time");
			document.forms[0].elements['bean.igm_date_s'].value = '';
		}	
	}
}
function getDateTimeDiff(d1,d2)
{
  var da1 = d1.split("-");
  var db1 = da1[2].split(" ");
  var dc1 = db1[1].split(":");
  var dt1 = new Date(db1[0],da1[1]-1,da1[0],dc1[0],dc1[1]);

  var da2 = d2.split("-");
  var db2 = da2[2].split(" ");
  var dc2 = db2[1].split(":");
  var dt2 = new Date(db2[0],da2[1]-1,da2[0],dc2[0],dc2[1]);

  return dt2-dt1;
}
</script> --%>

</html>







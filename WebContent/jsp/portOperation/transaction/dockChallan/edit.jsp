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
	<s:form action="DockChallanAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name = "bean.dc_doc_number" />
		<s:hidden name = "bean.zone_id" />		
		<s:hidden name = "bean.dc_clouser" />
		<s:hidden name = "bean.dc_activity" />
		
		<table>			
		<!-- R1 Start -->
		<tr>
			<td width="150" height="30"><g:Fieldlabel text="Cargo Admission Document Number" isRequired="true" /></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.cargo_admision_doc_no" />
				<s:textfield name="bean.cargo_admision_doc_no" size="25" readonly="true" cssClass="readOnlyTextBox" />
	         
				<g:Lookup 
						  lookupID="lookup_CargoAdmissionDocumentNumber"
				          fieldNames="cargo_admision_doc_no,admission_date,ea_appl_no,ea_date,item_no,admission_qty,uom,uom_desc,package_cd,pack_desc,cargo_cd,cargo_desc,sb_no,sb_dt"
						  columnNames="Cargo Admission Document Number,Admission Date,Export Application Number,Export Application Date,Item Number,Admission Quantity,UOM,UOM Description,Package Code,Package Code Description,Cargo Code,Cargo Description,SB Number,SB Date"
					      textFieldNames="bean.cargo_admision_doc_no,bean.admission_date_s,bean.ea_no,bean.ea_date,bean.item_no,bean.admission_qty,bean.uom,bean.uomDesc,bean.package_cd,bean.packageCodeDesc,bean.cargo_code,bean.cargoDesc,bean.sb_no,bean.sb_date_s"
					      actionName="DockChallanAction.action" task="lookupCargoAdmission" 
						  lookupTitle="Cargo Admission"
					      height="300"
					      width="630"
				/>	         
			</td>
			<td width="150" height="30"><g:Fieldlabel text="Admission Date" isRequired="true"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.admission_date_s" /> 
				<s:textfield name="bean.admission_date_s" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
		</tr>
		<!-- R1 Ends -->	
		<!-- R2 Starts -->
		<tr>
			<td width="150" height="30"><g:Fieldlabel text="Export Application Number" isRequired="true"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.ea_no" /> 
				<s:textfield name="bean.ea_no" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
				<s:hidden name="bean.ea_date" />
			</td>
			<td width="150" height="30"><g:Fieldlabel text="Item Number" isRequired="true"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.item_no" /> 
				<s:textfield name="bean.item_no" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
				<s:hidden name="bean.admission_qty" />
			</td>
		</tr>
		<!-- R2 Ends -->	
		<!-- R3 Starts -->
		<tr>	
			<td width="150" height="30"><g:Fieldlabel text="UOM" isRequired="true"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.uom" /> 
				<s:textfield name="bean.uomDesc" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
				<s:hidden name="bean.uom" />
			</td>
			<td width="150" height="30"><g:Fieldlabel text="Package" isRequired="true"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.package_cd" /> 
				<s:textfield name="bean.packageCodeDesc" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
				<s:hidden name="bean.package_cd" />
			</td>
		</tr>
		<!-- R3 Ends -->	
		<!-- R4 Starts -->
		<tr>
			<td width="150" height="30"><g:Fieldlabel text="Cargo" isRequired="true"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.cargo_code" /> 
				<s:textfield name="bean.cargoDesc" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
				<s:hidden name="bean.cargo_code" />
			</td>
			<td width="150" height="30"><g:Fieldlabel text="SB Number" isRequired="true"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.sb_no" /> 
				<s:textfield name="bean.sb_no" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
		</tr>
		<!-- R4 Ends -->	
		<!-- R5 Starts -->
		<tr>
			<td width="150" height="30"><g:Fieldlabel text="SB Date" isRequired="true"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.sb_date_s" /> 
				<s:textfield name="bean.sb_date_s" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>	
			<td><g:Fieldlabel text="DC Time" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.dc_time_s" />
				<s:textfield name="bean.dc_time_s" readonly="true" cssClass="readOnlyTextBox" />					 
				<!-- input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.dc_time_s',true,'dd-mm-yyyy')"-->
			</td>
		</tr>
		<!-- R5 Ends -->	
		<!-- R6 Starts -->
		<tr>
			<td width="150" height="30"><g:Fieldlabel text="DC Issued To" isRequired="true"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.dc_issued_to" /> 
				<s:textfield name="bean.dc_issued_to" size="25" maxlength="10"/> 
			</td>
			<td width="150" height="30"><g:Fieldlabel text="Contact Number" isRequired="false"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.contact_no" /> 
				<s:textfield name="bean.contact_no" size="25" maxlength="10"/> 
			</td>
		</tr>
		<!-- R6 Ends -->	
		<!-- R7 Starts -->
		<tr>
			<td width="150" height="30"><g:Fieldlabel text="Party" isRequired="true"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.party_code" /> 
				<s:textfield name="bean.partyName" size="25" readonly="true" cssClass="readOnlyTextBox"/>
				<s:hidden name="bean.party_code" />
				<g:Lookup 
						  lookupID="lookup_Party"
				          fieldNames="agent_nm,party_cd"
						  columnNames="Party Name,Party Code"
					      textFieldNames="bean.partyName,bean.party_code"
					      actionName="DockChallanAction.action" task="lookupParty" 
						  lookupTitle="Party"
					      height="250"
					      width="430"
				/>
			</td>
			<td width="150" height="30"><g:Fieldlabel text="Vehicle Number" isRequired="true"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.vechile_no" /> 
				<s:textfield name="bean.vechile_no" size="25" maxlength="10"/> 
			</td>
		</tr>
		<!-- R7 Ends -->	
		<!-- R8 Starts -->
		<tr>
			<td width="150" height="30"><g:Fieldlabel text="DC Quantity" isRequired="true"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.dc_qty" /> 
				<s:textfield name="bean.dc_qty" size="25" maxlength="15"/> 
			</td>
			<td width="150" height="30"><g:Fieldlabel text="Gate Pass" isRequired="true"/></td>
			<td width="350" height="30">
				<s:fielderror fieldName="bean.gate_pass_number" /> 
				<s:textfield name="bean.gatePassHolder" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
				<s:hidden name="bean.gate_pass_number" />
				<g:Lookup 
						  lookupID="lookup_GatePass"
				          fieldNames="gate_pass_document_number,gate_pass_holder"
						  columnNames="Gate Pass,Gate Pass Holder"
					      textFieldNames="bean.gate_pass_number,bean.gatePassHolder"
					      actionName="DockChallanAction.action" task="lookupGatePass" 
						  lookupTitle="Gate Pass"
					      height="250"
					      width="430"
				/>	
			</td>
		</tr>
		<!-- R8 Ends -->
	</table>
	<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="portOperation.transaction.dockChallan.add.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Dock Challan Show" task="show" />	          
			</td>
		</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
</s:form>	
<jsp:include page="/jsp/common/footer.jsp"  />	
</body>
</html>


	
			
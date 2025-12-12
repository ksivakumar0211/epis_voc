<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />

<s:form action="CargoChargeAssesmentEntryDODAction" method="POST">

	<s:hidden name="task" value="done" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	
	
	<div align="center" style="overflow : auto;" ><div align="left" style="width:100%;" id="tabberidx" class="tabber" >
	
	<!-- Detail Starts -->
		<div class="tabbertab" style="height:360px;overflow: auto;" id="detailTab" >
			<H2>Cargo Service Detail</H2>
			<table>
			<!-- PK -->
			<s:hidden name="bean.assess_dtl_serial" />
			<s:hidden name="bean.assess_document_number" />
			<s:hidden name="bean.reqcoc_document_number" />
			<s:hidden name="bean.reqcoc_amendment_number" />
			<!-- PK -->
			<tr>
			<td width="150"><g:Fieldlabel text="Service Type" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.service_type" /> 
			<s:textfield name="bean.service_type_desc" size="10" readonly="true" cssClass="readOnlyTextBox"/>
			<s:hidden name="bean.service_type" />
			</td>
			
			<td><g:Fieldlabel text="Quantity"/></td>
			<td width="250">
			<s:fielderror fieldName="bean.quantity_weight1" /> 
			<s:textfield name="bean.quantity_weight1" size="10" maxlength="7"/>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Service Name" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.sub_service_type" /> 
			<s:textfield name="bean.sub_service_type_desc" size="10" readonly="true" cssClass="readOnlyTextBox"/>
			<s:hidden name="bean.sub_service_type" />
			</td>
			
			<td width="150"><g:Fieldlabel text="UOM For Quantity1" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.uom1" /> 
			<s:textfield name="bean.uom_desc" size="10" maxlength="3" readonly="true" cssClass="readOnlyTextBox"/>
			<s:hidden name="bean.uom1" />
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Cargo Type" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.cargo_type"/> 
			<s:textfield name="bean.cargo_type_desc" size="15" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
			<s:hidden name="bean.cargo_type" />
			</td>
			
			<td width="150"><g:Fieldlabel text="Quantity 2" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.quantity_weight2" /> 
			<s:textfield name="bean.quantity_weight2" size="15" maxlength="16"/>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Handling type" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.handling_type" /> 
			<s:select name="bean.handling_type" label="Handling type"
			list="handlingTypeDesc" listKey="key" listValue="value" headerKey="M" />
			</td>
			
			<td width="150"><g:Fieldlabel text="UOM For Quantity2" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.uom2" /> 
			<s:textfield name="bean.uom2_desc" size="10" maxlength="3" readonly="true" cssClass="readOnlyTextBox"/>
			<s:hidden name="bean.uom2" />
			</td>
			</tr>
			
			<tr>
			
			<td width="150"><g:Fieldlabel text="Volume" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.volume" /> 
			<s:textfield name="bean.volume" size="10" maxlength="11"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="Unit Of Volume" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.unit_of_volume" /> 
			<s:textfield name="bean.unit_of_volume_desc" size="10" maxlength="3" readonly="true" cssClass="readOnlyTextBox"/>
			<s:hidden name="bean.unit_of_volume" />
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Cargo CIF Value" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.cargo_value_cif" /> 
			<s:textfield name="bean.cargo_value_cif" size="10" maxlength="16"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="General landing Date" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.landing_date_s" /> 
			<s:textfield name="bean.landing_date_s" size="16" readonly="true" cssClass="readOnlyTextBox"/>  
			<input type=button class=calB 
			onclick="g_Calendar.show(event,'bean.landing_date_s',true,'dd-mm-yyyy')">
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Cargo FOB Value" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.cargo_value_fob" /> 
			<s:textfield name="bean.cargo_value_fob" size="10" maxlength="16"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="No of DO" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.no_of_do" /> 
			<s:textfield name="bean.no_of_do" size="15" maxlength="16"/>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="No of Package" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.no_of_package" /> 
			<s:textfield name="bean.no_of_package" size="10" maxlength="6"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="Back to town" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.back_to_town" /> 
			<s:select name="bean.back_to_town" label="Back to town"
			list="backToTownDesc" listKey="key" listValue="value" headerKey="Y" />
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Type of Package" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.type_of_package" /> 
			<s:textfield name="bean.type_of_package_desc" size="10" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/>
			<s:hidden name="bean.type_of_package" />
			</td>
			
			<td width="150"><g:Fieldlabel text="Disposal Mode" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.disposal_mode" /> 
			<s:select name="bean.disposal_mode" label="Disposal Mode"
			list="disposalModeDesc" listKey="key" listValue="value" headerKey="L" />
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Weight of Cargo for Demurrage" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.weight_demurrage" /> 
			<s:textfield name="bean.weight_demurrage" size="15" maxlength="16"/>
			</td>
			
			<td width="150"><g:Fieldlabel text="Area Occupied" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.area_occupied" /> 
			<s:textfield name="bean.area_occupied" size="15" maxlength="16"/>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="UOM For Demurrage Quantity" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.uom_demurrage" /> 
			<s:textfield name="bean.uom_demurrage_desc" size="10" maxlength="3" readonly="true" cssClass="readOnlyTextBox"/>
			<s:hidden name="bean.uom_demurrage" />
			</td>
			
			<td width="150"><g:Fieldlabel text="Is Charitable" isRequired="true" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.is_charitable" /> 
			<s:select name="bean.is_charitable" label="Is Charitable"
			list="isCharitableDesc" listKey="key" listValue="value" headerKey="L" />
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Date till demurrage to be paid" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.date_demurrage_paid_s" /> 
			<s:textfield name="bean.date_demurrage_paid_s" size="16" readonly="true" cssClass="readOnlyTextBox"/>  
			<input type=button class=calB 
			onclick="g_Calendar.show(event,'bean.date_demurrage_paid_s',true,'dd-mm-yyyy')">
			</td>
			
			<td width="150"><g:Fieldlabel text="ICD Case" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.icd_code" /> 
			<s:textfield name="bean.icd_code" size="5" maxlength="6"/>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Mode of Operation" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.mode_of_operation" /> 
			<s:select name="bean.mode_of_operation" label="Destination Nepal/Bhutan"
			list="modeOfOperationDesc" listKey="key" listValue="value" headerKey="Y" />
			</td>
			
			<td width="150"><g:Fieldlabel text="Service Wise Assesssed Amount" /></td>
			<td width="250">
			<s:fielderror fieldName="bean.service_charge_amt" /> 
			<s:textfield name="bean.service_charge_amt" size="5" maxlength="6"/>
			</td>
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="Destination Nepal/Bhutan" isRequired="true"/></td>
			<td width="250">
			<s:fielderror fieldName="bean.destination" /> 
			<s:select name="bean.destination" label="Destination Nepal/Bhutan"
			list="destinationDesc" listKey="key" listValue="value" headerKey="Y" />
			</td>
			</tr>
		</table>
	</div>
			<!-- Detail Ends -->
	
	<!-- DOD 1 starts -->
	<div class="tabbertab" style="height:360px;overflow: auto;">
	<H2>Service Charge Details</H2>
	<table>
	<!-- Hidden PK -->
	<s:hidden name="dodBean.chrge_serial_no" />
	<s:hidden name="dodBean.reqcoc_document_number" />
	<s:hidden name="dodBean.assess_document_number" />
	<s:hidden name="dodBean.reqcoc_amendment_number" />
	<s:hidden name="dodBean.assess_dtl_serial" />
	<!-- Hidden PK -->
	<tr>
		<td width="100"><g:Fieldlabel text="Service charge" isRequired="true"/></td>
		<td width="200">
		<s:fielderror fieldName="dodBean.chrge_desc" /> 
		<s:textfield name="dodBean.chrge_desc" size="15" maxlength="100"/>
		</td>
		
		<td width="100"><g:Fieldlabel text="Amount" /></td>
		<td width="200">
		<s:fielderror fieldName="dodBean.chrge_amount" /> 
		<s:textfield name="dodBean.chrge_amount" size="15" maxlength=""/>
		</td>
	</tr>
	</table>
	
	<table width="100%">
		<tr>
			<td align="right">
 				<g:MultiEntryButton task="okClickForDOD" 
	 								buttonId="portOperation.transaction.cargoChargeAssessmentEntry.assessmentDOD.ok" 
	 								buttonLabel="OK" 
	 								gridID="DOD_GRID"/>
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Service Charge Details:"
			fieldNames="chrge_desc,chrge_amount"
			columnNames="Service Charge,Charge Amount"
			columnLengths="20,20"
			hyperLinkdField="chrge_desc" 
			primaryKeys="chrge_serial_no,assess_document_number,reqcoc_document_number,reqcoc_amendment_number,assess_dtl_serial"
			actionName="CargoChargeAssesmentEntryDODAction.action" 
			task="onGridClickDOD" 
			tableHeightInPx="190"
			gridID="DOD_GRID"
			/>
	</div>
	<!-- DOD 1 ends -->
	

	</div></div>
	<table width=100% >
	   	<tr align="right">
			<td align=right>
				<g:SubmitButton buttonId="portOperation.transaction.cargoChargeAssessmentEntry.DOD.done" 
								buttonLabel="Done"/></td>
		</tr>
	</table>
  <g:PopupMessage height="100" width="40" top="70" left="140"/>  
   <table width="100%">
		<tr>
		<td align="right">	          
			<g:QuickLink text="Back to Assessment Header Show Page" 
			linkAccessId="portOperation.transaction.cargoChargeAssessmentEntry.show"
			task="show" />	          
		</td>
		</tr>
  </table>
 </s:form>
<jsp:include page="/jsp/common/footer.jsp"  />	
</body>
</html>
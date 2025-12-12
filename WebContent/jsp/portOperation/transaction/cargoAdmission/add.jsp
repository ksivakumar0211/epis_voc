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
	<s:form action="CargoAdmissionAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		
		<table>	
		<!-- R1 Start -->
		<tr>
		<td><g:Fieldlabel text="EA Application No" isRequired="true" /></td>
		<td width="350">
		<s:fielderror fieldName="bean.ea_appl_no" /> 
		<s:textfield name="bean.ea_appl_no" size="30" maxLength="10" readonly="true" cssClass="readOnlyTextBox" />
				<g:Lookup 
						  lookupID="lookupVCN"
				          fieldNames="ia_ea_no,ia_ea_date,item_no,description_of_goods,cargo_type_desc,uom_desc,package_desc,application_type,agent_name,uom_cd,package_cd,party_cd,cargo_type_cd,cargo_cd"
						  columnNames="EA Appl No,EA Date,Item No,Cargo Description,Cargo Type Description,UOM,Package,Application Type,Agent"
					      textFieldNames="bean.ea_appl_no,bean.ea_date_s,bean.item_no,bean.cargoDesc,f,bean.uomDesc,bean.packageDesc,a,b,bean.uom,bean.package_cd,c,d,e"
					      actionName="CargoAdmissionAction.action" 
					      task="lookupEA" 
						  lookupTitle="EA"
					      height="250"
					      width="750"
				/>
		</td>	
		<td><g:Fieldlabel text="EA Date" isRequired="true" />
		<td width="350">
		<s:fielderror fieldName="bean.ea_date_s" /> 
		<s:textfield name="bean.ea_date_s" size="20" maxLength="10" readonly="true" cssClass="readOnlyTextBox" />
		</td> 
		</tr>
		<!-- R1 End -->
		
		<!-- R2 Start -->
		<tr>
		<td><g:Fieldlabel text="Item No" isRequired="true" />
		<td width="350">
		<s:fielderror fieldName="bean.item_no" /> 
		<s:textfield name="bean.item_no" size="20" maxLength="10" readonly="true" cssClass="readOnlyTextBox" />
		</td> 
		
		<td><g:Fieldlabel text="Cargo Description" isRequired="true" />
		<td width="350">
		<s:fielderror fieldName="bean.cargoDesc" /> 
		<s:textfield name="bean.cargoDesc" size="20" maxLength="10" readonly="true" cssClass="readOnlyTextBox" 
		onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>
		</td> 
		
		<!-- R2 End -->
		<!-- R3 Start -->
			<tr>
				<td><g:Fieldlabel text="Uom" isRequired="true" /></td>
				<td width="350">
				<s:fielderror fieldName="bean.uomDesc" />
				<s:textfield name="bean.uomDesc" size="20" readonly="true" cssClass="readOnlyTextBox" 
				onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>
				<!--g:Lookup 
						  lookupID="lookupUom"
				          fieldNames="uom_desc,uom_cd,active_flag"
						  columnNames="UOM Description,UOM Code,Active"
					      textFieldNames="bean.uomDesc,bean.uom"
					      actionName="CargoAdmissionAction.action" 
					      task="lookupUom" 
						  lookupTitle="UOM"
					      height="200"
					      width="400"
				/-->
				</td>
			
				<td><g:Fieldlabel text="Package" isRequired="true" /></td>
				<td width="350">
				<s:fielderror fieldName="bean.packageDesc" />
				<s:textfield name="bean.packageDesc" size="20" readonly="true" cssClass="readOnlyTextBox" 
				onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>
				
				<!-- g:Lookup 
						  lookupID="lookupPackage"
				          fieldNames="package_type_desc,package_type_code,active_flag"
						  columnNames="Package Description,Package Code,Active"
					      textFieldNames="bean.packageDesc,bean.package_cd"
					      actionName="CargoAdmissionAction.action" 
					      task="lookupPackage" 
						  lookupTitle="Package"
					      height="200"
					      width="400"
				/-->
			
				<s:hidden name="a" />
				<s:hidden name="b" />
				<s:hidden name="bean.uom" />
				<s:hidden name="bean.package_cd" />
				<s:hidden name="c" />
				<s:hidden name="d" />
				<s:hidden name="e" />
				<s:hidden name="f" />
				</td>
			<!-- R3 End -->
		<!-- R4 Start -->
		<tr>			
		<td><g:Fieldlabel text="Admission Date" isRequired="true" /></td>
					<td>
					<s:fielderror fieldName="bean.admission_date_s" />
					<s:textfield name="bean.admission_date_s" size="20" maxLength="10" readonly="true" cssClass="readOnlyTextBox" />
					<input type=button class=calB onclick="g_Calendar.show(event,'bean.admission_date_s',false,'dd-mm-yyyy')" >
		</td>			
		
		<td><g:Fieldlabel text="Admission Qty" isRequired="true" /></td>
					<td width="350">
					<s:fielderror fieldName="bean.admission_qty" /> 
					<s:textfield name="bean.admission_qty" size="20" maxLength="10" />
		</td>
		
		<!-- R4 End -->
		
			<!-- R5 Start -->
				<tr>
			<td><g:Fieldlabel text="Position" isRequired="false" /></td>
				<td width="350">
				<s:fielderror fieldName="bean.positionDesc" />
				<s:textfield name="bean.positionDesc" size="20" readonly="true" cssClass="readOnlyTextBox" 
				onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"/>
				<s:hidden name="bean.position_id" />
				<g:Lookup 
						  lookupID="lookupPosition"
				          fieldNames="warehouse_desc,position_id,bay_desc,active_flag"
						  columnNames="Position Description,Position Code,Bay Description,Active"
					      textFieldNames="bean.positionDesc,bean.position_id"
					      actionName="CargoAdmissionAction.action" 
					      task="lookupPosition" 
						  lookupTitle="Position"
					      height="200"
					      width="400"
				/>
				</td>
				
				<td><g:Fieldlabel text="SB No" isRequired="true" /></td>
				<td width="350">
				<s:fielderror fieldName="bean.sb_no" />
				<s:textfield name="bean.sb_no" size="20" readonly="true" cssClass="readOnlyTextBox" />
				<g:Lookup 
						  lookupID="lookupSb"
				          fieldNames="sb_no,sb_date,invoice_serial_number,exporter_name,marks_numbers,item_no,itc_hs,item_description,quantity,unit_of_measurement,fob_value"
						  columnNames="SB No,SB Date,Invoice Serial No,Exporter Name,Marks Number,Item No,Itc Hs,Item Description,Quantity,Unit of Measurement,Fob Value"
					      textFieldNames="bean.sb_no,bean.sb_dt_s"
					      actionName="CargoAdmissionAction.action" 
					      task="lookupSb" 
						  lookupTitle="SB"
					      height="300"
					      width="650"
				/>
				</td>
				</tr>
				<!-- R5 End -->
				<!-- R6 Start -->
				<tr>
				<td><g:Fieldlabel text="SB Date" isRequired="true" /></td>
					<td width="350">
					<s:fielderror fieldName="bean.sb_dt_s" /> 
					<s:textfield name="bean.sb_dt_s" size="20" maxLength="10" readonly="true" cssClass="readOnlyTextBox" />
					</td>
				<td><g:Fieldlabel text="From Location" isRequired="false" /></td>
					<td width="350">
					<s:fielderror fieldName="bean.from_loc" /> 
					<s:textfield name="bean.from_loc" size="20" maxLength="20" />
				</td>
				</tr>
				<!-- R6 End -->
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="portOperation.transaction.cargoAdmission.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Cargo Admission Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Cargo Admission added by this user after his/her last login"
	    fieldNames="ea_appl_no,ea_date_s,admission_qty,admission_date_s,uom,uomDesc,sb_no,sb_dt_s,statusFlagDesc"
		columnNames="EA Application No,EA Date,Admission Quantity,Admission Date,UOM,UOM Description,SB No,SB Date,Active"
		columnLengths="10,10,10,10,10,10,10,10,10"
		hyperLinkdField="ea_appl_no" 
		primaryKeys="cargo_admision_doc_no"
		tableHeightInPx="300"
		actionName="CargoAdmissionAction.action" task="edit"
		
		deleteLinkAccessID="portOperation.transaction.storageOrder.delete"
		deleteLink="CargoAdmissionAction.action"
		deleteLinkTask="delete"
		deleteLinkToolTip="Click to delete this Record"
		deleteLinkConfirmationMsg="Are you sure to delete?" />
		
	<jsp:include page="/jsp/common/footer.jsp"  />
	


</body>
</html>
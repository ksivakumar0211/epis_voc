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
		<s:form action="LogSheetReconciliationAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="addSave" />
			<s:hidden name="pk" value="" />		
			
			<table>			
				
			
				<%-- ********************************************************
					 This Part of code is blocked by Achintya on 10-AUG-2012
				     as advised by Suman Da & Subhabrata Da.
				     ********************************************************
				     
				<!-- R1 Start -->
				
				<tr>
					<td><g:Fieldlabel text="VCN" isRequired="true" /></td>
					<td width="250px">
						<s:fielderror fieldName="bean.vcn" /> 
					    <s:textfield name="bean.vcn" size="25" readonly="true" cssClass="readOnlyTextBox" />
					    					    					    
					    <g:Lookup 
								lookupID="lookup_igm"
								fieldNames="vcn,igm_no,igm_date_s,line_no,sub_line_no,cargo_desc,tonnage"
								columnNames="VCN,IGM No,IGM Date,Line No,Sub Line No,Cargo Description,Tonnage"
								textFieldNames="bean.vcn,bean.igm_no,bean.igm_date_s,bean.line_no,bean.sub_line_no,bean.cargo_desc,bean.tonnage"
								actionName="LogSheetReconciliationAction.action" task="lookupIGM" 
								lookupTitle="IGM"
								height="200"
								width="600"											     
						/>
					</td>
									
					<td><g:Fieldlabel text="IGM No" /></td>
					<td width="250px">
					    <s:fielderror fieldName="bean.igm_no" /> 
					    <s:textfield name="bean.igm_no" size="25" readonly="true" cssClass="readOnlyTextBox" />					    			
					</td>
					
					<td><g:Fieldlabel text="IGM Date" /></td>
					<td width="250px">
						<s:fielderror fieldName="bean.igm_date_s" /> 
					    <s:textfield name="bean.igm_date_s" size="25" readonly="true" cssClass="readOnlyTextBox" />					    
					</td>	
				</tr>
				<!-- R1 End -->
				
				<!-- R2 Start -->
				<tr>	
					<td><g:Fieldlabel text="Line No" /></td>
					<td>
						<s:fielderror fieldName="bean.line_no" /> 
					    <s:textfield name="bean.line_no" size="25" readonly="true" cssClass="readOnlyTextBox" />					    
					</td>
								
					<td><g:Fieldlabel text="Sub Line No" /></td>
					<td>
					    <s:fielderror fieldName="bean.sub_line_no" /> 
					    <s:textfield name="bean.sub_line_no" size="25" readonly="true" cssClass="readOnlyTextBox" />					    
					</td>
					
					<td><g:Fieldlabel text="Cargo Description" /></td>
					<td>
						<s:fielderror fieldName="bean.cargo_desc" /> 
					    <s:textfield name="bean.cargo_desc" size="25" readonly="true" cssClass="readOnlyTextBox" />					    
					</td>	
				</tr>
				<!-- R2 End -->
				
				<!-- R3 Start -->
				<tr>
					<td><g:Fieldlabel text="Tonnage" /></td>
					<td>
						<s:fielderror fieldName="bean.tonnage" /> 
					    <s:textfield name="bean.tonnage" size="25" readonly="true" cssClass="readOnlyTextBox" />					    
					</td>
				</tr>				
				<!-- R3 End -->
				
				**************************
				Achintya End - 10-AUG-2012
				**************************
				--%>
				 
				<!-- R1 Start -->
				
				<tr>
					<td><g:Fieldlabel text="VCN" isRequired="true" /></td>
					<td width="300px">
						<s:fielderror fieldName="bean.vcn" /> 
					    <s:textfield name="bean.vcn" size="25" readonly="true" cssClass="readOnlyTextBox" />
					    					    					    
					    <g:Lookup 
								lookupID="lookup_vcn"
								fieldNames="vcn,ia_ea_no,item_no,ia_ea_date_s,application_type,cargo_desc,cargo_type_desc,quantity_weight,uom_desc,cargo_cd,cargo_type_cd,quantity_uom"
								columnNames="VCN,Import/Export No,Item No,Import/Export Application Date,Application Type,Cargo Desc,Cargo Type Desc,Quantity Weight,UOM"
								textFieldNames="bean.vcn,bean.ia_ea_no,bean.item_no,bean.ia_ea_date_s,applicationType,bean.cargoDesc,cargoTypeCdDesc,bean.iaea_quantity,bean.iaEAUOMDesc,bean.cargo_code,cargoTypeCd,bean.iaea_uom"
								actionName="LogSheetReconciliationAction.action" task="lookupIAEA" 
								lookupTitle="Import/Export Application"
								height="200"
								width="900"											     
						/>
						
					</td>								
					
					<!-- Hidden Fields required for only LOV - Start -->
						<s:hidden name="applicationType" />
						<s:hidden name="cargoTypeCd" />
						<s:hidden name="cargoTypeCdDesc" />
					<!-- Hidden Fields required for only LOV - End -->
									
					<td><g:Fieldlabel text="Import/Export Application No" /></td>
					<td>
					    <s:fielderror fieldName="bean.ia_ea_no" /> 
					    <s:textfield name="bean.ia_ea_no" size="25" readonly="true" cssClass="readOnlyTextBox" />					    			
					</td>
				</tr>
				<!-- R1 End -->
				
				<!-- R2 Start -->
				<tr>
					<td><g:Fieldlabel text="Item No" /></td>
					<td>
						<s:fielderror fieldName="bean.item_no" /> 
					    <s:textfield name="bean.item_no" size="25" readonly="true" cssClass="readOnlyTextBox" />					    
					</td>	
					
					<td><g:Fieldlabel text="Import/Export Application Date" /></td>
					<td>
						<s:fielderror fieldName="bean.ia_ea_date_s" /> 
					    <s:textfield name="bean.ia_ea_date_s" size="17" readonly="true" cssClass="readOnlyTextBox" />					    
					</td>
				</tr>
				<!-- R2 End -->
				
				<!-- R3 Start -->
				<tr>
					<td><g:Fieldlabel text="Cargo" /></td>
					<td>
					    <s:fielderror fieldName="bean.cargo_code" /> 
					    <s:hidden name="bean.cargo_code" />
					    <s:textfield name="bean.cargoDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />					    
					</td>
					
					<td><g:Fieldlabel text="Import/Export Application Quantity" /></td>
					<td>
						<s:fielderror fieldName="bean.iaea_quantity" />						
					    <s:textfield name="bean.iaea_quantity" size="25" readonly="true" cssClass="readOnlyTextBox" />					    
					</td>	
				</tr>
				<!-- R3 End -->
				
				<!-- R4 Start -->
				<tr>
					<td><g:Fieldlabel text="Import/Export Application UOM" /></td>
					<td>
						<s:fielderror fieldName="bean.iaea_uom" /> 
						<s:hidden name="bean.iaea_uom" />
					    <s:textfield name="bean.iaEAUOMDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />					    
					</td>					
				</tr>
				<!-- R4 End -->
			</table>
			
			<table width="100%">
				<tr>
					<td align="right">
						<%-- ********************************************************
							 This Part of code is blocked by Achintya on 10-AUG-2012
						     as advised by Suman Da & Subhabrata Da.
						     ********************************************************
						     
						<g:MultiLookup
							lookupID="lookup_logSheet"
						    fieldNames="logsheet_no,log_sheet_date_s,shift,location,cargo_srl_no,cargo_description,quantity,uom_desc,uom,location_cd"
							columnNames="Log Sheet No,Log Sheet Date,Shift,Location,Cargo Srl No.,Cargo Description,Quantity,UOM"
							actionName="LogSheetReconciliationAction.action" task="multiLookupLogSheet" 
							lookupTitle="Log Sheet"
							height="200"
							width="750"
							buttonLabel="Cargo Log Sheet"
							primaryKeys="logsheet_no,cargo_srl_no"
							
							paramFieldNames="VCN,IGM No,IGM Date,Line No,Sub Line No,Cargo Description,Tonnage"
							paramLists="bean.vcn,bean.igm_no,bean.igm_date_s,bean.line_no,bean.sub_line_no,bean.cargo_desc,bean.tonnage"
							
						/>
						
						**************************
						Achintya End - 10-AUG-2012
						**************************
						--%>
						
						<g:MultiLookup
							lookupID="lookup_logSheet"
						    fieldNames="logsheet_no,log_sheet_date_s,shift,location,cargo_srl_no,cargo_description,quantity,uom_desc,uom,location_cd"
							columnNames="Log Sheet No,Log Sheet Date,Shift,Location,Cargo Srl No.,Cargo Description,Quantity,UOM"
							actionName="LogSheetReconciliationAction.action" task="multiLookupLogSheet" 
							lookupTitle="Log Sheet"
							height="200"
							width="850"
							buttonLabel="Cargo Log Sheet"
							primaryKeys="logsheet_no,cargo_srl_no"
							
							paramFieldNames="VCN,Import/Export Application No,Item No,Import/Export Application Date,Cargo Description,Import/Export Quantity,Import/Export UOM"
							paramLists="bean.vcn,bean.ia_ea_no,bean.item_no,bean.ia_ea_date_s,bean.cargo_code,bean.iaea_quantity,bean.iaea_uom"							
						/>
					</td>
				</tr>
			</table>
			
			<g:Grid tableLabel="Log Sheet Reconciliation List"
				fieldNames="log_sheet_no,cargo_srl_no"
				columnNames="Log Sheet No,Cargo Srl. No"
				columnLengths="10,10"
				hyperLinkdField="" primaryKeys="reconcile_number"
				actionName="LogSheetReconciliationAction.action" task="onGridClickForZoneOnAddPage" 
				gridID="logSheetReconciliation_grid_id"
				tableHeightInPx="300"
			/>	
			
			<table width=100% >
				<tr>
					<td align=right><g:SubmitButton buttonId="portOperation.transaction.logSheetReconciliation.add.save" buttonLabel="Save"/></td>
				</tr>		
				<tr>
					<td align="right">			     
						<g:QuickLink text="Back to Log Sheet Reconciliation Show" 
				                 task="show" />	          
					</td>
				</tr>
			</table>	
		</s:form>
		<jsp:include page="/jsp/common/footer.jsp"  />
	</body>
</html>
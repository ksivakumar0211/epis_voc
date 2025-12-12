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
		<s:form action="LoadListGenerationAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="addSave" />
			<s:hidden name="pk" value="" />		
			<s:hidden name="lpk" value="" />
			
			<table>					
				<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="VCN" isRequired="true" /></td>
					<td width="250px">
						<s:fielderror fieldName="bean.vcn" /> 
						<s:textfield name="bean.vcn" size="17" readonly="true" cssClass="readOnlyTextBox" />		
						
						<g:Lookup 
							lookupID="lookup_vcn"
							fieldNames="calinv_vcn,vessel_name"
							columnNames="CALINV VCN,Vessel Name"
							textFieldNames="bean.vcn"
							actionName="LoadListGenerationAction.action" task="lookupVCN" 
							lookupTitle="VCN"
							height="200"
							width="350"											     
						/>				
					</td>
		
					<td><g:Fieldlabel text="Cargo Source" /></td>
					<td width="250px">
					    <s:fielderror fieldName="bean.cargo_source_flag" /> 
					    <s:select name="bean.cargo_source_flag" label="Cargo Source"
							list="cargoSourceFlagDesc" listKey="key" listValue="value" headerKey="L"
							onchange="clearField()"
						/>					    
					</td>
						
					<!-- Hide Log Sheet ID and Srl No. by Achintya on 23-AUG-2012, as requested by Subhabrata Da.
					 
					<td><g:Fieldlabel text="Log Sheet ID" /></td>
					<td>
					    <s:fielderror fieldName="bean.logsheet_id" />
					    <s:textfield name="bean.logsheet_id" size="20" readonly="true" cssClass="readOnlyTextBox" />
					    
					    
						<g:Lookup 
							lookupID="lookup_logSheet"
							fieldNames="logsheet_no,cargo_srl_no"
							columnNames="Log Sheet No,Cargo Srl No"
							textFieldNames="bean.logsheet_id,bean.srl_no"
							actionName="LoadListGenerationAction.action" task="lookupLogSheet" 
							lookupTitle="Log Sheet"
							height="200"
							width="270"											     
						/>	
					</td>
					 -->
					 
					<td><g:Fieldlabel text="IA/EA No" isRequired="true" /></td>
					<td>
					    <s:fielderror fieldName="bean.ia_ea_no" /> 
					    <s:textfield name="bean.ia_ea_no" size="20" readonly="true" cssClass="readOnlyTextBox" />		
					    
					    <g:Lookup 
							lookupID="lookup_iaEA"
							fieldNames="ia_ea_no,item_no,store_order_id,loc_name,loc_id"
							columnNames="IA/EA No,Item No,Store Order ID,Location"
							textFieldNames="bean.ia_ea_no,bean.item_no,bean.store_order_id,bean.locationName,bean.loc_id"
							actionName="LoadListGenerationAction.action" task="lookupIAEA" 
							lookupTitle="IA/EA"
							height="200"
							width="400"		
							
							paramFieldNames="Cargo Source"
							paramLists="bean.cargo_source_flag"									     
						/>				    
					</td>
					 
				</tr>
				<!-- R1 End -->
				
				<!-- R2 Start -->
				<tr>
					<!-- Hide Log Sheet ID and Srl No. by Achintya on 23-AUG-2012, as requested by Subhabrata Da.
					
					<td><g:Fieldlabel text="Srl No" /></td>
					<td>
						<s:fielderror fieldName="bean.srl_no" /> 
						<s:textfield name="bean.srl_no" size="3" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />		
									
					</td>
					 -->
					 <!-- Make Log Sheet ID & Srl No. as hidden field,by Achintya - 23-AUG-2012 - Start -->
					 <s:hidden name="bean.logsheet_id" />
					 <s:hidden name="bean.srl_no" />
					 <!-- Make Log Sheet ID & Srl No. as hidden field,by Achintya - 23-AUG-2012 - End -->
					 
						
					
					<td><g:Fieldlabel text="Item No" /></td>
					<td>
					    <s:fielderror fieldName="bean.item_no" />
					    <s:textfield name="bean.item_no" size="5" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
					</td>
					
					<td><g:Fieldlabel text="Store Order ID" /></td>
					<td>
						<s:fielderror fieldName="bean.store_order_id" /> 
						<s:textfield name="bean.store_order_id" size="11" readonly="true" cssClass="readOnlyTextBox" />		
									
					</td>
		
					<td><g:Fieldlabel text="Location" /></td>
					<td>
					    <s:fielderror fieldName="bean.loc_id" /> 
					    <s:hidden name="bean.loc_id" />
					    <s:textfield name="bean.locationName" size="25" readonly="true" cssClass="readOnlyTextBox" />				    		    
					</td>	
				</tr>
				<!-- R2 End -->
				
				<!-- R3 Start -->
				<tr>
					
					
					<td><g:Fieldlabel text="SB No" isRequired="true" /></td>
					<td>
					    <s:fielderror fieldName="bean.sb_no" />
					    <s:textfield name="bean.sb_no" size="7" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
					    
					    <g:Lookup 
							lookupID="lookup_sb"
							fieldNames="sb_no,sb_date_s"
							columnNames="SB No,SB Date"
							textFieldNames="bean.sb_no,bean.sb_dt_s"
							actionName="LoadListGenerationAction.action" task="lookupSB" 
							lookupTitle="Shipping Bill"
							height="200"
							width="200"											     
						/>	
					</td>
					
					<td><g:Fieldlabel text="SB Date" /></td>
					<td>
						<s:fielderror fieldName="bean.sb_dt_s" /> 
						<s:textfield name="bean.sb_dt_s" size="11" readonly="true" cssClass="readOnlyTextBox" />		
									
					</td>
		
					<td><g:Fieldlabel text="Cargo" isRequired="true" /></td>
					<td>
					    <s:fielderror fieldName="bean.cargo_cd" /> 
					    <s:hidden name="bean.cargo_cd" />
					    <s:textfield name="bean.cargoDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />		
					    
					    <g:Lookup 
							lookupID="lookup_cargo"
							fieldNames="cargo_cd_desc,cargo_cd"
							columnNames="Cargo Desc"
							textFieldNames="bean.cargoDesc,bean.cargo_cd"
							actionName="LoadListGenerationAction.action" task="lookupCargo" 
							lookupTitle="Cargo"
							height="200"
							width="270"											     
						/>				    
					</td>
				</tr>
				<!-- R3 End -->
				
				<!-- R4 Start -->
				<tr>
					<td><g:Fieldlabel text="Qty" isRequired="true" /></td>
					<td>
					    <s:fielderror fieldName="bean.qty" />
					    <s:textfield name="bean.qty" size="17" maxlength="16" cssClass="rightToLeft" />
					</td>
					
					<td><g:Fieldlabel text="UOM" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.uom" /> 
						<s:hidden name="bean.uom" />
						<s:textfield name="bean.uomDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />		
									
						<g:Lookup 
							lookupID="lookup_uom"
							fieldNames="uom_desc,uom_cd"
							columnNames="UOM"
							textFieldNames="bean.uomDesc,bean.uom"
							actionName="LoadListGenerationAction.action" task="lookupUOM" 
							lookupTitle="Cargo"
							height="200"
							width="270"											     
						/>
					</td>
		
					<td><g:Fieldlabel text="Pack Type" /></td>
					<td>
					    <s:fielderror fieldName="bean.pack_type" /> 
					    <s:textfield name="bean.pack_type" size="10" maxlength="10" />
					</td>
				</tr>
				<!-- R4 End -->
				
				<!-- R5 Start -->
				<tr>
					<td><g:Fieldlabel text="Status" /></td>					
					<td>	
						<s:fielderror fieldName="bean.status_flag" /> 				
						<s:select name="bean.status_flag" label="Status"
							list="statusFlagDesc" listKey="key" listValue="value" headerKey="D"
						/>
					</td>
				</tr>
				<!-- R5 End -->
				
				<tr>
					<td colspan="6" align="right">
						<g:SubmitButton buttonId="portOperation.transaction.loadListGeneration.add.save" buttonLabel="Save" />
					</td>
				</tr>
				
			</table>
			<br>
		</s:form>
		
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Load List Generation Show" 
				                 task="show" />	          
				</td>
			</tr>
		</table>
		
		<g:Grid tableLabel="Load List Generation added by this user after his/her last login"
		    fieldNames="load_list_id,vcn,cargo_source,ia_ea_no,item_no,store_order_id,loc_name,sb_no,sb_dt_s,cargo_desc,qty,uom,status"
			columnNames="Load List ID,VCN,Cargo Source,IA/EA No,Item No,Store Order ID,Location,SB No,SB Date,Cargo Description,Qty,UOM,Status"
			columnLengths="10,10,10,10,10,10,10,10,10,10,10,10,10"
			hyperLinkdField="load_list_id" primaryKeys="load_list_id"
			actionName="LoadListGenerationAction.action" task="edit" 
			
			tableHeightInPx="220"
		/>
			
		<jsp:include page="/jsp/common/footer.jsp"  />
	</body>
	
	<script>
			/* This function clears the data of some fields */
			function clearField()
			{	
				document.forms[0].elements['bean.ia_ea_no'].value = '';
				document.forms[0].elements['bean.item_no'].value = '';
				document.forms[0].elements['bean.store_order_id'].value = '';
				document.forms[0].elements['bean.locationName'].value = '';
				document.forms[0].elements['bean.loc_id'].value = '';
			}
	</script>		
</html>


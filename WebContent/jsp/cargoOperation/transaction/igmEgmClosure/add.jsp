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
	<s:form action="IgmEgmClosureAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />	
		
		<table>		
			<!-- R0 Start -->
			<tr>
				<td width="250"><g:Fieldlabel text="IA EA No." isRequired="true" /></td>
				<td width="270">
					<s:fielderror fieldName="bean.ia_ea_no" /> 
					<s:textfield name="bean.ia_ea_no" size="25" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
					
					<g:Lookup 
						  lookupID="lookUp_VesselNo"
				          fieldNames="ia_ea_no,agent_name,vessel_name,cargo_cd_desc,igm_sb_no,igm_date_s,line_no,sub_line_no,quantity_weight,original_fob_cif,quantity_uom,application_type,vessel_no,cargo_cd"
						  columnNames="IA EA No,CHA Name,Vessel Name,Cargo Name,Igm/SB/Custom Declared No,Igm/SB/Custom Declared Date,Igm/SB/Custom Declared Line No,Igm/SB/Custom Declared Sub Line No,Igm/SB/Custom Declared Quantity,Original Fob/Cif,Actual Quantity,IA/EA Flag"
					      textFieldNames="bean.ia_ea_no,bean.cha_name,bean.vesselNameDesc,bean.cargoNameDesc,bean.igm_sb_cust_dclr_no,bean.igm_sb_cust_dclr_date_s,bean.igm_sb_cust_dclr_line_no,bean.igm_sb_cust_dclr_sub_line_no,bean.igm_sb_cust_dclr_quantity,bean.original_fob_cif,bean.actual_quantity,bean.iaEaFlagDesc,bean.vessel_no,bean.cargo_cd"
					      actionName="IgmEgmClosureAction.action" 
					      task="lookUpVesselNo" 
						  lookupTitle="IA EA No."
					      height="400"
					      width="800"
					/>			    
				</td>
			</tr>
			<!-- R0 End -->
				
			<!-- R1 Start -->
			<tr>
				<td width="250"><g:Fieldlabel text="CHA Name" isRequired="false" /></td>
				<td width="270">
					<s:fielderror fieldName="bean.cha_name" /> 
					<s:textfield name="bean.cha_name" size="35" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
					<%-- 
					<g:Lookup 
						  lookupID="lookUp_VesselNo"
				          fieldNames="vessel_name,vessel_no"
						  columnNames="CHA Name,Vessel Name,Cargo Name,Igm/SB/Custom Declared No,Igm/SB/Custom Declared Date,Igm/SB/Custom Declared Line No,Igm/SB/Custom Declared Sub Line No,Igm/SB/Custom Declared Quantity,Actual Quantity,Original Fob/Cif"
					      textFieldNames="bean.cha_name,bean.vesselNameDesc,bean.cargoNameDesc,bean.igm_sb_cust_dclr_no,bean.igm_sb_cust_dclr_date_s,bean.igm_sb_cust_dclr_line_no,bean.igm_sb_cust_dclr_sub_line_no,bean.igm_sb_cust_dclr_quantity,bean.actual_quantity,bean.original_fob_cif,bean.vessel_no,bean.cargo_cd"
					      actionName="IgmEgmClosureAction.action" 
					      task="lookUpVesselNo" 
						  lookupTitle="Vessel Name"
					      height="500"
					      width="700"
					/>	 --%>		    
				</td>
				
				<td width="210"><g:Fieldlabel text="Vessel Name" isRequired="false" /></td>
				<td width="220">
					<s:fielderror fieldName="bean.vesselNameDesc" /> 
					<s:hidden name="bean.vessel_no" />
					<s:textfield name="bean.vesselNameDesc" size="20" maxlength="10" readonly="true" 
								cssClass="readOnlyTextBox" /> 
				</td>
			</tr>
			<!-- R1 End -->
			
			<!-- R2 Start -->
			<tr>	
				<td><g:Fieldlabel text="Cargo Name" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.cargoNameDesc" /> 
					<s:hidden name="bean.cargo_cd" />
					<s:textfield name="bean.cargoNameDesc" size="20" maxlength="10" readonly="true" 
								cssClass="readOnlyTextBox" /> 
				</td>
			
				<td><g:Fieldlabel text="Igm/SB/Custom Declared No" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.igm_sb_cust_dclr_no" /> 
					<s:textfield name="bean.igm_sb_cust_dclr_no" size="20" maxlength="10" readonly="true" 
								cssClass="readOnlyTextBox" /> 
				</td>
			</tr>
			<!-- R2 End -->	
			
			<!-- R3 Start -->
			<tr>	
				<td><g:Fieldlabel text="Igm/SB/Custom Declared Date" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.igm_sb_cust_dclr_date_s" /> 
					<s:textfield name="bean.igm_sb_cust_dclr_date_s" size="20" maxlength="10" readonly="true" 
								cssClass="readOnlyTextBox" /> 
				</td>
			
				<td><g:Fieldlabel text="Igm/SB/Custom Declared Line No" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.igm_sb_cust_dclr_line_no" /> 
					<s:textfield name="bean.igm_sb_cust_dclr_line_no" size="20" maxlength="10" readonly="true" 
								cssClass="readOnlyTextBox" /> 
				</td>
			</tr>
			<!-- R3 End -->	
			
			<!-- R4 Start -->
			<tr>	
				<td><g:Fieldlabel text="Igm/SB/Custom Declared Sub Line No" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.igm_sb_cust_dclr_sub_line_no" /> 
					<s:textfield name="bean.igm_sb_cust_dclr_sub_line_no" size="20" maxlength="10" readonly="true" 
								cssClass="readOnlyTextBox" /> 
				</td>
			
				<td><g:Fieldlabel text="Igm/SB/Custom Declared Quantity" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.igm_sb_cust_dclr_quantity" /> 
					<s:textfield name="bean.igm_sb_cust_dclr_quantity" size="20" maxlength="10" readonly="true" 
								cssClass="readOnlyTextBox" /> 
				</td>
			</tr>
			<!-- R4 End -->	
			
			<!-- R5 Start -->
			<tr>	
				<td><g:Fieldlabel text="Actual Quantity" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.actual_quantity" /> 
					<s:textfield name="bean.actual_quantity" size="20" maxlength="10" readonly="true" 
								cssClass="readOnlyTextBox" /> 
				</td>
			
				<td><g:Fieldlabel text="Original Fob/Cif" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.original_fob_cif" /> 
					<s:textfield name="bean.original_fob_cif" size="20" maxlength="10" readonly="true" 
								cssClass="readOnlyTextBox" /> 
				</td>
			</tr>
			<!-- R5 End -->	
			
			<!-- R6 Start -->
			<tr>	
				<td><g:Fieldlabel text="IA/EA Flag" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.iaEaFlagDesc" /> 
					<s:hidden name="bean.ia_ea_flag" />
					<s:textfield name="bean.iaEaFlagDesc" size="20" maxlength="10" readonly="true" 
								cssClass="readOnlyTextBox" /> 
				</td>
				
				<td><g:Fieldlabel text="Actual Fob/Cif" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.actual_fob_cif" /> 
					<s:textfield name="bean.actual_fob_cif" size="15" maxlength="10"  /> 
				</td>
			</tr>
			<!-- R6 End -->	
			
					
		</table>
		
	
	<table width="99%">
		<tr>
			<td align="center">
				<g:SubmitButton buttonId="cargoOperation.transaction.igmEgmClosure.add.save" 
				classStyle="button_example"
				buttonLabel="Save" />
			</td>
		</tr>
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Igm/Egm Closure Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	</s:form>

	
	<g:Grid tableLabel="Igm/Egm Closure added by this user after his/her last login :"
	    fieldNames="ia_ea_no,cha_name,vesselNameDesc,cargoNameDesc,igm_sb_cust_dclr_no,iaEaFlagDesc"
		columnNames="IA EA No.,CHA Name,Vessel Name,Cargo Name,Igm/SB/Custom Declared No,IA/EA Flag"
		columnLengths="20,25,20,20,10"
		hyperLinkdField="ia_ea_no" primaryKeys="igm_egm_closure_id"
		actionName="IgmEgmClosureAction.action" task="edit" 
		alternetText="No Igm/Egm Closure Found"
		tableHeightInPx="200" 	
		/> 
		
		<!-- conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"  -->
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

	<script>
		afterLookup("lookUp_VesselNo");
		function afterLookup(lookupID)
		{
			if(lookupID=="lookUp_VesselNo")
			{
				var iaea = document.getElementsByName('bean.iaEaFlagDesc')[0].value;
				if(iaea == 'Import')
					document.getElementsByName('bean.ia_ea_flag')[0].value = 'I';
				else if (iaea == 'Export')
					document.getElementsByName('bean.ia_ea_flag')[0].value = 'E';
				else if (iaea == 'Transhipment')
					document.getElementsByName('bean.ia_ea_flag')[0].value = 'T';
				
			}
		}
	</script>
	
</html>
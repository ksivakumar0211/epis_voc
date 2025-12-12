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
<s:form action="EquipmentDetailsAction" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />	
	<s:hidden name="lpk" value="" />
		
	<div align="center" >
	  <div align="left" style="width:99%" id="tabberidx" class="tabber">
		
		<!-- *** Equipment Details Header Tab Starts Here***  -->
		<div class="tabbertab" style="height:100px;overflow:auto">
		<H2>Equipment Type</H2>
	
		<table>
		<!-- R1 Starts -->
		<tr>
		    <td nowrap="nowrap"><g:Fieldlabel text="Equipment Type Code" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.equip_type_cd" /> 
				<s:textfield name="bean.equip_type_cd" size="11" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
			<td nowrap="nowrap"><g:Fieldlabel text="Description" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.equip_type_desc" /> 
				<s:textfield name="bean.equip_type_desc" size="40" maxlength="100"/> 
			</td>			
		</tr>
		<!-- R1 Ends -->
		<!-- R2 Starts -->
		<tr>
			<td><g:Fieldlabel text="Active" /></td>
			<td>
				<s:select name="bean.del_flag" label="Active"
					list="delFlagDesc" listKey="key" listValue="value" headerKey="N"
				/>
			</td>
		</tr>
		<!-- R2 Ends -->
		</table>	
	</div>
	<!-- *** Equipment Details Header Tab Ends Here *** -->
	
	<!-- ***  Equipment Details Detail Tab Starts Here *** -->
	<div class="tabbertab" style="height:350px;overflow: auto;" >
	<H2>Equipment Details</H2>
	<table>
		<!-- R1 Start -->
		<!-- Hidden Field (Composite PK):: equip_type_cd, equip_no -->
		<s:hidden name="selectedEquipmentDetailsDetailEBean.equip_type_cd"/>
		<s:hidden name="selectedEquipmentDetailsDetailEBean.status"/>	        
		
				
		<!-- Hidden Field (Audit Info Related):: created_by & created_on -->
		<s:hidden name="selectedEquipmentDetailsDetailEBean.created_by" />
		<s:hidden name="selectedEquipmentDetailsDetailEBean.created_on" />		
			<tr>
			    <td nowrap="nowrap" ><g:Fieldlabel text="Equipment Sub Type" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="selectedEquipmentDetailsDetailEBean.sub_type_cd" /> 
					<s:textfield name="selectedEquipmentDetailsDetailEBean.sub_type_cd" size="10" maxlength="10"/> 
				</td>
				<td nowrap="nowrap" ><g:Fieldlabel text="Equipment No" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="selectedEquipmentDetailsDetailEBean.equip_no" /> 
					<s:textfield name="selectedEquipmentDetailsDetailEBean.equip_no" size="30" maxlength="30"/> 
				</td>					
			</tr>
			<!-- R1 End -->
			<!-- R2 Start -->
				<tr>
					<td nowrap="nowrap" ><g:Fieldlabel text="Equipment Name" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="selectedEquipmentDetailsDetailEBean.equipment_name" /> 
						<s:textfield name="selectedEquipmentDetailsDetailEBean.equipment_name" size="30" maxlength="100"/> 
					</td>	
					<td nowrap="nowrap" ><g:Fieldlabel text="Make" /></td>
					<td>
						<s:fielderror fieldName="selectedEquipmentDetailsDetailEBean.equip_make" /> 
						<s:textfield name="selectedEquipmentDetailsDetailEBean.equip_make" size="30" maxlength="50"/> 
					</td>
				</tr>
			<!-- R2 End -->		
			<!-- R3 Start -->
			<tr>
			     <td nowrap="nowrap" ><g:Fieldlabel text="Manufacture Date" /></td>
				<td>
                    <s:fielderror fieldName="selectedEquipmentDetailsDetailEBean.manufacture_date_s" />
                    <s:textfield name="selectedEquipmentDetailsDetailEBean.manufacture_date_s" size="17" readonly="true" cssClass="readOnlyTextBox" />					 
                    <input type=button class=calB onclick="g_Calendar.show(event,'selectedEquipmentDetailsDetailEBean.manufacture_date_s',true,'dd-mm-yyyy')">
                </td>
				<td nowrap="nowrap" ><g:Fieldlabel text="Purchase Date" isRequired="false" /></td>
				<td>
                    <s:fielderror fieldName="selectedEquipmentDetailsDetailEBean.purchase_date_s" />
                    <s:textfield name="selectedEquipmentDetailsDetailEBean.purchase_date_s" size="17" readonly="true" cssClass="readOnlyTextBox" />					 
                    <input type=button class=calB onclick="g_Calendar.show(event,'selectedEquipmentDetailsDetailEBean.purchase_date_s',true,'dd-mm-yyyy')">
                  </td>	
			</tr>
			<!-- R3 End -->	
			<!-- R4 Start -->
			<tr>
			    <td nowrap="nowrap" ><g:Fieldlabel text="Warranty Date" /></td>
				<td>
                    <s:fielderror fieldName="selectedEquipmentDetailsDetailEBean.warranty_valid_date_s" />
                    <s:textfield name="selectedEquipmentDetailsDetailEBean.warranty_valid_date_s" size="17" readonly="true" cssClass="readOnlyTextBox" />					 
                    <input type=button class=calB onclick="g_Calendar.show(event,'selectedEquipmentDetailsDetailEBean.warranty_valid_date_s',true,'dd-mm-yyyy')">
                  </td>
				<td nowrap="nowrap" ><g:Fieldlabel text="Write Off Date" isRequired="false" /></td>
				<td>
                    <s:fielderror fieldName="selectedEquipmentDetailsDetailEBean.write_off_date_s" />
                    <s:textfield name="selectedEquipmentDetailsDetailEBean.write_off_date_s" size="17" readonly="true" cssClass="readOnlyTextBox" />					 
                    <input type=button class=calB onclick="g_Calendar.show(event,'selectedEquipmentDetailsDetailEBean.write_off_date_s',true,'dd-mm-yyyy')">
                  </td>
			</tr>
			<!-- R4 End -->	
			<!-- R5 Start -->
			<tr>
				<td nowrap="nowrap" ><g:Fieldlabel text="Capacity" isRequired="false" /></td>
				<td width="300">
					<s:fielderror fieldName="selectedEquipmentDetailsDetailEBean.hauling_capacity" />
					<s:textfield name="selectedEquipmentDetailsDetailEBean.hauling_capacity" size="8" maxlength="8" />									
				</td>
				
				<td nowrap="nowrap" ><g:Fieldlabel text="UOM" /></td>
				<td width="300">
					<s:fielderror fieldName="selectedEquipmentDetailsDetailEBean.uomDesc" />
					<s:textfield name="selectedEquipmentDetailsDetailEBean.uomDesc" size="25" readonly="true"
						         cssClass="readOnlyTextBox" />
					
					<s:hidden name="selectedEquipmentDetailsDetailEBean.uom_cd"/>
					
						         
					<g:Lookup 
							  lookupID="lookup_uom"
					          fieldNames="uom_desc,uom_cd"
							  columnNames="UOM Description"
						      textFieldNames="selectedEquipmentDetailsDetailEBean.uomDesc,selectedEquipmentDetailsDetailEBean.uom_cd"
						      actionName="EquipmentDetailsAction.action" task="lookupUOM" 
							  lookupTitle="uom"
						      height="200"
						      width="230"
					/>
				</td>
			</tr>
			<!-- R5 End -->				
			<!-- R6 Start -->
			<tr>
			    <td nowrap="nowrap" ><g:Fieldlabel text="Reference No." /></td>
				<td>
					<s:fielderror fieldName="selectedEquipmentDetailsDetailEBean.reference_no" /> 
					<s:textfield name="selectedEquipmentDetailsDetailEBean.reference_no" size="20" maxlength="20"/> 
				</td>
				<td nowrap="nowrap" ><g:Fieldlabel text="Reference Date" isRequired="false" /></td>
				<td>
                    <s:fielderror fieldName="selectedEquipmentDetailsDetailEBean.reference_date_s" />
                    <s:textfield name="selectedEquipmentDetailsDetailEBean.reference_date_s" size="17" readonly="true" cssClass="readOnlyTextBox" />					 
                    <input type=button class=calB onclick="g_Calendar.show(event,'selectedEquipmentDetailsDetailEBean.reference_date_s',true,'dd-mm-yyyy')">
                  </td>								
			</tr>
			<!-- R6 End -->	
			<!-- R7 Start -->
			<tr>							   
				<td nowrap="nowrap" ><g:Fieldlabel text="Last Check Date" isRequired="false" /></td>
				<td>
                    <s:fielderror fieldName="selectedEquipmentDetailsDetailEBean.last_check_date_s" />
                    <s:textfield name="selectedEquipmentDetailsDetailEBean.last_check_date_s" size="17" readonly="true" cssClass="readOnlyTextBox" />					 
                    <input type=button class=calB onclick="g_Calendar.show(event,'selectedEquipmentDetailsDetailEBean.last_check_date_s',true,'dd-mm-yyyy')">
                  </td>	
                  <td nowrap="nowrap" ><g:Fieldlabel text="Cost" /></td>
				<td>
					<s:fielderror fieldName="selectedEquipmentDetailsDetailEBean.equip_cost" /> 
					<s:textfield name="selectedEquipmentDetailsDetailEBean.equip_cost" size="10" maxlength="10"/> 
				</td>							
			</tr>
			<!-- R7 End -->	
			<!-- R8 Start -->
			<tr>
			    <td><g:Fieldlabel text="Active" /></td>
				<td>
					<s:fielderror fieldName="selectedEquipmentDetailsDetailEBean.del_flag" />
					<s:select name="selectedEquipmentDetailsDetailEBean.del_flag" label="Active"
						list="delFlagDesc" listKey="key" listValue="value" headerKey="N"
					/>
				</td>
			</tr>
			<!-- R8 End -->			
		</table>
		
		<table width="100%">
		<tr>
		 	<td align="right">	 		
				<g:MultiEntryButton task="onOkClickForEquipmentDetailsOnEditPage" buttonId="equipment.master.equipdetails.detailtab.ok" buttonLabel="OK" gridID="equipmentDetails_grid_id"/>
		
			</td>
	 	</tr>	 
		</table>
		
		<g:Grid tableLabel="Equipment Detail List"
	    fieldNames="equip_no,sub_type_desc,purchase_date_s,warranty_valid_date_s,hauling_capacity,uomDesc,write_off_date_s,delFlagDesc"
		columnNames="Equipment No.,Equipment Sub Type,Purchase Date,Warranty Date,Capacity,UOM,Write Off date,Active"
		columnLengths="20,20,10,10,10,10,10,10"
		hyperLinkdField="equip_no" primaryKeys="equip_type_cd,equip_no"
		actionName="EquipmentDetailsAction.action" task="onGridClickForEquipmentDetailsOnEditPage" 
		gridID="equipmentDetails_grid_id"
        tableHeightInPx="160" 
        conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
		/>	
	
		</div>
		<!-- ***  Equipment Details Detail Tab Ends Here *** -->
		</div></div>
		<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="equipment.master.equipdetails.edit.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Equipment Details Show" task="show" />	          
			</td>
		</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 

</s:form>
<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>
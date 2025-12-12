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
<s:form action="RentalOrderGenerationAction" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	<s:hidden name="bean.equip_rent_order_no" />	
	<s:hidden name="bean.zone_id" />	
		
	<div align="center" >
	  <div align="left" style="width:99%" id="tabberidx" class="tabber">
		
		<!-- *** Header Tab Starts Here *** -->
					<div class="tabbertab" style="height:100px;overflow:auto">
						<H2>Header</H2>
						<table>	
						     <tr>
						    <td>&nbsp;</td>
						    </tr>		
							<!-- R1 Start -->
							<tr>
								<td><g:Fieldlabel text="Rent Application Id" isRequired="true" /></td>
								<td width="300">
									<s:fielderror fieldName="bean.equip_rent_appl_id" />
									<s:textfield name="bean.equip_rent_appl_id" size="20" readonly="true"  cssClass="readOnlyTextBox" />
									<g:Lookup 
											  lookupID="lookup_RentApplicationId"
									          fieldNames="equip_rent_appl_id,equipTypeDesc,equip_type_cd"
											  columnNames="Application Id,Equipment Type"
										      textFieldNames="bean.equip_rent_appl_id,rentOrderDetailEBean.equipTypeDesc,rentOrderDetailEBean.equip_type_cd"
										      actionName="RentalOrderGenerationAction.action" task="lookupRentApplId" 
											  lookupTitle="Rent Application Id"
										      height="200"
										      width="500"
									/>
								</td>
								<td nowrap="nowrap"><g:Fieldlabel text="Private or Govt" /></td>
								<td>
									<s:select name="bean.pvt_govt_flag" label="PvtGovtFlagDesc"
										list="pvtGovtFlagDesc" listKey="key" listValue="value" headerKey="P"
									/>
								</td>
							</tr>
							<!-- R1 End -->				
						</table>
					</div>
					<!-- *** Header Tab Ends Here *** -->
	
				<!-- ***  Equipment Tab Starts Here *** -->
				<div class="tabbertab" style="height:300px;overflow: auto;" >
				<H2>Detail</H2>
				<table>
				<!-- R1 Start -->
				             <!-- Hidden Field (Composite PK):: equip_rent_order_no, rent_order_srl_no -->
							<s:hidden name="rentOrderDetailEBean.equip_rent_order_no"/>
									
							<!-- Hidden Field (Audit Info Related):: created_by & created_on -->
							<s:hidden name="rentOrderDetailEBean.created_by" />
							<s:hidden name="rentOrderDetailEBean.created_on" />
							<tr>
								<td nowrap="nowrap" ><g:Fieldlabel text="Equipment Type" isRequired="true" /></td>
								<td width="300">
									<s:fielderror fieldName="rentOrderDetailEBean.equipTypeDesc" />
									<s:textfield name="rentOrderDetailEBean.equipTypeDesc" size="25" readonly="true" cssClass="readOnlyTextBox" />									
									<s:hidden name="rentOrderDetailEBean.equip_type_cd" />
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="Equipment No" isRequired="true" /></td>
								<td>
									<s:fielderror fieldName="rentOrderDetailEBean.equip_no" /> 
									<s:textfield name="rentOrderDetailEBean.equip_no" size="30" maxlength="30" readonly="true" cssClass="readOnlyTextBox"/> 
									<g:Lookup 
										  lookupID="lookup_EqNo"
								          fieldNames="equip_no"
										  columnNames="Equipment No."
									      textFieldNames="rentOrderDetailEBean.equip_no"
									      actionName="RentalOrderGenerationAction.action" task="lookupEquipmentDesc" 
									      paramLists="rentOrderDetailEBean.equip_type_cd" 
						                  paramFieldNames="Equipment Type"
										  lookupTitle="Equipment No"
									      height="200"
									      width="230"
									/>
								</td>	
							</tr>
							<!-- R1 End -->	
							<!-- R2 Start -->
							<tr>
								<td nowrap="nowrap" ><g:Fieldlabel text="Effective Start Date" isRequired="true" /></td>
								<td>
									<s:fielderror fieldName="rentOrderDetailEBean.effective_start_date_s" /> 
									<s:textfield name="rentOrderDetailEBean.effective_start_date_s" size="17" readonly="true" cssClass="readOnlyTextBox" /> 
									<input type=button class=calB onclick="g_Calendar.show(event,'rentOrderDetailEBean.effective_start_date_s',true,'dd-mm-yyyy')">
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="Effective End Date" isRequired="true" /></td>
								<td>
									<s:fielderror fieldName="rentOrderDetailEBean.effective_end_date_s" /> 
									<s:textfield name="rentOrderDetailEBean.effective_end_date_s" size="17" readonly="true" cssClass="readOnlyTextBox" /> 
									<input type=button class=calB onclick="g_Calendar.show(event,'rentOrderDetailEBean.effective_end_date_s',true,'dd-mm-yyyy')">
								</td>	
							</tr>
							<!-- R2 End -->		
							<!-- R3 Start -->
							<tr>							     			   		
								<td><g:Fieldlabel text="Remarks" /></td>
								<td width="300">
									<s:fielderror fieldName="rentOrderDetailEBean.remarks" />
									<s:textarea name="rentOrderDetailEBean.remarks" rows="2" cols="25" onkeypress="return imposeTextAreaMaxLength(event, this, 100);"/>
								</td>
							</tr>
							<!-- R3 End -->											
			</table>
		
		<table width="100%">
		<tr>
		 	<td align="right">	 		
				<g:MultiEntryButton task="onOkClickForRentalOrderGenerationOnEditPage" buttonId="equipment.transaction.rentalOrderGeneration.detailtab.ok" buttonLabel="OK" gridID="rentalOrderGent_grid_id" />
		
			</td>
	 	</tr>	 
		</table>
		
		<g:Grid tableLabel="Rental Order Generation Detail List"
		    fieldNames="equipTypeDesc,equip_no,effective_start_date_s,effective_end_date_s"
			columnNames="Equipment Type,Equipment No,Effective Start Date,Effective End Date"
			columnLengths="10,10,10,10,10"
			hyperLinkdField="equipTypeDesc" primaryKeys="equip_rent_order_no,rent_order_srl_no"
			actionName="RentalOrderGenerationAction.action" task="onGridClickForRentalOrderGenerationOnEditPage" 
			gridID="rentalOrderGent_grid_id"
	        tableHeightInPx="160" 
	        
	        deleteLink="RentalOrderGenerationAction.action"
			deleteLinkTask="onGridDeleteClickForRentalOrderGeneration"
			deleteLinkToolTip="Click to Delete this Rental Order Generation detail"
			deleteLinkConfirmationMsg="Sure To Delete Parmanently ?"
			/>
	
		</div>
		<!-- ***  Detail Tab Ends Here *** -->
		</div></div>
		<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="equipment.transaction.rentalOrderGeneration.edit.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Equipment Requisition Show" task="show" />	          
			</td>
		</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 

</s:form>
<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>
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
	<s:form action="CargoReleaseAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		
		<table>	
		<!-- R1 Start -->
		<tr>
		<s:hidden name="bean.release_id" />
		<td><g:Fieldlabel text="Release Date" isRequired="true" /></td>
		<td width="350">
		<s:fielderror fieldName="bean.release_date_s" /> 
		<s:textfield name="bean.release_date_s" size="20" maxLength="10" readonly="true" cssClass="readOnlyTextBox" />
		<input type=button class=calB onclick="g_Calendar.show(event,'bean.release_date_s',false,'dd-mm-yyyy')" >
		</td>	
		<td><g:Fieldlabel text="Store Oder Id" isRequired="true" />
		<td width="350">
				<s:fielderror fieldName="bean.store_order_id" />
				<s:textfield name="bean.store_order_id" size="20" readonly="true" cssClass="readOnlyTextBox" />
				<g:Lookup 
						  lookupID="lookupStoreOrder"
				          fieldNames="i_e_t_flag,store_order_id,ia_ea_no,application_date_s,item_no,igm_no,igm_date_s,line_no,sub_line_no,cargo_cd_desc,sb_no,sb_date_s,uom_desc,vcn,party_name,quantity,alloc_from_date_s,alloc_to_date_s,cargo_cd,uom,party_cd,be_no,be_qty"
						  columnNames="IET Flag,Store Order Id,IA/EA No,IA/EA Date,Item No,IGM No,IGM Date,Line No,Sub Line No,Cargo Description,SB No,SB Date,UOM,VCN,Agent,Quantity,Allocation From,Allocation To,Cargo Code,UOM Code,Agent Code,BE No.,BE Qty "
					      textFieldNames="bean.i_e_t_flag,bean.store_order_id,bean.ia_ea_no,bean.ia_ea_date_s,bean.item_no,bean.igm_no,bean.igm_date_s,bean.line_no,bean.sub_line_no,bean.cargoDesc,bean.sb_no,bean.sb_date_s,bean.uomDesc,a,b,bean.quantity,d,e,bean.cargo_cd,bean.uom,f,bean.be_no,bean.be_qty"
					      actionName="CargoReleaseAction.action" 
					      task="lookupStoreOrder" 
						  lookupTitle="Store Order"
					      height="300"
					      width="800"
				/>
		</td>
		</tr>
		<!-- R1 End -->
		
		<!-- R2 Start -->
		<tr>
		<td><g:Fieldlabel text="IET Flag" isRequired="true" /></td>
					<td width="350">
					<s:fielderror fieldName="bean.i_e_t_flag" /> 
					
					<s:textfield name="bean.i_e_t_flag" size="20" readonly="true" cssClass="readOnlyTextBox" />
					</td>
		
		<td><g:Fieldlabel text="IA/EA No" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.ia_ea_no" /> 
					<s:textfield name="bean.ia_ea_no" size="30" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
					<!--g:Lookup 
						  lookupID="lookupIgm"
				          fieldNames="ia_ea_no,application_date_s,item_no,igm_sb_no,igm_date_s,line_no,sub_line_no,cargo_desc,cargo_cd,be,out_of_charge_no,out_of_charge_type,out_of_charge_date_s,bill_of_lading_no,bill_of_lading_date_s"
						  columnNames="IA/EA No,IA/EA Date,Item No,IGM No,IGM Date,Line No,Sub Line No,Cargo Description,Cargo Code,BE,Out of Charge No,Out of Charge Type,Out of Charge Date,Bill of Lading,Bill of Lading Date"
					      textFieldNames="bean.ia_ea_no,bean.ia_ea_date_s,bean.item_no,bean.igm_no,bean.igm_date_s,bean.line_no,bean.sub_line_no,bean.cargoDeac,bean.cargo_cd"
					      actionName="CargoReleaseAction.action" 
					      task="lookupIgm" 
						  lookupTitle="IGM"
					      height="300"
					      width="850"
					      paramFieldNames="IET Flag"
						  paramLists="bean.i_e_t_flag"
				/-->
				</td>
				
		<!-- R2 End -->
		<!-- R3 Start -->
		<tr>			
		<td><g:Fieldlabel text="IA/EA Date" isRequired="true" /></td>
					<td>
					<s:fielderror fieldName="bean.ia_ea_date_s" />
					<s:textfield name="bean.ia_ea_date_s" size="20" maxLength="10" readonly="true" cssClass="readOnlyTextBox" />
		</td>			
		
		<td><g:Fieldlabel text="Item No" isRequired="true" /></td>
					<td width="350">
					<s:fielderror fieldName="bean.item_no" /> 
					<s:textfield name="bean.item_no" size="20" maxLength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
		</td>
		
		<!-- R3 End -->
		<!-- R4 Start -->
			<tr>
				<td><g:Fieldlabel text="IGM No" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.igm_no" /> 
					<s:textfield name="bean.igm_no" size="20" maxLength="10"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
			
				<td><g:Fieldlabel text="IGM Date" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.igm_date_s" /> 
					<s:textfield name="bean.igm_date_s" size="20" maxLength="10"  readonly="true" cssClass="readOnlyTextBox" />
			<!-- R4 End -->
			<!-- R5 Start -->
				<tr>
			<td><g:Fieldlabel text="Line No" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.line_no" /> 
					<s:textfield name="bean.line_no" size="20" maxLength="10"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
				
				<td><g:Fieldlabel text="Sub Line No" isRequired="false" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.sub_line_no" /> 
					<s:textfield name="bean.sub_line_no" size="20" maxLength="10"  readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
				</tr>
				<!-- R5 End -->
				<!-- R6 Start -->
				<tr>
				<td><g:Fieldlabel text="Cargo Description" isRequired="true" /></td>
					<td width="350">
					<s:fielderror fieldName="bean.cargoDesc" /> 
					<s:textfield name="bean.cargoDesc" size="20" maxLength="10" readonly="true" cssClass="readOnlyTextBox"
					onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />
					</td>
					
				<td><g:Fieldlabel text="SB No" isRequired="false" /></td>
				<td width="350">
				<s:fielderror fieldName="bean.sb_no" />
				<s:textfield name="bean.sb_no" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
				<!-- g:Lookup 
						  lookupID="lookupSb"
				          fieldNames="sb_no,sb_date,application_date_s"
						  columnNames="SB No,SB Date,Application Date"
					      textFieldNames="bean.sb_no,bean.sb_date_s"
					      actionName="CargoReleaseAction.action" 
					      task="lookupSb" 
						  lookupTitle="SB"
					      height="200"
					      width="350"
				/-->
				</td>
				</tr>
				<!-- R6 End -->
				<!-- R7 Start -->
				<tr>
				<td><g:Fieldlabel text="SB Date" isRequired="false" /></td>
					<td width="350">
					<s:fielderror fieldName="bean.sb_date_s" /> 
					<s:textfield name="bean.sb_date_s" size="20" maxLength="10" readonly="true" cssClass="readOnlyTextBox" />
					</td>
				<td><g:Fieldlabel text="Quantity" isRequired="true" /></td>
				<td width="350">
				<s:fielderror fieldName="bean.quantity" />
				<s:textfield name="bean.quantity" size="20" maxLength="15" cssClass="rightToLeft"/>
				</td>
				</tr>
				<!-- R7 End -->
				<!-- R8 Start -->
				<tr>
				<td><g:Fieldlabel text="Uom" isRequired="true" /></td>
				<td width="350">
				<s:fielderror fieldName="bean.uomDesc" />
				<s:textfield name="bean.uomDesc" size="20" readonly="true" cssClass="readOnlyTextBox" 
				onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />
				
				<s:hidden name="a" />
				<s:hidden name="b" />
				<s:hidden name="c" />
				<s:hidden name="d" />
				<s:hidden name="e" />
				<s:hidden name="bean.cargo_cd" />
				<s:hidden name="bean.uom" />
				<s:hidden name="f" />
				
				<!-- g:Lookup 
						  lookupID="lookupUom"
				          fieldNames="uom_desc,uom_cd,active_flag"
						  columnNames="UOM Description,UOM Code,Active"
					      textFieldNames="bean.uomDesc,bean.uom"
					      actionName="CargoReleaseAction.action" 
					      task="lookupUom" 
						  lookupTitle="UOM"
					      height="200"
					      width="400"
				/>
				</td-->
				<td><g:Fieldlabel text="To Location" isRequired="false" /></td>
					<td width="350">
					<s:fielderror fieldName="bean.to_loc" /> 
					<s:textfield name="bean.to_loc" size="20" maxLength="20" />
				</td>
				</tr>
				<!-- R8 End -->
				
				<!-- R9 Start -->
				<tr>
				<td><g:Fieldlabel text="Shipment Release Flag" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.shipment_release_flg" /> 
					<s:select name="bean.shipment_release_flg" label="Shipment Release Flag"
						list="shipmentReleaseFlagDesc" listKey="key" listValue="value" headerKey="Y" />	 
					</td>
				<td><g:Fieldlabel text="BE No." isRequired="false" /></td>
					<td width="350">
					<s:fielderror fieldName="bean.be_no" /> 
					<s:textfield name="bean.be_no" size="20" maxLength="10" readonly="true" cssClass="readOnlyTextBox" />
					</td>
				</tr>
				
				<!-- R9 End -->
				<tr>
				<td><g:Fieldlabel text="BE Qty" isRequired="false" /></td>
					<td width="350">
					<s:fielderror fieldName="bean.be_qty" /> 
					<s:textfield name="bean.be_qty" size="20" maxLength="10" readonly="true" cssClass="readOnlyTextBox" />
					</td>
			<tr>
			<tr>
				<td colspan="4" align="right">
					<g:SubmitButton buttonId="portOperation.transaction.cargoRelease.add.save" buttonLabel="Save" />
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Cargo Release Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Cargo Release added by this user after his/her last login"
	    fieldNames="release_id,release_date,store_order_id,ia_ea_no,ia_ea_date_s,item_no,cargoDesc,quantity,uomDesc"
		columnNames="Release Id,Release Date,Store Order Id,IA/EA No,IA/EA Date,Item No,Cargo,Quantity,UOM"
		columnLengths="10,15,10,10,10,10,10,10,10"
		hyperLinkdField="release_id" 
		primaryKeys="release_id"
		tableHeightInPx="300"
		actionName="CargoReleaseAction.action" task="edit"
		
		deleteLinkAccessID="portOperation.transaction.cargoRelease.delete"
		deleteLink="CargoReleaseAction.action"
		deleteLinkTask="delete"
		deleteLinkToolTip="Click to delete this Record"
		deleteLinkConfirmationMsg="Are you sure to delete?" />
		
	<jsp:include page="/jsp/common/footer.jsp"  />
	
<script type="text/javascript">

/*function makeClear()
{
	document.forms[0].elements['bean.store_order_id'].value = "";
	document.forms[0].elements['bean.ia_ea_no'].value = "";
	document.forms[0].elements['bean.ia_ea_date_s'].value = "";
	document.forms[0].elements['bean.item_no'].value = "";
	document.forms[0].elements['bean.igm_no'].value = "";
	document.forms[0].elements['bean.igm_date_s'].value = "";
	document.forms[0].elements['bean.line_no'].value = "";
	document.forms[0].elements['bean.sub_line_no'].value = "";
	document.forms[0].elements['bean.cargoDesc'].value = "";
	document.forms[0].elements['bean.cargo_cd'].value = "";
	document.forms[0].elements['bean.sb_no'].value = "";
	document.forms[0].elements['bean.sb_date_s'].value = "";
	document.forms[0].elements['bean.uomDesc'].value = "";
	document.forms[0].elements['bean.uom'].value = "";
}*/

	  
</script>

</body>
</html>
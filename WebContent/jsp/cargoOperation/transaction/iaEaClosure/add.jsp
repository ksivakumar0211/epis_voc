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
<!-- // Priyanka Starts as per instruction of Suman da @ 17.05.2013 : starts//	 -->
	<script src="<%=request.getContextPath()%>/js/jquery-ui-1.10.2.custom.js"></script>
	<link href="<%=request.getContextPath()%>/css/smoothness/jquery-ui-1.10.2.custom.css" rel="stylesheet" media="screen" />
	
	<style>
	.acSpanHdr
	{
		border:1px solid black;display: inline-block;margin-right:2px;background:gray;color:white;padding-bottom:3px
	}
	.acSpanDtl
	{
		border:1px solid;display: inline-block;margin-right:2px;
	}
	.ui-autocomplete{overflow-y: auto;overflow-x: hidden;max-height: 250px;height: 250px;}
	</style>
<!-- // Priyanka Starts as per instruction of Suman da @ 17.05.2013 : ends//	 -->	
	<s:form action="IaEaClosureAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />		
		<s:hidden name="lpk" value="" />	
		<s:hidden name="pageName" value="add" />
		<s:hidden name="bean.anchorageDate_s" />  
		<s:hidden name="bean.vcn" />  
		
		<div class="tabbertab" style="height: 480px; overflow: auto;border-width: 1px; border-style: solid; border-color: #3E6599">
		<table>
		<tr>
			<td width="150"><g:Fieldlabel text="Vessel&nbsp;No" isRequired="true" /></td>
				<td width="250">
				<s:fielderror fieldName="bean.vesselNo" /> 
				<s:textfield name="bean.vesselNo" size="20" onblur="afterLookup('lookUpVesselNo')"/>      
				<g:Lookup 
						  lookupID="lookUpVesselNo"
				          fieldNames="vessel_no,vessel_name,st_agent,anchorage_date_s,vcn"
						  columnNames="Vessel No,Vessel Name"
					      textFieldNames="bean.vesselNo,bean.vesselName,bean.stAgent,bean.anchorageDate_s,bean.vcn,dtlBean.ia_ea_no,dtlBean.cha_name,dtlBean.cargoNameDesc,dtlBean.cargo_cd,dtlBean.igm_sb_cust_dclr_no,dtlBean.igm_sb_cust_dclr_date_s,dtlBean.filed_quantity,dtlBean.actual_quantity,dtlBean.filed_qty_mt,dtlBean.actual_qty_mt,dtlBean.filed_fob_cif,dtlBean.actual_fob_cif"
					      actionName="IaEaClosureAction.action" 
					      task="lookUpVesselNo" 
						  lookupTitle="Vessel No"
					      height="300"
					      width="800"
				/>
			</td>
			<td width="150"><g:Fieldlabel text="Vessel&nbsp;Name" /></td>
				<td width="250">
				<s:fielderror fieldName="bean.vesselName"  /> 
				<s:textfield name="bean.vesselName" size="25" readonly="true" cssClass="readOnlyTextBox"
				onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />  
				</td>
				<s:hidden name="bean.stAgent" />
<%-- 				<td width="150"><g:Fieldlabel text="Steamer&nbsp;Agent" /></td> --%>
<!-- 				<td width="250"> -->
<%-- 				<s:textfield name="bean.stAgent" size="25" readonly="true" cssClass="readOnlyTextBox" --%>
<!-- 				onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()" />  -->
<!-- 				</td> -->
				</tr>
	</table>
		<div align="center" >
		<div align="left" style="width:99%" id="tabberidx" class="tabber">
		<div class="tabbertab" style="height:220px;overflow: auto;" >
	<H2>IA/EA Closure</H2>
		<table>		
			
			<s:hidden name="dtlBean.zone_id" />	
			<s:hidden name="dtlBean.vesselNameDesc"  />
			<s:hidden name="dtlBean.ia_ea_flag" />
			<s:hidden name="dtlBean.igm_sb_cust_dclr_line_no" />
			<s:hidden name="dtlBean.igm_sb_cust_dclr_sub_line_no" />
			<s:hidden name="dtlBean.igm_sb_cust_dclr_quantity" />
			 
<!-- 			<tr> -->
<%-- 				<td><g:Fieldlabel text="IA/EA Flag" isRequired="false" /></td> --%>
<!-- 				<td> -->
<%-- 					<s:fielderror fieldName="dtlBean.iaEaFlagDesc" />  --%>
<%-- 					<s:textfield name="dtlBean.iaEaFlagDesc" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>   --%>
<!-- 				</td> -->
<!-- 			</tr> -->
			
			<tr>
				<td width="250"><g:Fieldlabel text="IA EA No" isRequired="true" /></td>
				<td width="270">
					<s:fielderror fieldName="dtlBean.ia_ea_no" /> 
					<s:textfield name="dtlBean.ia_ea_no" size="25" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>  
				</td>
				
				<td width="250"><g:Fieldlabel text="CFS No" isRequired="false" /></td>
				<td width="270">
					<s:fielderror fieldName="dtlBean.cfsNo" /> 
					<s:textfield name="dtlBean.cfsNo" size="15" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>  
				</td>
				<td width="250"><g:Fieldlabel text="CFS Date" isRequired="false" /></td>
				<td width="270">
					<s:fielderror fieldName="dtlBean.cfsDate" /> 
					<s:textfield name="dtlBean.cfsDate_s" size="12" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>  
				</td>
			</tr>
			
			<tr>
			<td width="250"><g:Fieldlabel text="Agent" isRequired="false" /></td>
			<td width="270">
					<s:fielderror fieldName="dtlBean.cha_name" /> 
					<s:textfield name="dtlBean.cha_name" size="25" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			<td width="250"><g:Fieldlabel text="Consignee" isRequired="false" /></td>
			<td width="270">
					<s:fielderror fieldName="dtlBean.consignee" /> 
					<s:textfield name="dtlBean.consignee" size="25" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			<td width="250"><g:Fieldlabel text="Origin/Destn." isRequired="false" /></td>
			<td width="270">
					<s:fielderror fieldName="dtlBean.orgDesPort" /> 
					<s:textfield name="dtlBean.orgDesPort" size="15" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			</tr>
			
			<tr>
			<td width="250"><g:Fieldlabel text="IGM/No&nbsp;&&nbsp;Date" isRequired="false" /></td>
			<td width="390">
					<s:fielderror fieldName="dtlBean.igmNo" /> 
					<s:textfield name="dtlBean.igmNo" size="15" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
					<s:fielderror fieldName="dtlBean.igmDate" /> 
					<s:textfield name="dtlBean.igmDate" size="12" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>  
			</td>
			<td width="250"><g:Fieldlabel text="SB/BOE No" isRequired="false" /></td>
			<td width="270">
					<s:fielderror fieldName="dtlBean.igm_sb_cust_dclr_no" /> 
					<s:textfield name="dtlBean.igm_sb_cust_dclr_no" size="25" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			<td width="250"><g:Fieldlabel text="SB/BOE Date" isRequired="false" /></td>
			<td width="270">
					<s:fielderror fieldName="dtlBean.igm_sb_cust_dclr_date_s" /> 
					<s:textfield name="dtlBean.igm_sb_cust_dclr_date_s" size="25" maxlength="16" readonly="true" cssClass="readOnlyTextBox"/>
			</td>
			</tr>
			
			<tr>
			<td><g:Fieldlabel text="Foreign/Coastal" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="dtlBean.foreignCostal" /> 
					<s:textfield name="dtlBean.foreignCostal" size="20" maxlength="10" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>	
				<td><g:Fieldlabel text="Ship Stores" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="dtlBean.shipStoreFlg" /> 
				<s:textfield name="dtlBean.shipStoreFlg" size="20" maxlength="10" readonly="true"  cssClass="readOnlyTextBox" /> 
			</td>	
			<td><g:Fieldlabel text="Cargo Name" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="dtlBean.cargoNameDesc" /> 
					<s:hidden name="dtlBean.cargo_cd" />
					<s:textfield name="dtlBean.cargoNameDesc" size="20" maxlength="10" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>	
			</tr>
						
<!-- 			<tr> -->
<%-- 				<td><g:Fieldlabel text="Igm/SB Line No" isRequired="false" /></td> --%>
<!-- 				<td> -->
<%-- 					<s:fielderror fieldName="dtlBean.igm_sb_cust_dclr_line_no" />  --%>
<%-- 					<s:textfield name="dtlBean.igm_sb_cust_dclr_line_no" size="20" maxlength="10" readonly="true"  cssClass="readOnlyTextBox" />  --%>
<!-- 				</td>	 -->
<%-- 				<td><g:Fieldlabel text="Igm/SB Sub Line No" isRequired="false" /></td> --%>
<!-- 				<td> -->
<%-- 					<s:fielderror fieldName="dtlBean.igm_sb_cust_dclr_sub_line_no" />  --%>
<%-- 					<s:textfield name="dtlBean.igm_sb_cust_dclr_sub_line_no" size="20" maxlength="10" readonly="true"  cssClass="readOnlyTextBox" />  --%>
<!-- 				</td>		 -->
<!-- 			</tr> -->
			
<!-- 			<tr>	 -->
<%-- 				<td><g:Fieldlabel text="Igm/SB Declared Quantity" isRequired="false" /></td> --%>
<!-- 				<td> -->
<%-- 					<s:fielderror fieldName="dtlBean.igm_sb_cust_dclr_quantity" />  --%>
<%-- 					<s:textfield name="dtlBean.igm_sb_cust_dclr_quantity" size="20" maxlength="10" readonly="true"  cssClass="rightToLeftReadOnlyTextBox" />  --%>
<!-- 				</td> -->
<!-- 			</tr> -->
			</table>
			<table>
			<tr>
			<tr>
				<td width="150">&nbsp;</td>
				<td width="150"><g:Fieldlabel text="Assessed" /></td>
				<td width="150">&nbsp;</td>
				<td width="150"><g:Fieldlabel text="Actuals" /></td>
				<td width="150">&nbsp;</td>
				<td width="150"><g:Fieldlabel text="Refund" /></td>
			</tr>
			<tr>
				<td width="150"><g:Fieldlabel text="Quantity (MT)" isRequired="false" /></td>
				<td width="150">
					<s:fielderror fieldName="dtlBean.filed_qty_mt" /> 
					<s:textfield name="dtlBean.filed_qty_mt" size="15" maxlength="13" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				</td>
				
				<td width="150"><g:Fieldlabel text="Quantity (MT)" isRequired="false" /></td>
				<td width="150">
					<s:fielderror fieldName="dtlBean.actual_qty_mt" /> 
					<s:textfield name="dtlBean.actual_qty_mt" size="15" maxlength="13" cssClass="rightToLeft" onblur="calculateRefund();calculateActualFobCif();displayAlert();"/> 
				</td>
				
				<td width="150"><g:Fieldlabel text="Quantity (MT)" isRequired="false" /></td>
				<td width="150">
					<s:fielderror fieldName="dtlBean.refMtQuantity" /> 
					<s:textfield name="dtlBean.refMtQuantity" size="15" maxlength="13" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				</td>
			</tr>
			
			
			<tr>
			<td width="150"><g:Fieldlabel text="Quantity (UOM)" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="dtlBean.filed_quantity" /> 
					<s:textfield name="dtlBean.filed_quantity" size="15" maxlength="13" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
					<s:textfield name="dtlBean.filed_uom_desc" size="15" cssClass="readOnlyTextBox" />  
					<s:hidden name="dtlBean.filed_uom" /> 
				</td>
				
			<td width="150"><g:Fieldlabel text="Quantity (UOM)" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="dtlBean.actual_quantity" /> 
				<s:textfield name="dtlBean.actual_quantity" size="15" maxlength="13" cssClass="rightToLeft" onblur="getQuantityInMetricTon();displayAlert();"/>
				<s:textfield name="dtlBean.actual_uom_desc" size="15" maxlength="13" cssClass="readOnlyTextBox" />  
				<s:hidden name="dtlBean.actual_uom" />
			</td>
				
			<td width="150"><g:Fieldlabel text="Quantity (UOM)" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="dtlBean.refUomQuantity" /> 
				<s:textfield name="dtlBean.refUomQuantity" size="15" maxlength="13" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
			</td>
			
			</tr>	
				
			<tr>
			<td width="150"><g:Fieldlabel text="Amount" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="dtlBean.assess_qty" /> 
					<s:textfield name="dtlBean.assess_qty" size="15" maxlength="13" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />   
				</td>
				
			<td width="150"><g:Fieldlabel text="Amount" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="dtlBean.actual_qty" /> 
				<s:textfield name="dtlBean.actual_qty" size="15" maxlength="13" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
			</td>
				
			<td width="150"><g:Fieldlabel text="Amount" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="dtlBean.refund_qty" /> 
				<s:textfield name="dtlBean.refund_qty" size="15" maxlength="13" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
			</td>
			</tr>	
			
			<tr>
			<td width="150"><g:Fieldlabel text="ST" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="dtlBean.assess_st" /> 
					<s:textfield name="dtlBean.assess_st" size="15" maxlength="13" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />   
				</td>
				
			<td width="150"><g:Fieldlabel text="ST" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="dtlBean.actual_st" /> 
				<s:textfield name="dtlBean.actual_st" size="15" maxlength="13" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
			</td>
				
			<td width="150"><g:Fieldlabel text="ST" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="dtlBean.refund_st" /> 
				<s:textfield name="dtlBean.refund_st" size="15" maxlength="13" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
			</td>
			</tr>	
			
			<tr>
			<td width="150"><g:Fieldlabel text="Total" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="dtlBean.assess_total" /> 
					<s:textfield name="dtlBean.assess_total" size="15" maxlength="13" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />   
				</td>
				
			<td width="150"><g:Fieldlabel text="Total" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="dtlBean.actual_total" /> 
				<s:textfield name="dtlBean.actual_total" size="15" maxlength="13" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
			</td>
				
			<td width="150"><g:Fieldlabel text="Total" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="dtlBean.refund_total" /> 
				<s:textfield name="dtlBean.refund_total" size="15" maxlength="13" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
			</td>
			</tr>
			
					
			<tr>
			<td width="150"><g:Fieldlabel text="No.of Packages" isRequired="false" /></td>
				<td width="150">
					<s:fielderror fieldName="dtlBean.assNoOfPackages" /> 
					<s:textfield name="dtlBean.assNoOfPackages" size="15" maxlength="13" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				</td>
				
				<td width="150"><g:Fieldlabel text="No.of Packages" isRequired="false" /></td>
				<td width="150">
					<s:fielderror fieldName="dtlBean.actualNoOfPackages" /> 
					<s:textfield name="dtlBean.actualNoOfPackages" size="15" maxlength="13" cssClass="rightToLeft" onblur="calculateRefund();"/> 
				</td>
				
				<td width="150"><g:Fieldlabel text="No.of Packages" isRequired="false" /></td>
				<td width="150">
					<s:fielderror fieldName="dtlBean.refNoOfPackages" /> 
					<s:textfield name="dtlBean.refNoOfPackages" size="15" maxlength="13" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				</td>
			
			</tr>
			
			<tr>
			<td width="150"><g:Fieldlabel text="FOB/CIF" isRequired="false" /></td>
				<td width="150">
					<s:fielderror fieldName="dtlBean.filed_fob_cif" /> 
					<s:textfield name="dtlBean.filed_fob_cif" size="15" maxlength="13" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				</td>
				
				<td width="150"><g:Fieldlabel text="FOB/CIF" isRequired="false" /></td>
				<td width="150">
					<s:fielderror fieldName="dtlBean.actual_fob_cif" /> 
					<s:textfield name="dtlBean.actual_fob_cif" size="15" maxlength="13" cssClass="rightToLeft" onblur="calculateRefund();"/> 
				</td>
				
				<td width="150"><g:Fieldlabel text="FOB/CIF" isRequired="false" /></td>
				<td width="150">
					<s:fielderror fieldName="dtlBean.refFobCif" /> 
					<s:textfield name="dtlBean.refFobCif" size="15" maxlength="13" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				</td>
			</tr>
			
			<tr>
			<td width="300"></td>
			<td width="300"></td>
			<td width="300"><g:Fieldlabel text="Remarks"/>
				<td width="150">
					<s:fielderror fieldName="dtlBean.remarks" />
					<s:textfield name="dtlBean.remarks" cols="30" rows="1" onkeypress="imposeTextAreaMaxLength(event, this, 250);" 
											readonly="false"/>
				</td>
			</tr>	
				
	</table>
		</div>
		</div>
		</div>
		
		<table width="100%">
		<tr>
		 	<td align="center" >	 		
				<g:MultiEntryButton task="okClickForDtlOnAddPage" buttonId="cargoOperation.transaction.igmEgmClosure.tab1.ok" 
				buttonLabel="OK" 
				gridID="dtl_grid_id"/>
		
			</td>
	 	</tr>	 
		</table>
		
		<g:Grid tableLabel="Ia/Ea Closure:"
	    fieldNames="ia_ea_no,cha_name,cargoNameDesc,actual_uom_desc,filed_quantity,filed_fob_cif,assess_total,actual_quantity,actual_fob_cif,actual_total,refund_total"
		columnNames="IA EA No,Agent,Cargo Name,UOM,Assessed Quantity,Assessed FOB,Assessesd Total,Actual Quantity,Actual FOB,Actual Total,Refund Total"
		columnLengths="10,15,15,7,7,7,7,7,7,7,7"
		hyperLinkdField="ia_ea_no" 
		primaryKeys="ia_ea_no"
		actionName="IaEaClosureAction.action" 
		task="onGridClickForDtlOnAddPage" 
		alternetText="No Ia/Ea Closure Found"
		tableHeightInPx="200" 	
		gridID="dtl_grid_id"
		
		deleteLinkAccessID="cargoOperation.transaction.vesselCargoCompletion.show.delete"
		deleteLink="IaEaClosureAction.action"
		deleteLinkTask="deleteDtl"
		deleteLinkToolTip="Click to delete this Record"
		deleteLinkConfirmationMsg="Are you sure to delete?"

		/> 
		
<%-- 	<g:Grid tableLabel="Ia/Ea Closure:" --%>
<!-- 	    fieldNames="ia_ea_no,filed_quantity,actual_quantity,filed_fob_cif,actual_fob_cif,cha_name,vesselNameDesc,cargoNameDesc,igm_sb_cust_dclr_no,iaEaFlagDesc" -->
<!-- 		columnNames="IA EA No.,Filed Quantity,Actual Quantity,Filed FOB/CIF,Actual FOB/CIF,CHA Name,Vessel Name,Cargo Name,Igm/SB/Custom Declared No,IA/EA Flag" -->
<!-- 		columnLengths="15,10,10,10,10,15,15,10,15,15" -->
<!-- 		hyperLinkdField="ia_ea_no"  -->
<!-- 		primaryKeys="ia_ea_no" -->
<!-- 		actionName="IaEaClosureAction.action"  -->
<!-- 		task="onGridClickForDtlOnAddPage"  -->
<!-- 		alternetText="No Ia/Ea Closure Found" -->
<!-- 		tableHeightInPx="200" 	 -->
<!-- 		gridID="dtl_grid_id" -->
		
<!-- 		deleteLinkAccessID="cargoOperation.transaction.vesselCargoCompletion.show.delete" -->
<!-- 		deleteLink="IaEaClosureAction.action" -->
<!-- 		deleteLinkTask="deleteDtl" -->
<!-- 		deleteLinkToolTip="Click to delete this Record" -->
<!-- 		deleteLinkConfirmationMsg="Are you sure to delete?" -->

<!-- 		/>  -->
		
		<!-- conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"  -->
	</div>
	<div>
	<table width="100%">
		<tr>
			<td align="center">
				 <%-- <g:SubmitButton buttonId="cargoOperation.transaction.igmEgmClosure.add.save" 
				buttonLabel="Save" /> --%> 
				 <input type="button" type="submit" value="Save" onclick="confirm();"> 
			</td>
		</tr>
		<tr>
			<td align="left">	          
				<g:QuickLink text="Back to IA/EA Closure Show"
			                 task="show" />	          
			</td>
		</tr>
	</table>
	</div>
	</s:form>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	 <div class="blanket" id="blanket_popupID"  style="display:none;overflow:none"></div>
	<div class="popUpDiv" id="popUpDiv_popupID" style="display:none;overflow:none"></div>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script type="text/javascript">
	
function batchEndorsementAdd()
{
	document.forms[0].elements['task'].value='batchEndorseAdd';
	document.forms[0].submit();
}

function onClickCancelButton()
{
	document.forms[0].elements['task'].value='onClickCancelButton';
	document.forms[0].submit();
	}
	
	calculateRefund();
	
	function calculateRefund()
	{
	   	var assQuanUom=document.forms[0].elements['dtlBean.filed_quantity'].value;
		var assQuanMt=document.forms[0].elements['dtlBean.filed_qty_mt'].value;
		var assNoOfPackages=document.forms[0].elements['dtlBean.assNoOfPackages'].value;
		var assFobCif=document.forms[0].elements['dtlBean.filed_fob_cif'].value;
			
		var FiledFobCif=document.forms[0].elements['dtlBean.filed_fob_cif'].value;
		
		if(FiledFobCif != ''){
			document.forms[0].elements['dtlBean.filed_fob_cif'].value=FiledFobCif;//Math.ceil(parseFloat(FiledFobCif));
		}
		var actQuanUom=document.forms[0].elements['dtlBean.actual_quantity'].value;
		var actQuanMt=document.forms[0].elements['dtlBean.actual_qty_mt'].value;
		var actNoOfPackages=document.forms[0].elements['dtlBean.actualNoOfPackages'].value;
		var actFobCif=document.forms[0].elements['dtlBean.actual_fob_cif'].value;
		
		if(parseFloat(assQuanUom)>=parseFloat(actQuanUom))
			{
				var refQuanUom=parseFloat(assQuanUom)-parseFloat(actQuanUom);
				if(parseFloat(refQuanUom)==0)
					document.forms[0].elements['dtlBean.refUomQuantity'].value="0";
				else
					document.forms[0].elements['dtlBean.refUomQuantity'].value=refQuanUom.toFixed(3);
			}
		else
			document.forms[0].elements['dtlBean.refUomQuantity'].value="0";
			
		
		if(parseFloat(assQuanMt)>=parseFloat(actQuanMt))
			{
	    		var refQuanMt=parseFloat(assQuanMt)-parseFloat(actQuanMt);
	    		if(parseFloat(refQuanMt)==0)
	    			document.forms[0].elements['dtlBean.refMtQuantity'].value="0";
				else
	    			document.forms[0].elements['dtlBean.refMtQuantity'].value=refQuanMt.toFixed(3);
			}
		else
			document.forms[0].elements['dtlBean.refMtQuantity'].value="0";
		
		
		if(parseFloat(assNoOfPackages)>=parseFloat(actNoOfPackages))
			{
	    		var refNoOfPackages=parseFloat(assNoOfPackages)-parseFloat(actNoOfPackages);
	    		if(parseFloat(refNoOfPackages)==0)
	    			document.forms[0].elements['dtlBean.refNoOfPackages'].value="0";
				else
	    			document.forms[0].elements['dtlBean.refNoOfPackages'].value=refNoOfPackages.toFixed(3);
			}
		else
			document.forms[0].elements['dtlBean.refNoOfPackages'].value="0";
		
		
		if(parseFloat(assFobCif)>=parseFloat(actFobCif))
			{
	    		var refFobCif=parseFloat(assFobCif)-parseFloat(actFobCif);
	    		if(parseFloat(refFobCif)==0)
	    			document.forms[0].elements['dtlBean.refFobCif'].value="0";
				else
	    			document.forms[0].elements['dtlBean.refFobCif'].value=Math.ceil(parseFloat(refFobCif));
			}
		else
			document.forms[0].elements['dtlBean.refFobCif'].value="0";
		
	}
 
	function calculateActualFobCif()
	{
		var actQtyMt=document.forms[0].elements['dtlBean.actual_qty_mt'].value;
		var filedQuantityMt=document.forms[0].elements['dtlBean.filed_qty_mt'].value;
		var filedFobCif=document.forms[0].elements['dtlBean.filed_fob_cif'].value;
		if(actQtyMt!='' && filedQuantityMt!='' && filedFobCif!='')
			{
				var actualFobCif=filedFobCif*(actQtyMt/filedQuantityMt);
				document.forms[0].elements['dtlBean.actual_fob_cif'].value=Math.ceil(parseFloat(actualFobCif));
			}
		else
			{
				document.forms[0].elements['dtlBean.actual_fob_cif'].value='';
			}
		calculateRefund();
	}
	
	function displayAlert()
	{
		var actQtyMt=document.forms[0].elements['dtlBean.actual_qty_mt'].value;
		var assQuanMt=document.forms[0].elements['dtlBean.filed_qty_mt'].value;
		var actQuanUom=document.forms[0].elements['dtlBean.actual_quantity'].value;
		var assQuanUom=document.forms[0].elements['dtlBean.filed_quantity'].value;
		//alert(actQtyMt+" "+assQuanMt+" "+actQuanUom+" "+assQuanUom);
		//if(actQtyMt>assQuanMt || actQuanUom>assQuanUom)
 			if(parseFloat(actQuanUom)>parseFloat(assQuanUom))
			{
			alert("Actual quantity cannot exceed the assessed quantity. If there is some excess quantity then file a separate application for the excess quantity");
			document.forms[0].elements['dtlBean.actual_qty_mt'].value=assQuanMt;
			document.forms[0].elements['dtlBean.actual_quantity'].value=assQuanUom;
			}
	}
	
	
	function afterLookup(lookupID)
	{
		if(lookupID=="lookUpVesselNo")
		{
			document.forms[0].elements['task'].value='populateAddDtl';
			document.forms[0].submit();
		}
	}
	
	<%
	Object detailViewMode = request.getAttribute("_PAGE_DETAIL_VIEW_MODE_ENABLED");
	%>
	<% if(detailViewMode != null && ((String)detailViewMode).equals("true")){ %>
	 changeInputsForDetailViewMode();
	<%} %>	

	function changeInputsForDetailViewMode()
	{
		var els = document.getElementsByTagName('select');
		for(var i=0;i<els.length;i++ )
		{
				els[i].disabled=true;
		}
	  	els = document.getElementsByTagName('textarea');
		for(var i=0;i<els.length;i++ )
		{
		    
			els[i].className='readOnlyTextBox';
		    els[i].readOnly=true;
		}

	    els = document.getElementsByTagName('input');
		for(var i=0;i<els.length;i++ )
		{
		    if(els[i].type=='text' || els[i].type=='password')
		    {
		      
		    	if(els[i].className == 'rightToLeftReadOnlyTextBox' || els[i].className ==  'rightToLeft')
		    	{
		    		
		    		els[i].className='rightToLeftReadOnlyTextBox';
			    	els[i].readOnly=true;
		    	}
		    	else
		    	{
		    		els[i].className='readOnlyTextBox';
			    	els[i].readOnly=true;
		    	}
		    	
		    }
		    if(els[i].type=='button'|| els[i].type=='submit' || els[i].type=='file')
		    {
		    	els[i].disabled=true;
		    }
		}

		
	}
	
	function getQuantityInMetricTon() {
		//		document.forms[0].elements['task'].value='getConvertedQuantity';
		//		document.forms[0].submit();

		var quantity = document.getElementsByName('dtlBean.actual_quantity')[0].value;
		var uom = document.getElementsByName('dtlBean.actual_uom')[0].value;
		var qtyMt = document.getElementsByName('dtlBean.actual_qty_mt')[0].value;
		var cargoCode = document.getElementsByName('dtlBean.cargo_cd')[0].value;

		var paramNames = [ "quantity", "uom", "qtyMt", "cargoCode" ];
		var paramValues = [ quantity, uom, qtyMt, cargoCode];
		var returnMethodName = "ajaxCallReturn";

		commonAjaxCall("IaEaClosureAction.action",
				"getConvertedQuantity", paramNames, paramValues,
				returnMethodName);
	}
	
	function ajaxCallReturn(data) {
		var values = data.split("|||");
		document.getElementsByName('dtlBean.actual_qty_mt')[0].value = values[0];
		document.getElementsByName('dtlBean.actual_quantity')[0].value = values[1];
		
		calculateRefund();
		calculateActualFobCif();
	}
	
	// Priyanka Starts as per instruction of Suman da @ 17.05.2013 : starts//
	$(document).ready(function(){

		setAutoComplete('IaEaClosureAction.action','lookUpAutoVesselNo','bean.vesselNo,bean.vesselName,bean.stAgent,bean.anchorageDate_s,bean.vcn',1, 'Vessel No,100,Vessel Name,170', null);
	});
	// Priyanka Starts as per instruction of Suman da @ 17.05.2013 : ends//

 	function confirm(){
		document.forms[0].elements['task'].value='callAddSave';
		document.forms[0].submit();
	}
	
	<%
	Object popUp = request.getAttribute("_POP_UP_MSG");
	%>
	<% if(popUp != null && ((String)popUp).equals("true")){ %>
	popUp();
	<%} %>
	
	function popUp()
	{
		var vwid=390;	
	 	 var vhth=150;

	 	 var v_width=1000;
	 	 var v_height=1000;
	 	 var v_left=250;
	 	 var v_top=180;
	 	 g_widht=vwid;
	 	 g_height=vhth;
	 	 g_lookupID='popupID';
	 
	  popupMessage('popUpDiv_popupID',v_width,v_height,v_left,v_top);
	  
	  if(document.getElementById('lookupfrm')!=null)
	  {
	    return;
	  }
	    var newdiv = document.getElementById('popUpDiv_popupID');

	    var ss="";

	    ss=ss+"<table>";
	    ss=ss+"<tr><td class=\"tableTitle\" align='right'>";
		ss=ss+"<div border='0' width='100%' height='5px' style='overflow:none' >";
		ss=ss+"<span align='right'>";
		ss=ss+"<img src=\""+contextPath+"/image/Cancel.JPG\" alt=\"Close\" title=\"Close\" onclick=\"popupMessageClose()\" />";
		ss=ss+"</span>";
		ss=ss+"</div>";
		ss=ss+"</td></tr>";
		ss=ss+"<tr><td>";
		ss=ss+"<div style='overflow:auto' width='55' height='10'>";
		ss=ss+"<iframe style='border:1px solid gray;background:white' width="+(vwid+5)+" height="+(vhth)+" srcdoc='<p><b>Do you want to endorse all the pending wharfages?</b><br/><br/><br/><br/>";
		ss=ss+"<center><input type=submit value=\" OK \" onclick=\"parent.batchEndorsementAdd();\">";
		ss=ss+"<input type=submit value=\" Cancel \" onclick=\"parent.onClickCancelButton()\"></center>'";
		ss=ss+"/></div>";
		ss=ss+"<tr><td>";
		
	    ss=ss+"</table>";
	    
		newdiv.innerHTML = ss;
	    document.body.appendChild(newdiv); 
	}
	
</script>
	
</html>
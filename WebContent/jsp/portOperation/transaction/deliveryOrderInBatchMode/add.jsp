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
<s:form action="DeliveryOrderInBatchModeAction" method="POST">
	<s:hidden name="task" value="addSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	<div align="center" >
	  <div align="left" style="width:99%" id="tabberidx" >
		
		<!-- *** Permit Application Tab Starts Here***  -->
		<div  style="height:380px;overflow:auto">
		
		<table>
		<!-- R1 Starts -->
		<tr>	
			<td width="200px"><g:Fieldlabel text="Cargo Release Id" isRequired="true" /></td>
			<td width="300px">
				<s:fielderror fieldName="bean.cargo_release_id" />
				<s:textfield name="bean.cargo_release_id" size="25"  readonly="true" cssClass="readOnlyTextBox" />
				<%-- <s:hidden name="bean.ia_ea_no"/> --%>
				<s:hidden name="bean.pendingQty"/>
				<g:Lookup 
						  lookupID="cargoRelease"
				          fieldNames="release_id,release_date_s,i_e_t_flag,ia_ea_no,item_no,igm_no,igm_date_s,line_no,sub_line_no,sb_no,sb_date_s,uom_desc,cargo_cd_desc,pending_qty"
						  columnNames="Cargo Release Id,Release Date,Import Export Flag,IA/EA No.,Item No.,IGM No.,IGM Date,Line No.,SubLine No.,Shipping Bill No.,Shipping Bill Date,UOM,Cargo Code,Pending Qty"
					      textFieldNames="bean.cargo_release_id,bean.release_date_s,bean.i_e_flag,bean.ia_ea_no,bean.item_no,bean.igm_no,bean.igm_date_s,bean.line_no,bean.sub_line_no,bean.sb_no,bean.sb_date_s,bean.uom_desc,bean.cargo_code_desc,bean.pendingQty"
					      actionName="DeliveryOrderInBatchModeAction.action" task="lookupCargoRelEase" 
						  lookupTitle="Cargo Release Id"
					      height="250"
					      width="800"
				/>	         
			</td>
												
			<td width="200px"><g:Fieldlabel text="Release Date" isRequired="false"/></td>
			<td width="250px">
				<s:fielderror fieldName="bean.release_date_s" />
				<s:textfield name="bean.release_date_s" readonly="true" size="25" cssClass="readOnlyTextBox" /><!-- 	value="%{sysDate}" 	 -->			 
				<!-- <input type=button class=calB onclick="g_Calendar.show(event,'bean.release_date_s',false,'dd-mm-yyyy')"> -->
			</td>
				
		</tr>
		<!-- R1 Ends -->	
		<!-- R2 Starts -->
		<tr>
			<td><g:Fieldlabel text="Import Export Flag" isRequired="false" /></td>
			<td>
					<%-- <s:select name="bean.i_e_flag" label="Import Export Flag"  list="importExportCmb" 
					listKey="key" listValue="value" headerKey="I" /> --%>
					<s:textfield name="bean.i_e_flag" size="25"  readonly="true"
					         cssClass="readOnlyTextBox" />
			</td>
			
			<td><g:Fieldlabel text="IA/EA No." isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.ia_ea_no" />
				<s:textfield name="bean.ia_ea_no" size="25"  readonly="true"
					         cssClass="readOnlyTextBox" />
			</td>
		</tr>
		<!-- R2 Ends -->
					
		<!-- R3 Starts -->
		<tr>											
			<td><g:Fieldlabel text="Item No." isRequired="false"/></td>
			<td>
				<s:fielderror fieldName="bean.item_no" />
				<s:textfield name="bean.item_no" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
				
			<td><g:Fieldlabel text="IGM No." isRequired="false" /></td>
				<td width="300px">
				<s:fielderror fieldName="bean.igm_no" />
				<s:textfield name="bean.igm_no" size="20" maxlength="100" readonly="true" cssClass="readOnlyTextBox" /> 
			</td>
		</tr>
		<!-- R3 Ends -->
		
		<!-- R4 Starts -->
		<tr>											
			<td><g:Fieldlabel text="IGM Date" isRequired="false"/></td>
			<td>
				<s:fielderror fieldName="bean.igm_date_s" />
				<s:textfield name="bean.igm_date_s" readonly="true" size="25" cssClass="readOnlyTextBox" /><!-- 	value="%{sysDate}" 	 -->			 
				<!-- <input type=button class=calB onclick="g_Calendar.show(event,'bean.igm_date_s',false,'dd-mm-yyyy')"> -->
			</td>
			
			<td><g:Fieldlabel text="Line No." isRequired="false"/></td>
			<td>
				<s:fielderror fieldName="bean.line_no" />
				<s:textfield name="bean.line_no" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
				
			</td>
		</tr>
		<!-- R4 Ends -->
		
		<!-- R5 Starts -->
		<tr>
			<td><g:Fieldlabel text="SubLine No." isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.sub_line_no" />
				<s:textfield name="bean.sub_line_no" size="20" maxlength="100" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
				
			<td><g:Fieldlabel text="Shipping Bill No." isRequired="false"/></td>
			<td>
				<s:fielderror fieldName="bean.sb_no" />
				<s:textfield name="bean.sb_no" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
			</td>
		</tr>
		<!-- R5 Ends -->
	
		<!-- R6 Starts -->
		<tr>											
			<td><g:Fieldlabel text="Shipping Bill Date." isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.sb_date_s" />
				<s:textfield name="bean.sb_date_s" readonly="true" size="25" cssClass="readOnlyTextBox" /><!-- 	value="%{sysDate}" 	 -->			 
			<!-- 	<input type=button class=calB onclick="g_Calendar.show(event,'bean.sb_date_s',false,'dd-mm-yyyy')"> -->
			</td>
				
			<td><g:Fieldlabel text="UOM" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.uom_desc" />
				<s:textfield name="bean.uom_desc" size="25" maxlength="100" readonly="true" cssClass="readOnlyTextBox"/> 
				<s:hidden name="bean.uom"/>
			</td>	
		</tr>
		<!-- R6 Ends -->
	
		<!-- R7 Starts -->
		<tr>
			<td><g:Fieldlabel text="Cargo Code" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.cargo_code_desc" />
				<s:textfield name="bean.cargo_code_desc" size="25" maxlength="100" readonly="true" cssClass="readOnlyTextBox"/> 
				<s:hidden name="bean.cargo_code"/>
			</td>
			
			<td><g:Fieldlabel text="Gate Pass Number" isRequired="true"/></td>
			<td>
				<s:fielderror fieldName="bean.gate_pass_number" />
				<s:textfield name="bean.gate_pass_number" size="25"  readonly="true"  cssClass="readOnlyTextBox" />
			
				<g:Lookup 
						  lookupID="gatePassNumber"
				          fieldNames="gate_pass_document_number,gate_pass_holder"
						  columnNames="Gate Pass Document No.,Gate Pass Holder"
					      textFieldNames="bean.gate_pass_number"
					      actionName="DeliveryOrderInBatchModeAction.action" task="lookupGatePassDocNumber" 
						  lookupTitle="Gate Pass Number"
					      height="250"
					      width="400"
				/>	    
			</td>
		</tr>
		<!-- R7 Ends -->
				
		<!-- R8 Starts -->
		<tr>
			<td><g:Fieldlabel text="Vechile No." isRequired="true"/></td>
			<td>
				<s:fielderror fieldName="bean.vechile_no" />
				<s:textfield name="bean.vechile_no" size="25" maxlength="10" /> 
			</td>
			
			<td><g:Fieldlabel text="Contact No" isRequired="false"/></td>
			<td>
				<s:fielderror fieldName="bean.contact_no" />		 
				<s:textfield name="bean.contact_no" size="25" maxlength="15" /> 
			</td>
		</tr>
		<!-- R8 Ends -->
		
		<!-- R9 Starts -->
		<tr>
			<td><g:Fieldlabel text="Party Code" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.agent_name" />
				<s:textfield name="bean.agent_name" size="25"  readonly="true"
					         cssClass="readOnlyTextBox" />
				<s:hidden name="bean.party_code"/>
					         
				<g:Lookup 
						  lookupID="partyCode"
				          fieldNames="agent_nm,party_cd"
						  columnNames="Agent Name,Party Code"
					      textFieldNames="bean.agent_name,bean.party_code"
					      actionName="DeliveryOrderInBatchModeAction.action" task="lookupPartyCode" 
						  lookupTitle="Party Code"
					      height="250"
					      width="400"
				/>	         
			</td>
				
<%-- 		<td><g:Fieldlabel text="Package Code" isRequired="true"/></td> --%> <!-- Commented by Ayan as instructed by Suman Da @ 29/11/2012 -->
			<td><g:Fieldlabel text="Package Code" isRequired="false"/></td>
			<td>
				<s:fielderror fieldName="bean.package_cd_desc" />
				<s:textfield name="bean.package_cd_desc" size="25" maxlength="10" readonly="true"
					         cssClass="readOnlyTextBox"/> 
				<s:hidden name="bean.package_cd"/>
					         
				<g:Lookup 
						  lookupID="packageCode"
				          fieldNames="package_type_desc,package_type_code"
						  columnNames="Package Name,Package Code"
					      textFieldNames="bean.package_cd_desc,bean.package_cd"
					      actionName="DeliveryOrderInBatchModeAction.action" task="lookupPackageCode" 
						  lookupTitle="Package Code"
					      height="250"
					      width="400"
				/>	 
			</td>      
		</tr>
		<!-- R9 Ends -->	
		
		<!-- R10 Starts -->
		<tr>
			<td><g:Fieldlabel text="Delivery Order Issued To" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.do_issued_to" />
				<s:textfield name="bean.do_issued_to" size="25" maxlength="10" /> 
			</td>
			
			<td><g:Fieldlabel text="Delivery Order Quantity" isRequired="true"/></td>
			<td>
				<s:fielderror fieldName="bean.do_qty" />
				<s:textfield name="bean.do_qty" size="20" maxlength="15" cssClass="rightToLeft" /> 
			</td>
		</tr>
		<!-- R10 Ends -->
		
		<!-- R11 Starts -->
		<tr>
			<td><g:Fieldlabel text="Number of Delivery Order" isRequired="true"/></td>
			<td>
				<s:fielderror fieldName="bean.no_of_do" />
				<s:textfield name="bean.no_of_do" size="15" maxlength="5" cssClass="rightToLeft"/> 
			</td>
		</tr>
		<!-- R11 Ends -->	
	
		
	</table>
	</div>
	</div>
	</div>
	<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="portOperation.transaction.deliveryOrderInBatchMode.add.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Delivery Order In Batch Mode Show" task="show" />	          
			</td>
		</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
</s:form>	

<jsp:include page="/jsp/common/footer.jsp"  />	
</body>


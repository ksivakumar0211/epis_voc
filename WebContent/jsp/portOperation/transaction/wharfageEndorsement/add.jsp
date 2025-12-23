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
	
	<script src="<%=request.getContextPath()%>/js/jquery-ui-1.10.2.custom.js"></script>
	<link href="<%=request.getContextPath()%>/css/smoothness/jquery-ui-1.10.2.custom.css" rel="stylesheet" media="screen" />
	<style>
	
		.redAlert {font-family: "Verdana"; color:red; font-size: 11px}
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
	
	<s:form action="WharfageEndorsementAction" method="POST">
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.payment_mode" value="E" /> 
		<s:hidden name="bean.cargo_cont_type" value="CARGO"/>
		<s:hidden name = "bean.ref_endorsement_no" />
		<s:hidden name = "bean.reqcoc_document_number" />
		
		<div align="center" >
		<div align="left" style="width:99%;" id="tabberidx" class="tabber" >
			
			<table>
			
			<!-- Commented by Soumita on 02.05.2013 as per new spec sent by Subhabrata da -->
				<%-- <tr>
					<!-- Commented By Soumita on 29.03.2013 as per Cargo_mom_3 -->
					<!-- <td nowrap="nowrap"><g:Fieldlabel text="VCN" isRequired="true" /></td>
					<td width="300" height="15">
						<s:fielderror fieldName="bean.vcn" /> 
						<s:textfield name="bean.vcn" size="15" maxlength="14" readonly="true" cssClass="readOnlyTextBox"/>
					</td> -->
					
					<td nowrap="nowrap"><g:Fieldlabel text="Vessel No" isRequired="true" /></td>
					<td width="300" height="15">
						<s:fielderror fieldName="bean.vessel_no" /> 
						<s:textfield name="bean.vessel_no" size="11" maxlength="15" readonly="true" cssClass="readOnlyTextBox"/>
						
					</td>
					
					<td nowrap="nowrap"><g:Fieldlabel text="Vessel Name" isRequired="true" /></td>
					<td width="300" height="15">
						<s:fielderror fieldName="bean.vessel_name" /> 
						<s:textfield name="bean.vessel_name" size="30" maxlength="100" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.vcn" />
					<!-- Commented By Soumita on 29.03.2013 as per Cargo_mom_3 -->
					<!--<g:Lookup 
							  lookupID="lookUpVessel"
					          fieldNames="calinv_vcn,vessel_no,vessel_name"
							  columnNames="Vessel No,Vessel Name"
						      textFieldNames="bean.vcn,bean.vessel_no,bean.vessel_name"
						      actionName="WharfageEndorsementAction.action" 
						      task="lookUpVessel" 
							  lookupTitle="Vessel"
							  height="200"
						      width="900"
						/>--> 
					<!-- Added By Soumita on 29.03.2013 as per Cargo_mom_3 -->
					<g:Lookup 
							  lookupID="lookUpVessel"
					          fieldNames="vessel_no,vessel_name,calinv_vcn"
							  columnNames="Vessel No,Vessel Name"
						      textFieldNames="bean.vessel_no,bean.vessel_name,bean.vcn"
						      actionName="WharfageEndorsementAction.action" 
						      task="lookUpVessel" 
							  lookupTitle="Vessel"
							  height="200"
						      width="700"
						/>
					</td>
				</tr>
				
				<!-- 1 -->
				<tr>
					<td nowrap="nowrap"><g:Fieldlabel text="Application Number" isRequired="true" /></td>
					<td width="300" height="15">
						<s:fielderror fieldName="bean.appl_no" /> 
						<s:textfield name="bean.appl_no" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.zone_id" />
						<s:hidden name="bean.assess_qty" />
						<s:hidden name="bean.actual_qty" />
						
						<g:Lookup 
							  lookupID="lookUpApplicationNo"
					          fieldNames="appl_no,appl_name_desc,appl_name,appl_type_desc,party_name,appl_type,agent_customer_id,assess_qty,actual_qty,location_type"
							  columnNames="Application No,Application Description,Application Name,Application type,Agent/Customer,Application,Agent/Customer ID,Assess Qty,Actual Qty,Location Type"
						      textFieldNames="bean.appl_no,bean.appl_name_desc,bean.appl_name,bean.appl_type_desc,bean.agent_customer_name,bean.appl_type,bean.agent_customer_id,bean.assess_qty,bean.actual_qty,bean.location_type"
						      actionName="WharfageEndorsementAction.action" 
						      task="lookUpApplicationNo" 
							  lookupTitle="Application Number"
							  paramLists="bean.vcn"
							  paramFieldNames="Vessel Name"
							  height="200"
						      width="900"
						/>
					</td>
					<td nowrap="nowrap"><g:Fieldlabel text = "Application Name" isRequired = "true" /></td>
					<td width="300" height="15">
						<s:fielderror fieldName = "bean.appl_name" /> 
						<s:textfield name = "bean.appl_name_desc" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name = "bean.appl_name"/>
					</td>
				</tr>
				<!-- 1 -->
				<!-- 2 -->
				<tr>
					<td nowrap="nowrap"><g:Fieldlabel text="Application Type" isRequired="true" /></td>
					<td width="300" height="15">
						<s:fielderror fieldName="bean.appl_type" /> 
						<s:textfield name="bean.appl_type_desc" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.appl_type" />
					</td>
					
					<td nowrap="nowrap"><g:Fieldlabel text="Location Type" isRequired="true" /></td>
					<td width="300" height="15">
						<s:fielderror fieldName="bean.location_type" /> 
						<s:textfield name="bean.location_type" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
				</tr>
				<!-- 2 -->
				<!-- 3 -->
				
				<!-- 3 -->				
				<!-- 4 -->
				<tr>
					<td nowrap="nowrap"><g:Fieldlabel text="Agent/Customer" isRequired="true" /></td>
					<td width="300" height="15">
						<s:fielderror fieldName="bean.agent_customer_name" /> 
						<s:textfield name="bean.agent_customer_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.agent_customer_id" />
					</td>
					<!-- <td nowrap="nowrap"><g:Fieldlabel text="Location Type" isRequired="true" /></td>
					<td width="300" height="15">
						<s:fielderror fieldName="bean.location_type_name" /> 
						<s:textfield name="bean.location_type_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.location_type" />
						
						<g:Lookup 
							  lookupID="lookUpLocationType"
					          fieldNames="descript,short_name"
							  columnNames="Location Type"
						      textFieldNames="bean.location_type_name,bean.location_type"
						      actionName="PortAssessmentAction.action" 
						      task="lookUpLocationType" 
							  lookupTitle="Location Type"
							  height="200"
						      width="350"
						/>
					</td> -->
				
					<!-- <td nowrap="nowrap"><g:Fieldlabel text="Cargo/Container Type" isRequired="true" /></td>
					<td width="300" height="15">
						<s:fielderror fieldName="bean._name" /> 
						<s:textfield name="bean.cargo_cont_type_name" size="15" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.cargo_cont_type" />
						
						<g:Lookup 
							  lookupID="lookUpCargoContainerType"
					          fieldNames="descript,short_name"
							  columnNames="Cargo/Container"
						      textFieldNames="bean.cargo_cont_type_name,bean.cargo_cont_type"
						      actionName="PortAssessmentAction.action" 
						      task="lookUpCargoContainerType" 
							  lookupTitle="Cargo/Container Type"
							  height="200"
						      width="250"
						/>
					</td>	
					
					<td nowrap="nowrap"><g:Fieldlabel text="Bill To Party" isRequired="true" /></td>
					<td width="300" height="15">
						<s:fielderror fieldName="bean.bill_to_party_name" /> 
						<s:textfield name="bean.bill_to_party_name" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.bill_to_party_id" />
						
						<g:Lookup 
							  lookupID="lookUpBillToParty"
					          fieldNames="agent_nm,party_cd"
							  columnNames="Party"
						      textFieldNames="bean.bill_to_party_name,bean.bill_to_party_id"
						      actionName="PortAssessmentAction.action" 
						      task="lookUpBillToParty" 
							  lookupTitle="Bill To Party"
							  height="200"
						      width="400"
						/>
					</td> -->
<!-- Blocked by Ayan @ 16/01/2013 only EDI msg will be generated -->			
					<td nowrap="nowrap"><g:Fieldlabel text="Payment Mode" isRequired="true" /></td>
<!-- 					<td width="300" height="15"> -->
						<s:fielderror fieldName="bean.payment_mode_desc" /> 
						<s:textfield name="bean.payment_mode_desc" size="15" maxlength="50" readonly="true" cssClass="readOnlyTextBox" />
						<s:hidden name="bean.payment_mode" id="paymentFlg"/>
						
						<g:Lookup 
<!-- 							  lookupID="lookUpPaymentMode" -->
<!-- 					          fieldNames="descript,short_name" -->
<!-- 							  columnNames="Payment" -->
<!-- 						      textFieldNames="bean.payment_mode_desc,bean.payment_mode" -->
<!-- 						      actionName="PortAssessmentAction.action"  -->
<!-- 						      task="lookUpPaymentMode"  -->
<!-- 							  lookupTitle="Payment Mode" -->
<!-- 							  height="200" -->
<!-- 						      width="150" -->
<!-- 						/> -->
<!-- 					</td> -->
				
					<td nowrap="nowrap"><g:Fieldlabel text="Service Code" isRequired="true" /></td>
					<td width="300" height="15">
						<s:fielderror fieldName="bean.service_code_name" /> 
						<s:textfield name="bean.service_code_name" size="21" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.service_code" />
					</td>
				</tr>
				<!-- 6 -->
<!-- Blocked by Ayan @ 16/01/2013 only EDI msg will be generated -->				
<!-- 				<tr id="chqDdFlg"> -->
					<td><g:Fieldlabel text="DD/Cash/Cheque" isRequired="false" /></td>
<!-- 					<td width="300"> -->
						<s:fielderror fieldName="bean.ref_refund_dd_cash_chq_flg" /> 
						<s:select name="bean.ref_refund_dd_cash_chq_flg" label="dd"
<!-- 							list="ddCashChequeDesc" listKey="key" listValue="value" headerKey="D" id="ddCashChequeFlg" onchange="openBlock();" /> -->
<!-- 					</td> -->
<!-- 				</tr> -->
<!-- 				<tr id="chqDD"> -->
					<td><g:Fieldlabel text="Instrument Number" isRequired="false" /></td>
<!-- 					<td width="300"> -->
						<s:fielderror fieldName="bean.ref_refund_inst_no" /> 
						<s:textfield name="bean.ref_refund_inst_no" size="21" maxlength="20" id="chqNo"/>
<!-- 					</td>					 -->
					<td><g:Fieldlabel text="Instrument Date" isRequired="false" /></td>
<!-- 					<td width="300"> -->
						<s:fielderror fieldName="bean.ref_refund_inst_date_s" /> 
						<s:textfield name="bean.ref_refund_inst_date_s" size="20" maxlength="16" readonly="true" cssClass="readOnlyTextBox" id="chqDt"/>
<!-- 						<input type=button class=calB onclick="g_Calendar.show(event,'bean.ref_refund_inst_date_s',true,'dd-mm-yyyy')"> -->
<!-- 					</td> -->
<!-- 				</tr> -->
				</table>
			--%>
		
		
		<!-- Added by Soumita on 02.05.2013 as per new spec sent by Subhabrata da -->
		<tr>
				<td width="165"><g:Fieldlabel text="Vessel No" isRequired="true" /></td>
					<td width="300" height="15">
						<s:fielderror fieldName="bean.vessel_no" /> 
						<s:textfield name="bean.vessel_no" size="11" maxlength="15" />
						<s:hidden name="bean.vcn" />
						<g:Lookup 
							  lookupID="lookUpVessel"
					          fieldNames="vessel_no,vessel_name,calinv_vcn"
							  columnNames="Vessel No,Vessel Name"
						      textFieldNames="bean.vessel_no,bean.vessel_name,bean.vcn"
						      actionName="WharfageEndorsementAction.action" 
						      task="lookUpVessel" 
							  lookupTitle="Vessel"
							  height="400"
						      width="700"
						/>
					</td>
					
				<td><g:Fieldlabel text="Vessel&nbsp;Name" isRequired="true" /></td>
				<td width="300" height="15">
					<s:fielderror fieldName="bean.vessel_name" /> 
					<s:textfield name="bean.vessel_name" size="30" maxlength="100" readonly="true" cssClass="readOnlyTextBox"/>	
				</td>
				</tr>
				
				<!-- 1 -->
				<tr>
					<td><g:Fieldlabel text="IA/EA Number" isRequired="true" /></td>
					<td width="300" height="15">
						<s:fielderror fieldName="bean.appl_no" /> 
						<s:textfield name="bean.appl_no" size="25" maxlength="20" onblur="afterLookup('lookUpApplicationNo');"/>
						<s:hidden name="bean.assess_qty" />
						<s:hidden name="bean.actual_qty" />
						<s:hidden name="bean.appl_name_desc" />
						<s:hidden name="bean.appl_name" />
						<s:hidden name="bean.appl_type_desc" />
						<s:hidden name="bean.appl_type" />
						<s:hidden name="bean.location_type" />
						<s:hidden name="message_field" />
						<%-- <g:Lookup 
							  lookupID="lookUpApplicationNo"
					          fieldNames="appl_no,appl_name_desc,appl_name,appl_type_desc,party_name,appl_type,agent_customer_id,assess_qty,actual_qty,location_type"
							  columnNames="Application No,Application Description,Application Name,Application type,Agent/Customer,Application,Agent/Customer ID,Assess Qty,Actual Qty,Location Type"
						      textFieldNames="bean.appl_no,bean.appl_name_desc,bean.appl_name,bean.appl_type_desc,bean.agent_customer_name,bean.appl_type,bean.agent_customer_id,bean.assess_qty,bean.actual_qty,bean.location_type"
						      actionName="WharfageEndorsementAction.action" 
						      task="lookUpApplicationNo" 
							  lookupTitle="Application Number"
							  paramLists="bean.vcn"
							  paramFieldNames="Vessel Name"
							  height="400"
						      width="900"
						/> --%>
						
						<g:Lookup 
							  lookupID="lookUpApplicationNo"
					          fieldNames="appl_no,party_name,appl_type,agent_customer_id,assess_qty,actual_qty,appl_name_desc,appl_name,appl_type_desc,location_type,message_field"
							  columnNames="Application No,Agent/Customer,Application,Agent/Customer ID,Assess Qty,Actual Qty"
						      textFieldNames="bean.appl_no,bean.agent_customer_name,bean.appl_type,bean.agent_customer_id,bean.assess_qty,bean.actual_qty,bean.appl_name_desc,bean.appl_name,bean.appl_type_desc,bean.location_type,message_field"
						      actionName="WharfageEndorsementAction.action" 
						      task="lookUpApplicationNo" 
							  lookupTitle="Application Number"
							  paramLists="bean.vcn"
							  paramFieldNames="Vessel Name"
							  height="400"
						      width="900"
						/>
					</td>
				</tr>
				<tr>
				</tr>
				<tr>
				</tr>
				</table>
				<!-- 1 -->
				<div style="color:#777777;border-width: 1px; border-style: solid; border-color: #777777;" >
				<table>
				 <%-- <tr>
					<td><g:Fieldlabel text = "Endorsement&nbsp;Number" isRequired = "false" /></td>
					<td width="300">
						<s:fielderror fieldName = "bean.ref_endorsement_no" /> 
						<s:textfield name = "bean.ref_endorsement_no" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>						
					</td>
					<td><g:Fieldlabel text = "Endorsement Date" isRequired = "false" /></td>
					<td width="">
						<s:fielderror fieldName = "bean.ref_endorsement_date_s" /> 
						<s:textfield name = "bean.ref_endorsement_date_s" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>						
					</td>
				</tr>  --%>
				<!-- 1 -->
							
				<!-- 3 -->
				<tr>
									
					<td><g:Fieldlabel text = "CFS Number" isRequired = "false" /></td>
					<td width="" >
						<s:fielderror fieldName = "bean.cfs_no" /> 
						<s:textfield name = "bean.cfs_no" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>						
					</td>
					
					<td><g:Fieldlabel text = "CFS Date" isRequired = "false" /></td>
					<td width="" >
						<s:fielderror fieldName = "bean.cfs_date_s" /> 
						<s:textfield name = "bean.cfs_date_s" size="25" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>						
					</td>
				</tr>
				<!-- 3 -->
				
				<!-- 4 -->
				<tr>	
					<td width="150"><g:Fieldlabel text="Agent" isRequired="false" /></td>
					<td width="100">
						<s:fielderror fieldName="bean.agent_customer_name" /> 
						<s:textfield name="bean.agent_customer_name" size="25" maxlength="" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.agent_customer_id" />
					</td>
					
					<td width="150"><g:Fieldlabel text="Consignee" isRequired="false" /></td>
					<td width="100">
						<s:textfield name="bean.consignee" size="25" maxlength="" readonly="true" cssClass="readOnlyTextBox"/>
					</td>	
				</tr>
				<!-- 5 -->
				<tr>
					<td width="150"><g:Fieldlabel text="Origin/Destination" isRequired="false" /></td>
					<td width="100">
						<s:textfield name="bean.origin_dest" size="25" maxlength="" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 5 -->
				
				<!-- 6 -->
				<tr>
					<td width="150"><g:Fieldlabel text="IGM No" isRequired="false" /></td>
					<td width="100">
						<s:textfield name="bean.igm_no" size="25" maxlength="" readonly="true" cssClass="readOnlyTextBox"/>
					</td>	
					
					<td width="150"><g:Fieldlabel text="IGM Date" isRequired="false" /></td>
					<td width="100">
						<s:textfield name="bean.igm_dt_s" size="25" maxlength="" readonly="true" cssClass="readOnlyTextBox"/>
					</td>	
				</tr>
				<!-- 6 -->
				
				<!-- 7 -->
				<tr>
					<td width="150"><g:Fieldlabel text="SB/BOE No" isRequired="false" /></td>
					<td width="100">
						<s:textfield name="bean.sb_no" size="25" maxlength="" readonly="true" cssClass="readOnlyTextBox"/>
					</td>	
					
					<td width="150"><g:Fieldlabel text="SB/BOE Date" isRequired="false" /></td>
					<td width="100">
						<s:textfield name="bean.sb_dt_s" size="25" maxlength="" readonly="true" cssClass="readOnlyTextBox"/>
					</td>	
				</tr>
				<!-- 7 -->
				
				<!-- 8 -->
				<tr>
					<td width="150"><g:Fieldlabel text="Foreign/Coastal" isRequired="false" /></td>
					<td width="100">
						<s:textfield name="bean.foreign_coastal" size="25" maxlength="" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td width="150"><g:Fieldlabel text="Cargo Name" isRequired="false" /></td>
					<td width="100">
						<s:textfield name="bean.cargo" size="25" maxlength="" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					<td width="150"><g:Fieldlabel text="Ship Stores" isRequired="false" /></td>
					<td width="100">
						<s:textfield name="bean.ship_store_flag" size="25" maxlength="" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- 8 -->
				</table>
				</br>
				<table>
						<tr>
							<td>
								<g:Fieldlabel text="IGM / Shipping Bill Document" isRequired="false" />
							</td>
							<td>
								<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/downloadFile.jsp',[['downloadFileId','<s:property value="cleanDocNo"/>$<s:property value="bean.igmsbd"/>']])"  >
								 	<s:property value="bean.igmsbd"/>
								</a>
								<s:hidden name="bean.igmsbd"/>
								<s:fielderror fieldName="bean.igmsbdDoc_msg" />
							</td>
							<td>
								<g:Fieldlabel text="Bill Of Entry / LEO Document" isRequired="false" />
							</td>
							<td>
								<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/downloadFile.jsp',[['downloadFileId','<s:property value="cleanDocNo"/>$<s:property value="bean.boeleod"/>']])"  >
								 	<s:property value="bean.boeleod"/>
								</a>
								<s:hidden name="bean.boeleod"/>
								<s:fielderror fieldName="bean.boeleodDoc_msg" />    
							</td>
							<td>
								<g:Fieldlabel text="Invoice Document" isRequired="false" />
							</td>
							<td>
								<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/downloadFile.jsp',[['downloadFileId','<s:property value="cleanDocNo"/>$<s:property value="bean.invod"/>']])"  >
								 	<s:property value="bean.invod"/>
								</a>
								<s:hidden name="bean.invod"/>
								<s:fielderror fieldName="bean.invodDoc_msg" /> 
							</td>
							<td>
								<g:Fieldlabel text="Packing List Document" isRequired="false" />
							</td>
								<td>
								<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/downloadFile.jsp',[['downloadFileId','<s:property value="cleanDocNo"/>$<s:property value="bean.pld"/>']])"  >
								 	<s:property value="bean.pld"/>
								</a>
								<s:hidden name="bean.pld"/>
								<s:fielderror fieldName="bean.pldDoc_msg" />
							</td>
							<td>
								<g:Fieldlabel text="Any Other Document" isRequired="false" />
							</td>
							<td>
								<a href="#" onclick="postForm('<%=request.getContextPath()%>/jsp/common/downloadFile.jsp',[['downloadFileId','<s:property value="cleanDocNo"/>$<s:property value="bean.aod"/>']])"  >
								 	<s:property value="bean.aod"/>
								</a>
								<s:hidden name="bean.aod"/>
								<s:fielderror fieldName="bean.aodDoc_msg" />
							</td>
						</tr>
				</table>
				<p align="right"><a href="javascript:openReport();">IGM/Shipping Bill Report</a></p>  
				</br>
			<table>
				<tr>
				<!-- <td  width="150">Assessed</td> -->
				<td  width="150"><b><font size="3" color="blue">Assessed</font></b></td>
				<td width="200"></td>
				<td  width="150"><b><font size="3" color="blue">Actual</font></b></td>
				<td width="200"></td>
				<td  width="150"><b><font size="3" color="blue">Refund</font></b></td>
				<td width="200"></td>
				</tr>
				<tr>					
					<td width="150"><g:Fieldlabel text = "Quantity(MT)" isRequired = "false" /></td>
					<td width="200">
						<s:fielderror fieldName = "assDetailBean.qty_tons" /> 
						<s:textfield name = "assDetailBean.qty_tons" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td width="150"><g:Fieldlabel text = "Quantity(MT)" isRequired = "false" /></td>
					<td width="200">
						<s:fielderror fieldName = "actualDetailBean.qty_tons" /> 
						<s:textfield name = "actualDetailBean.qty_tons" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
<!--  					<td id="additionalEduCess" style="display:none;" width="150"><g:Fieldlabel text = "Quantity(MT)" isRequired = "false" /></td>
					<td id="refundEduCess" style="display:none;" width="150"><g:Fieldlabel text = "Quantity(MT)" isRequired = "false" /></td>-->
					<td width="150"><g:Fieldlabel text = "Quantity(MT)" isRequired = "false" /></td>
					<td width="200">
						<s:fielderror fieldName = "bean.refund_qty_tons" /> 
						<s:textfield name = "bean.refund_qty_tons" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				
				<tr>
					<td width="150"><g:Fieldlabel text = "Quantity Uom" isRequired = "false" /></td>
					<td width="200">
						<s:fielderror fieldName = "assDetailBean.quantity_weight" /> 
						<s:textfield name = "assDetailBean.quantity_weight" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:textfield name = "assDetailBean.quantityUomDesc" size="5" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name= "assDetailBean.quantity_uom" />
					</td>
					
					<td width="150"><g:Fieldlabel text = "Quantity Uom" isRequired = "false" /></td>
					<td width="200">
						<s:fielderror fieldName = "actualDetailBean.quantity_weight" /> 
						<s:textfield name = "actualDetailBean.quantity_weight" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:textfield name = "actualDetailBean.quantityUomDesc" size="5" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name= "actualDetailBean.quantity_uom" />
					</td>
					
					<td  width="150"><g:Fieldlabel text = "Quantity Uom" isRequired = "false" /></td>
					<td width="200">
						<s:fielderror fieldName = "bean.refund_quantity_weight" /> 
						<s:textfield name = "bean.refund_quantity_weight" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<s:textfield name = "bean.refund_quantityUomDesc" size="5" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name= "bean.refund_quantity_uom" />
					</td>
				</tr>
				
				
				<tr>
				<td nowrap="nowrap"><g:Fieldlabel text = "FOB CIF" isRequired = "false" /></td>
				<td width="300">
				<s:fielderror fieldName = "assDetailBean.fob_cif" /> 
				<s:textfield name = "assDetailBean.fob_cif" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				
				<td width="150"><g:Fieldlabel text = "FOB CIF" isRequired = "false" /></td>
				<td width="300">
				<s:fielderror fieldName = "actualDetailBean.fob_cif" /> 
				<s:textfield name = "actualDetailBean.fob_cif" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				
				<td width="150"><g:Fieldlabel text = "FOB CIF" isRequired = "false" /></td>
				<td width="200">
				<s:fielderror fieldName = "bean.refund_fob_cif" /> 
				<s:textfield name = "bean.refund_fob_cif" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				</tr>	
					
				<tr>
				<td width="150"><g:Fieldlabel text = "Rate" isRequired = "false" /></td>
				<td width="200">
				<s:fielderror fieldName = "assDetailBean.assess_rate" /> 
				<s:textfield name = "assDetailBean.assess_rate" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				<td width="150"><g:Fieldlabel text = "Rate" isRequired = "false" /></td>
				<td width="200">
				<s:fielderror fieldName = "actualDetailBean.assess_rate" /> 
				<s:textfield name = "actualDetailBean.assess_rate" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				<td width="150"><g:Fieldlabel text = "Rate" isRequired = "false" /></td>
				<td width="200">
				<s:fielderror fieldName = "bean.refund_rate" /> 
				<s:textfield name = "bean.refund_rate" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				</tr>
				
				<tr>
				<td width="150"><g:Fieldlabel text = "Amount" isRequired = "false" /></td>
				<td width="200">
				<s:fielderror fieldName = "assDetailBean.assess_amt" /> 
				<s:textfield name = "assDetailBean.assess_amt" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				
				<td width="150"><g:Fieldlabel text = "Amount" isRequired = "false" /></td>
				<td width="200">
				<s:fielderror fieldName = "actualDetailBean.assess_amt" /> 
				<s:textfield name = "actualDetailBean.assess_amt" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				
				<td width="150"><g:Fieldlabel text = "Amount" isRequired = "false" /></td>
				<td width="200">
				<s:fielderror fieldName = "bean.refund_amount" /> 
				<s:textfield name = "bean.refund_amount" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				</tr>
				
				<tr>
				<td width="150"><g:Fieldlabel text = "GST" isRequired = "false" /></td>
				<td width="100">
					<s:fielderror fieldName = "bean.ass_st_inc_cess" /> 
					<s:textfield name = "bean.ass_st_inc_cess" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
				
				<td width="150"><g:Fieldlabel text = "GST" isRequired = "false" /></td>
				<td width="100">
						<s:fielderror fieldName = "bean.act_st_inc_cess" /> 
						<s:textfield name = "bean.act_st_inc_cess" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				
<!-- 			<td id="additionalST" style="display:none;"><g:Fieldlabel text = "ST incl. cess" isRequired = "false" /></td>
					<td id="refundST" style="display:none;"><g:Fieldlabel text = "ST incl. cess" isRequired = "false" /></td> -->	
					<td width="150"><g:Fieldlabel text = "GST" isRequired = "false" /></td>
					<td width="100">
						<s:fielderror fieldName = "bean.ref_st_inc_cess" /> 
						<s:textfield name = "bean.ref_st_inc_cess" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				
				<tr>
				<td width="150"><g:Fieldlabel text = "Total" isRequired = "false" /></td>
				<td width="200">
						<s:fielderror fieldName = "bean.ref_assess_tot_amt" /> 
						<s:textfield name = "bean.ref_assess_tot_amt" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				
				<td><g:Fieldlabel text = "Total" isRequired = "false" /></td>
					<td width="200">
						<s:fielderror fieldName = "bean.ref_actual_tot_amt" /> 
						<s:textfield name = "bean.ref_actual_tot_amt" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
<!-- 					<td id="additionalHEduCess" style="display:none;"><g:Fieldlabel text = "Additional Total Amount" isRequired = "false" /></td>
					<td id=refundHEduCess style="display:none;"><g:Fieldlabel text = "Refund Total Amount" isRequired = "false" /></td> -->
					<td><g:Fieldlabel text = "Total" isRequired = "false" /></td>
					<td width="200">
						<s:fielderror fieldName = "bean.ref_total" /> 
						<s:textfield name = "bean.ref_total" size="30" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>	
				<s:hidden name="bean.status_flag" />
				</table>
			</div>
		</div>
		</div>
		<table width="100%">
		<tr>			
			<td align="center">
					<g:SubmitButton buttonId="portOperation.transaction.wharfageEndorsement.add.save" 
									buttonLabel="Save" classStyle = "button_example"/>
			</td>
		</tr>
		</table>	
		<table width="100%">
		<tr>
			<td align="left">	          
				<g:QuickLink text="Back to Wharfage Endorsement Show Page" 
						     linkAccessId="portOperation.transaction.wharfageEndorsement.show"
						     task="show" />	          
			</td>
		</tr>
		</table>
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
		<div class="blanket" id="blanket_popupID"  style="display:none;overflow:none"></div>
		<div class="popUpDiv" id="popUpDiv_popupID" style="display:none;overflow:none"></div>
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
<script type="text/javascript">
// Commneted by Soumita on 02.05.2013 as per new spec sent by Subhabrata da
//openBlock();
/* function afterLookup(lookupID)
{    
	if(lookupID=="lookUpPaymentMode")
	{
		var paymentMode=document.getElementById("paymentFlg").value;
		var type=document.getElementById("ddCashChequeFlg").value;
		if(paymentMode=="S"){
			document.getElementById("chqDdFlg").removeAttribute("style");
			if(type=="Q" || type=="D"){
				document.getElementById("chqDD").removeAttribute("style");
			}else{
				document.getElementById("chqDD").style.display='none';
				document.getElementById("chqNo").value="";
				document.getElementById("chqDt").value="";
			}
		}else{
			document.getElementById("chqDdFlg").style.display='none';
			document.getElementById("chqDD").style.display='none';
			document.getElementById("chqNo").value="";
			document.getElementById("chqDt").value="";
		}
	} */
	
	/* Added by Soumita on 02.05.2013 as per new spec sent by Subhabrata da */
	function afterLookup(lookupID)
	{    
		if(lookupID=="lookUpApplicationNo")
		{
			var iaEa=document.forms[0].elements['bean.appl_no'].value;
			if(iaEa.length > 12)
			{			
				document.forms[0].elements['task'].value='populateDetail';
				document.forms[0].submit();
			}
		}
	  		
		if(lookupID=="lookUpVessel")
		{
			document.forms[0].elements['bean.appl_no'].value='';
			/* document.forms[0].elements['bean.ref_endorsement_no'].value='';
			document.forms[0].elements['bean.ref_endorsement_date_s'].value=''; */
			document.forms[0].elements['bean.cfs_no'].value='';
			document.forms[0].elements['bean.cfs_date_s'].value='';
			document.forms[0].elements['bean.agent_customer_name'].value='';
			document.forms[0].elements['bean.consignee'].value='';
			document.forms[0].elements['bean.origin_dest'].value='';
			document.forms[0].elements['bean.igm_no'].value='';
			document.forms[0].elements['bean.igm_dt_s'].value='';
			document.forms[0].elements['bean.sb_no'].value='';
			document.forms[0].elements['bean.sb_dt_s'].value='';
			document.forms[0].elements['bean.foreign_coastal'].value='';
			document.forms[0].elements['bean.cargo'].value='';
			
			document.forms[0].elements['assDetailBean.qty_tons'].value='';
			document.forms[0].elements['actualDetailBean.qty_tons'].value='';
			document.forms[0].elements['bean.refund_qty_tons'].value='';
			
			document.forms[0].elements['assDetailBean.quantity_weight'].value='';
			document.forms[0].elements['assDetailBean.quantityUomDesc'].value='';
			document.forms[0].elements['actualDetailBean.quantity_weight'].value='';
			document.forms[0].elements['actualDetailBean.quantityUomDesc'].value='';
			document.forms[0].elements['bean.refund_quantity_weight'].value='';
			document.forms[0].elements['bean.refund_quantityUomDesc'].value='';
			
			document.forms[0].elements['assDetailBean.fob_cif'].value='';
			document.forms[0].elements['actualDetailBean.fob_cif'].value='';
			document.forms[0].elements['bean.refund_fob_cif'].value='';
			
			document.forms[0].elements['assDetailBean.assess_rate'].value='';
			document.forms[0].elements['actualDetailBean.assess_rate'].value='';
			document.forms[0].elements['bean.refund_rate'].value='';
			
			document.forms[0].elements['assDetailBean.assess_amt'].value='';
			document.forms[0].elements['actualDetailBean.assess_amt'].value='';
			document.forms[0].elements['bean.refund_amount'].value='';
			
			document.forms[0].elements['bean.ass_st_inc_cess'].value='';
			document.forms[0].elements['bean.act_st_inc_cess'].value='';
			document.forms[0].elements['bean.ref_st_inc_cess'].value='';
			
			document.forms[0].elements['bean.ref_assess_tot_amt'].value='';
			document.forms[0].elements['bean.ref_actual_tot_amt'].value='';
			document.forms[0].elements['bean.ref_total'].value='';
		}
	}

	
	function openReport(params,task){ 
		var purpose=document.getElementsByName('bean.appl_type')[0].value;
		
		var igm=document.getElementsByName('bean.igm_no')[0].value;
		var igmDate=document.getElementsByName('bean.igm_dt_s')[0].value;
		
		var sb=document.getElementsByName('bean.sb_no')[0].value;
		var sbDate=document.getElementsByName('bean.sb_dt_s')[0].value;

		var flag=false;
		if(purpose=='I' || purpose=='T')
		{
			if(igm=='')
			{
				alert("IGM No is Required.");
			}
			else if(igmDate=='')
			{
				alert("IGM Date is Required.");
			}
			else
			{
				flag=true;
//				document.forms[0].elements['task'].value='customDocumentReport';
//				document.forms[0].submit();
			}
		}
		if(purpose=='E')
		{
			if(sb=='')
			{
				alert("Shipping Bill No is Required.");
			}
			else if(sbDate=='')
			{
				alert("Shipping Bill Date is Required.");
			}
			else
			{
				flag=true;
//				document.forms[0].elements['task'].value='customDocumentReport';
//				document.forms[0].submit();
			}
		}
		
	    if(flag)
	    {
	    	 var vwid=900;	
	    	 var vhth=500;
	    	
	    	
	    	 var v_width=1000;
	    	 var v_height=1000;
	    	 var v_left=20;
	    	 var v_top=50;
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
			ss=ss+"<div border='0' width='100%' height='5px' style='overflow:none' >";// new add
			
			ss=ss+"<span align='right'>";
			ss=ss+"<img src=\""+contextPath+"/image/Cancel.JPG\" alt=\"Close\" title=\"Close\" onclick=\"popupMessageClose()\" />";
			ss=ss+"</span>";
			ss=ss+"</div>";// new add
			ss=ss+"</td></tr>";
			ss=ss+"<tr><td>";
		    
		    ss=ss+"<div style='overflow:auto'>";
			ss=ss+"<iframe src=\""+contextPath+"/jsp/portOperation/agent/application/importExportApplication/customDocumentReport.jsp?purpose="+purpose+"&igm="+igm+"&igmDate="+igmDate+"&sb="+sb+"&sbDate="+sbDate+"\" style='border:1px solid gray;background:white' name=lookupfrm id=lookupfrm width="+(vwid+5)+" height="+(vhth)+"/>";
			ss=ss+"</div>";
			ss=ss+"</td></tr>";
		    ss=ss+"</table>";
		    
			newdiv.innerHTML = ss;
		    document.body.appendChild(newdiv);
	    }
		
	} 
	
 	$(document).ready(function(){
 		
 		setAutoComplete('WharfageEndorsementAction.action','lookUpAutoVessel','bean.vessel_no,bean.vessel_name,bean.vcn',1, 'Vessel No,100,Vessel Name,200', null);
 		setAutoComplete('WharfageEndorsementAction.action','lookUpAutoApplicationNo','bean.appl_no,bean.appl_name,bean.agent_customer_name,bean.appl_type,bean.agent_customer_id,bean.assess_qty,bean.actual_qty,bean.location_type,message_field',1, 'Application No,200', 'bean.vcn','8###Payment not Realized');
 	});


// BLOCKED BY AYAN @ 16/01/2013
// function openBlock()
// {
// 	var paymentMode=document.getElementById("paymentFlg").value;
// 	var type=document.getElementById("ddCashChequeFlg").value;
// 	if(paymentMode=="S"){
// 		document.getElementById("chqDdFlg").removeAttribute("style");
// 		if(type=="Q" || type=="D"){
// 			document.getElementById("chqDD").removeAttribute("style");
// 		}else{
// 			document.getElementById("chqDD").style.display='none';
// 			document.getElementById("chqNo").value="";
// 			document.getElementById("chqDt").value="";
// 		}
// 	}else{
// 		document.getElementById("chqDdFlg").style.display='none';
// 		document.getElementById("chqDD").style.display='none';
// 		document.getElementById("chqNo").value="";
// 		document.getElementById("chqDt").value="";
// 	}
// }
</script>
</html>
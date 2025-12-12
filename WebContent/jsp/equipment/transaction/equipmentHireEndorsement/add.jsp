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
		<s:form action="EquipmentHireEndorsementAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="addSave" />
			<s:hidden name="pk" value="" />		
			<s:hidden name="lpk" value="" />
			
			<div align="center" >
				<div align="left" style="width:99%" id="tabberidx" class="tabber">
				
					<!-- *** Header Tab Starts Here *** -->
					<div class="tabbertab" style="height:400px;overflow:auto">
						<H2>Header</H2>
						<table>	
						     <tr>
						    <td>&nbsp;</td>
						    </tr>						    			
							<!-- R1 Start -->
							<tr>								
								<td><g:Fieldlabel text="Agent" /></td>
								<td>
									<s:fielderror fieldName="bean.agentName" /> 
									<s:textfield name="bean.agentName" size="25" readonly="true"  cssClass="readOnlyTextBox"/>
									<s:hidden name="bean.agent_cd"/>
									<s:hidden name="bean.agent_category"/>
									<g:Lookup 
									  lookupID="lookup_agent"
							          fieldNames="stevedor_agent_name,agent_category,stevedor_agent,"
									  columnNames="Agent,Category"
								      textFieldNames="bean.agentName,bean.agent_category,bean.agent_cd"
								      actionName="EquipmentHireEndorsementAction.action" task="lookupAgent" 
									  lookupTitle="Agent"
								      height="200"
								      width="500"
								     />								
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="Vessel Number" /></td>
								<td width="300">
								    <s:fielderror fieldName="bean.vessel_no" /> 
									<s:textfield name="bean.vessel_no" size="20" readonly="true"  cssClass="readOnlyTextBox"/>																			         
									<s:hidden name="bean.vcn"/>
									<s:hidden name="bean.vessel_name"/>	
									<g:Lookup 
											  lookupID="lookup_vcn"
									          fieldNames="vessel_no,vessel_name,calinv_vcn"
											  columnNames="Vessel Number,Vessel Name"
										      textFieldNames="bean.vessel_no,bean.vessel_name,bean.vcn"
										      actionName="EquipmentRequisitionAction.action" task="lookupVCN" 
											  lookupTitle="VesselNo"
										      height="200"
										      width="700"
									/>
								</td>
							</tr>
							<!-- R1 End -->	
							
							<!-- R2 Start -->
							<tr>
								<td nowrap="nowrap" ><g:Fieldlabel text="Remarks" /></td>
								<td colspan="2">
									<s:fielderror fieldName="bean.remarks" /> 
									<s:textarea name="bean.remarks" rows="2" cols="50" />
								</td>
							</tr>
							<!-- R2 End -->
						</table>	
						<table border='1' >	
						    <tr >
						    <th colspan="6" align="center" bgcolor="lightblue"> Assessment </th>
						    </tr>
						    
							<tr>								
								<td><g:Fieldlabel text="Total amount" /></td>
								<td>
									<s:fielderror fieldName="bean.assessed_tot_amt" /> 
									<s:textfield name="bean.assessed_tot_amt" size="12" readonly="true"  cssClass="rightToLeftReadOnlyTextBox"/>
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="GST" /></td>
								<td>
									<s:fielderror fieldName="bean.assessed_tot_ser_tax" /> 
									<s:textfield name="bean.assessed_tot_ser_tax" size="12" readonly="true"  cssClass="rightToLeftReadOnlyTextBox"/>
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="TDS" /></td>
								<td>
									<s:fielderror fieldName="bean.assessed_tot_tds" /> 
									<s:textfield name="bean.assessed_tot_tds" size="12" readonly="true"  cssClass="rightToLeftReadOnlyTextBox"/>
								</td>
							</tr>
						</table>
						<table border='1' >	
						   <tr >
						    <th colspan="6" align="center" bgcolor="lightblue"> Actual </th>
						    </tr>
							<tr>								
								<td><g:Fieldlabel text="Total amount" /></td>
								<td>
									<s:fielderror fieldName="bean.actual_tot_amt" /> 
									<s:textfield name="bean.actual_tot_amt" size="12" readonly="true"  cssClass="rightToLeftReadOnlyTextBox"/>
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="GST" /></td>
								<td>
									<s:fielderror fieldName="bean.actual_tot_ser_tax" /> 
									<s:textfield name="bean.actual_tot_ser_tax" size="12" readonly="true"  cssClass="rightToLeftReadOnlyTextBox"/>
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="TDS" /></td>
								<td>
									<s:fielderror fieldName="bean.actual_tot_tds" /> 
									<s:textfield name="bean.actual_tot_tds" size="12" readonly="true"  cssClass="rightToLeftReadOnlyTextBox"/>
								</td>
							</tr>
						</table>
						<table border='1' >	
						    <tr>
						    <th colspan="6" align="center" bgcolor="lightblue">
								    <div id='magicDiv_totalRefundAddtnlType_div_R1' style='display:none'>
									<g:Fieldlabel text="Refund" isRequired="true" />
									</div>
									
									<div id='magicDiv_totalRefundAddtnlType_div_A1' style='display:none'>
									<g:Fieldlabel text="Additional Amount" isRequired="true" />
									</div>								    
						    </th>						    
						    </tr>
							<tr>								
								<td colspan="3" align="right">
								<div id='magicDiv_totalRefundAddtnlType_div_R1' style='display:none'>
								<g:Fieldlabel text="Refund" />
								</div>
								<div id='magicDiv_totalRefundAddtnlType_div_A1' style='display:none'>
								<g:Fieldlabel text="Additional Amount" />
								</div>
								</td>
								<td colspan="3" align="left">
								    <s:hidden name="bean.tot_refund_amt"/>
								    <s:hidden name="temp2" />
									<s:fielderror fieldName="bean.tot_refund_amt_abs" /> 
									<s:textfield name="bean.tot_refund_amt_abs" size="12" readonly="true"  cssClass="rightToLeftReadOnlyTextBox"/>
								</td>
							</tr>
						</table>
					</div>
					<!-- *** Header Tab Ends Here *** -->
					
					<!-- *** Equipment Tab Starts Here *** -->
					<div class="tabbertab" style="height:500px;overflow:auto">
						<H2>Detail</H2>						
						<table>
							<!-- R1 Start -->
							<tr>
								<!-- Achintya Start - 26102012; as instructed by Subhajit Da (Subhajit Saha). -->
								<%--
								<td nowrap="nowrap" ><g:Fieldlabel text="Hire Assessment Id" isRequired="true" /></td>
								<td width="300">
									<s:fielderror fieldName="endorseHireDetailEBean.eq_hire_assm_id" />
									<s:textfield name="endorseHireDetailEBean.eq_hire_assm_id" size="25" readonly="true" cssClass="readOnlyTextBox" />
									
									<g:Lookup 
											  lookupID="lookup_HireAssm_Id"
									          fieldNames="eq_hire_assm_id,vcn,vessel_name,vessel_no,assess_amt,act_amt,refund_amt,assess_ser_tax,assess_tds,act_ser_tax,act_less_tds,cfs_no"
											  columnNames="Hire Assessment Id,VCN,Vessel Name,Vessel Number,Assessment Amount,Actual Amount,Refund Amount"
										      textFieldNames="endorseHireDetailEBean.eq_hire_assm_id,endorseHireDetailEBean.vcn,endorseHireDetailEBean.vessel_name,endorseHireDetailEBean.vessel_no,endorseHireDetailEBean.ass_amount,endorseHireDetailEBean.act_amount,endorseHireDetailEBean.refund_amt,endorseHireDetailEBean.ass_st,endorseHireDetailEBean.ass_tds,endorseHireDetailEBean.act_st,endorseHireDetailEBean.act_tds,endorseHireDetailEBean.cfs_no"
										      actionName="EquipmentHireEndorsementAction.action" task="lookupEqHireAssmId" 
										      paramLists="bean.agent_cd" 
					                          paramFieldNames="Agent Cd"
											  lookupTitle="Hire Assessment Id"
										      height="200"
										      width="500"
									/>
									
									
								</td>
								--%>
								<td nowrap="nowrap" ><g:Fieldlabel text="CFS No." /></td>
								<td width="300">
									<s:fielderror fieldName="endorseHireDetailEBean.cfs_no" /> 
									<s:hidden name="endorseHireDetailEBean.cfs_date_s"/>									
									<s:textfield name="endorseHireDetailEBean.cfs_no" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox" />
									
									<g:Lookup 
											  lookupID="lookup_HireAssm_Id"
									          fieldNames="cfs_no,cfs_date,vessel_name,vessel_no,assessTotalAmt,actTotalAmt,refund_amt_abs,status,assess_ser_tax,assess_tds,act_ser_tax,act_less_tds,refund_amt,assess_amt,act_amt,assess_unit_val,act_unit_val,eq_hire_assm_id,vcn"
											  columnNames="CFS No,CFS Date,Vessel Name,Vessel Number,Assessed Amount,Actual Amount,Refund Amount,Payment Status"
										      textFieldNames="endorseHireDetailEBean.cfs_no,endorseHireDetailEBean.cfs_date_s,endorseHireDetailEBean.vessel_name,endorseHireDetailEBean.vessel_no,endorseHireDetailEBean.assessTotalAmt,endorseHireDetailEBean.actTotalAmt,endorseHireDetailEBean.refund_amt_abs,endorseHireDetailEBean.paymentRealizeFlag,endorseHireDetailEBean.ass_st,endorseHireDetailEBean.ass_tds,endorseHireDetailEBean.act_st,endorseHireDetailEBean.act_tds,endorseHireDetailEBean.refund_amt,endorseHireDetailEBean.ass_amount,endorseHireDetailEBean.act_amount,endorseHireDetailEBean.assess_unit_val,endorseHireDetailEBean.act_unit_val,endorseHireDetailEBean.eq_hire_assm_id,endorseHireDetailEBean.vcn"
										      actionName="EquipmentHireEndorsementAction.action" task="lookupEqHireAssmId" 
										      paramLists="bean.agent_cd,bean.agent_category,bean.vessel_no" 
					                          paramFieldNames="Agent Cd,Agent Category,Vessel No"
											  lookupTitle="Hire Assessment Id"
										      height="200"
										      width="1000"
									/> 
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="Payment Status" isRequired="true"/></td>
								<td>
									<s:fielderror fieldName="endorseHireDetailEBean.paymentRealizeFlag" /> 
									<s:textfield name="endorseHireDetailEBean.paymentRealizeFlag" size="17" readonly="true" cssClass="readOnlyTextBox" /> 
								</td>
								
								<!-- Achintya End - 26102012 -->
							</tr>
							<!-- R1 End -->	
							<!-- R2 Start -->
							<tr>								
								<td nowrap="nowrap" ><g:Fieldlabel text="VCN" isRequired="true"/></td>
								<td>
									<s:fielderror fieldName="endorseHireDetailEBean.vcn" /> 
									<s:textfield name="endorseHireDetailEBean.vcn" size="15" maxlength="14" readonly="true" cssClass="readOnlyTextBox" /> 
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="Vessel Name" isRequired="true"/></td>
								<td>
									<s:fielderror fieldName="endorseHireDetailEBean.vessel_name" /> 
									<s:textfield name="endorseHireDetailEBean.vessel_name" size="15" maxlength="14" readonly="true" cssClass="readOnlyTextBox" /> 
								</td>
							</tr>
							<tr>
								<td nowrap="nowrap" ><g:Fieldlabel text="Vessel Number" isRequired="true"/></td>
								<td>
									<s:fielderror fieldName="endorseHireDetailEBean.vessel_no" /> 
									<s:textfield name="endorseHireDetailEBean.vessel_no" size="15" maxlength="14" readonly="true" cssClass="readOnlyTextBox" /> 
								</td>
								<!-- Achintya Start - 26102012; as instructed by Subhajit Da (Subhajit Saha). -->
								<%--
								<td nowrap="nowrap" ><g:Fieldlabel text="CFS No." /></td>
								<td>
									<s:fielderror fieldName="endorseHireDetailEBean.cfs_no" /> 
									<s:textfield name="endorseHireDetailEBean.cfs_no" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox" /> 
								</td>
								--%>
								
								<td nowrap="nowrap" ><g:Fieldlabel text="Hire Assessment Id" isRequired="true" /></td>
								<td width="300">
									<s:fielderror fieldName="endorseHireDetailEBean.eq_hire_assm_id" />
									<s:textfield name="endorseHireDetailEBean.eq_hire_assm_id" size="25" readonly="true" cssClass="readOnlyTextBox" />
								</td>
								<!-- Achintya End - 26102012 -->	
							</tr>
							<!-- R2 End -->	
							<!-- R3 Start -->
							<tr>								
								<td nowrap="nowrap" ><g:Fieldlabel text="Assessment Unit" /></td>
								<td>
									<s:fielderror fieldName="endorseHireDetailEBean.assess_unit_val" /> 
									<s:textfield name="endorseHireDetailEBean.assess_unit_val" size="12" maxlength="12" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="Actual Unit" /></td>
								<td>
									<s:fielderror fieldName="endorseHireDetailEBean.act_unit_val" /> 
									<s:textfield name="endorseHireDetailEBean.act_unit_val" size="12" maxlength="12" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
								</td>	
							</tr>
							<tr>								
								<td nowrap="nowrap" ><g:Fieldlabel text="Assessment Amount" /></td>
								<td>
									<s:fielderror fieldName="endorseHireDetailEBean.ass_amount" /> 
									<s:textfield name="endorseHireDetailEBean.ass_amount" size="12" maxlength="12" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="Actual Amount" /></td>
								<td>
									<s:fielderror fieldName="endorseHireDetailEBean.act_amount" /> 
									<s:textfield name="endorseHireDetailEBean.act_amount" size="12" maxlength="12" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
								</td>	
							</tr>
							<!-- R3 End -->	
							 <!-- R4 Start -->
							<tr>								
								
								<td nowrap="nowrap" ><g:Fieldlabel text="Assessment ServiceTax" /></td>
								<td>
									<s:fielderror fieldName="endorseHireDetailEBean.ass_st" /> 
									<s:textfield name="endorseHireDetailEBean.ass_st" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="Actual ServiceTax" /></td>
								<td>
									<s:fielderror fieldName="endorseHireDetailEBean.act_st" /> 
									<s:textfield name="endorseHireDetailEBean.act_st" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
								</td>	
							</tr>
							<!-- R4 End -->	
							
							<!-- R5 Start -->
							<tr>
							    <td nowrap="nowrap" ><g:Fieldlabel text="Assessment TDS" /></td>
								<td>
									<s:fielderror fieldName="endorseHireDetailEBean.ass_tds" /> 
									<s:textfield name="endorseHireDetailEBean.ass_tds" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="Actual TDS" /></td>
								<td>
									<s:fielderror fieldName="endorseHireDetailEBean.act_tds" /> 
									<s:textfield name="endorseHireDetailEBean.act_tds" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
								</td>									
							</tr>
							<tr>
							    <td nowrap="nowrap" ><g:Fieldlabel text="Total Assessment Amount" /></td>
								<td>
									<s:fielderror fieldName="endorseHireDetailEBean.assessTotalAmt" /> 
									<s:textfield name="endorseHireDetailEBean.assessTotalAmt" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="Total Actual Amount" /></td>
								<td>
									<s:fielderror fieldName="endorseHireDetailEBean.actTotalAmt" /> 
									<s:textfield name="endorseHireDetailEBean.actTotalAmt" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
								</td>									
							</tr>
							<!-- R5 End -->	
							
							<!-- R6 Start -->
							<tr>
								<td nowrap="nowrap" >
								    <div id='magicDiv_refundAddtnlType_div_R1' style='display:none'>
									<g:Fieldlabel text="Refund Amount" isRequired="true" />
									</div>
									
									<div id='magicDiv_refundAddtnlType_div_A1' style='display:none'>
									<g:Fieldlabel text="Additional Amount" isRequired="true" />
									</div>								    
						         </td>
								<td>
								    <s:hidden name="endorseHireDetailEBean.refund_amt"/>
								    <s:hidden name="temp1" />
								    <s:hidden name="endorseHireDetailEBean.payment_mode" />
									<s:fielderror fieldName="endorseHireDetailEBean.refund_amt_abs" /> 
									<s:textfield name="endorseHireDetailEBean.refund_amt_abs" size="12" maxlength="12" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
								</td>
									
								<!-- Achintya Start - 10102012; for EDI  -->
								<!-- td nowrap="nowrap" ><g:Fieldlabel text="Payment Mode" /></td>
								<td>
									<s:fielderror fieldName="endorseHireDetailEBean.payment_mode" /> 
									<s:select name="endorseHireDetailEBean.payment_mode" label="Payment Mode"
										list="paymentModeDesc" listKey="key" listValue="value" headerKey="them_1"
									/> 
								</td -->
								<!-- Achintya End - 10102012; for EDI  -->	
								
							</tr>
							<!-- R6 End -->						
						</table>
						
						<table width="100%">
							<tr>
							 	<td align="right">
							 		<g:MultiEntryButton task="onOkClickForEndorseHireDetailOnAddPage" buttonId="equipment.transaction.equipmentHireEndorsement.detailtab.ok" buttonLabel="OK" gridID="equipmentHireEndorsement_grid_id" />
								</td>
						 	</tr>	 
						</table>
	
						<!-- Achintya Start - 26102012; as instructed by Subhajit Da (Subhajit Saha). -->
						<%--
						<g:Grid tableLabel="Endorsement - Equipment Hire List"
						    fieldNames="eq_hire_assm_id,vcn,vessel_name,vessel_no,ass_amount,act_amount,refund_amt"
			                columnNames="Hire Assessment Id,VCN,Vessel Name,Vessel Number,Assessment Amount,Actual Amount,Refund Amount"
							columnLengths="10,20,20,20,20,20,10"
							hyperLinkdField="eq_hire_assm_id" primaryKeys="endorse_no,eq_hire_assm_id"
							actionName="EquipmentHireEndorsementAction.action" task="onGridClickForEndorseHireOnAddPage" 
							gridID="equipmentHireEndorsement_grid_id"
					        tableHeightInPx="160" 
					        
					        deleteLink="EquipmentHireEndorsementAction.action"
							deleteLinkTask="onGridDeleteClickForHireEndorsement"
							deleteLinkToolTip="Click to Delete this Endorsement - Equipment Hire"
							deleteLinkConfirmationMsg="Sure To Delete Parmanently?"
							/>	
						--%>
						<g:Grid tableLabel="Endorsement - Equipment Hire List"
						    fieldNames="cfs_no,eq_hire_assm_id,vcn,vessel_name,vessel_no,ass_amount,act_amount,refund_amt_abs"
			                columnNames="CFS No,Hire Assessment Id,VCN,Vessel Name,Vessel Number,Assessment Amount,Actual Amount,Refund/Additional Amount"
							columnLengths="12,12,10,10,10,10,10,10"
							hyperLinkdField="cfs_no" primaryKeys="endorse_no,eq_hire_assm_id"
							actionName="EquipmentHireEndorsementAction.action" task="onGridClickForEndorseHireOnAddPage" 
							gridID="equipmentHireEndorsement_grid_id"
					        tableHeightInPx="160" 
					        
					        deleteLink="EquipmentHireEndorsementAction.action"
							deleteLinkTask="onGridDeleteClickForHireEndorsement"
							deleteLinkToolTip="Click to Delete this Endorsement - Equipment Hire"
							deleteLinkConfirmationMsg="Sure To Delete Parmanently?"
						/>	
						<!-- Achintya End - 26102012 -->
					</div>
				</div>
			</div>
			<table width=100% >
				<tr>
					<td align=right><g:SubmitButton buttonId="equipment.transaction.equipmentHireEndorsement.add.save" buttonLabel="Save"/></td>
				</tr>		
				<tr>
					<td align="right">			     
						<g:QuickLink text="Back to Endorsement - Equipment Hire Show" task="show" />	          
					</td>
				</tr>
			</table>			
			<g:PopupMessage height="100" width="40" top="70" left="140"/> 
		</s:form>
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>	
	<script src="<%=request.getContextPath()%>/js/common.js"></script>
	<script type="text/javascript" language="javascript">
	magicDiv("temp1",false,"A","refundAddtnlType_div");
	magicDiv("temp2",false,"A","totalRefundAddtnlType_div");
	getTotalRefundAdditional();
	setDisplayOff();
	function setDisplayOff(){
		if(document.getElementsByName('bean.agentName')[0].value != null && document.getElementsByName('bean.agentName')[0].value != "")
		{  
			var agentLookup=document.getElementById('b_lookup_agent');
			agentLookup.style.display='none';
		}
		
		if(document.getElementsByName('bean.vessel_no')[0].value != null && document.getElementsByName('bean.vessel_no')[0].value != "")
		{  
			var agentLookup=document.getElementById('b_lookup_vcn');
			agentLookup.style.display='none';
		}
	}
	function afterLookup(lookupID){
		
		if(lookupID == 'lookup_HireAssm_Id')
		{
			var refund_amnt = document.forms[0].elements['endorseHireDetailEBean.refund_amt'].value;				
			if(refund_amnt < 0){
				document.forms[0].elements['temp1'].value = 'A';
			//	document.forms[0].elements['bean.ref_refund_tot_amt'].value = document.forms[0].elements['bean.ref_refund_tot_amt'].value * -1;
			}
			else if(refund_amnt >= 0){
				document.forms[0].elements['temp1'].value = 'R';
			}
			magicDiv("temp1",false,"Z","refundAddtnlType_div");
		}

		if(lookupID == 'lookup_agent')
		{  
			var agentLookup=document.getElementById('b_lookup_agent');
			agentLookup.style.display='none';
		}
		
		if(lookupID == 'lookup_vcn')
		{  
			var agentLookup=document.getElementById('b_lookup_vcn');
			agentLookup.style.display='none';
		}
		
		/* 
		
	 */	
    }

function getTotalRefundAdditional(){	
			var totRefund_amnt = document.forms[0].elements['bean.tot_refund_amt'].value;				
			if(totRefund_amnt < 0){
				document.forms[0].elements['temp2'].value = 'A';			
			}
			else if(totRefund_amnt >= 0){
				document.forms[0].elements['temp2'].value = 'R';
			}
			magicDiv("temp2",false,"Z","totalRefundAddtnlType_div");
    }
</script>
</html>
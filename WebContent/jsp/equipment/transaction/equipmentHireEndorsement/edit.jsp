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
<s:form action="EquipmentHireEndorsementAction" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />	
	<s:hidden name="bean.authorized_by" />
	<s:hidden name="bean.zone_id" />	
		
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
								<td><g:Fieldlabel text="Endorse No" /></td>
								<td>
									<s:fielderror fieldName="bean.endorse_no" /> 
									<s:textfield name="bean.endorse_no" size="20" readonly="true"  cssClass="readOnlyTextBox"/>																
								</td>
								<td><g:Fieldlabel text="Endorse Date" /></td>
								<td>
									<s:fielderror fieldName="bean.endorse_date" /> 
									<s:textfield name="bean.endorse_date_s" size="20" readonly="true"  cssClass="readOnlyTextBox"/>																
								</td>								
							</tr>
							<tr>								
								<td><g:Fieldlabel text="Agent" /></td>
								<td>
									<s:fielderror fieldName="bean.agentName" /> 
									<s:textfield name="bean.agentName" size="25" readonly="true"  cssClass="readOnlyTextBox"/>
									<s:hidden name="bean.agent_cd"/>
									<g:Lookup 
									  lookupID="lookup_agent"
							          fieldNames="agent_nm,party_cd"
									  columnNames="Agent"
								      textFieldNames="bean.agentName,bean.agent_cd"
								      actionName="EquipmentHireEndorsementAction.action" task="lookupAgent" 
									  lookupTitle="Agent"
								      height="200"
								      width="230"
								     />								
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="Vessel Number" /></td>
								<td width="300">
								    <s:fielderror fieldName="bean.vessel_no" /> 
									<s:textfield name="bean.vessel_no" size="20" readonly="true"  cssClass="readOnlyTextBox"/>																			         
									<s:hidden name="bean.vcn"/>
									<s:hidden name="bean.vessel_name"/>
								</td>
							</tr>
							<tr>
								<td nowrap="nowrap" ><g:Fieldlabel text="Remarks" /></td>
								<td colspan="2">
									<s:fielderror fieldName="bean.remarks" /> 
									<s:textarea name="bean.remarks" rows="2" cols="50" />
								</td>
							</tr>
							<!-- R1 End -->	
						</table>	
						<table border='1' >	
						    <tr >
						    <th colspan="6" align="center" bgcolor="lightblue"> Assessment </th>
						    </tr>
						    
							<tr>								
								<td><g:Fieldlabel text="Total amount" /></td>
								<td>
									<s:fielderror fieldName="bean.assessed_tot_amt" /> 
									<s:textfield name="bean.assessed_tot_amt" size="12" readonly="true"  cssClass="rightToLeftReadOnlyTextBox" />
								</td>
								<td nowrap="nowrap" >
										<g:Fieldlabel id="st" text="Service Tax" />
										<g:Fieldlabel id="gst" text="GST" />
								</td>
								<td>
									<s:fielderror fieldName="bean.assessed_tot_ser_tax" /> 
									<s:textfield name="bean.assessed_tot_ser_tax" size="12" readonly="true"  cssClass="rightToLeftReadOnlyTextBox" />
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="TDS" /></td>
								<td>
									<s:fielderror fieldName="bean.assessed_tot_tds" /> 
									<s:textfield name="bean.assessed_tot_tds" size="12" readonly="true"  cssClass="rightToLeftReadOnlyTextBox" />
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
									<s:textfield name="bean.actual_tot_amt" size="12" readonly="true"  cssClass="rightToLeftReadOnlyTextBox" />
								</td>
								<td nowrap="nowrap" >
										<g:Fieldlabel id="stAct" text="Service Tax" />
										<g:Fieldlabel id="gstAct" text="GST" />
								</td>
								<td>
									<s:fielderror fieldName="bean.actual_tot_ser_tax" /> 
									<s:textfield name="bean.actual_tot_ser_tax" size="12" readonly="true"  cssClass="rightToLeftReadOnlyTextBox" />
								</td>
								<td nowrap="nowrap" ><g:Fieldlabel text="TDS" /></td>
								<td>
									<s:fielderror fieldName="bean.actual_tot_tds" /> 
									<s:textfield name="bean.actual_tot_tds" size="12" readonly="true"  cssClass="rightToLeftReadOnlyTextBox" />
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
									<s:textfield name="bean.tot_refund_amt_abs" size="12" readonly="true"  cssClass="rightToLeftReadOnlyTextBox" />
								</td>
							</tr>
						</table>
					</div>
					<!-- *** Header Tab Ends Here *** -->
					
					<!-- *** Equipment Tab Starts Here *** -->
					<div class="tabbertab" style="height:350px;overflow:auto">
						<H2>Detail</H2>	
						<s:hidden name="endorseHireDetailEBean.endorse_no" />	
						<s:hidden name="endorseHireDetailEBean.oldEqHireAssmId" />									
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
									          fieldNames="eq_hire_assm_id,vcn,vessel_name,vessel_no,assess_amt,act_amt,refund_amt,assess_ser_tax,assess_tds,act_ser_tax,act_less_tds"
											  columnNames="Hire Assessment Id,VCN,Vessel Name,Vessel Number,Assessment Amount,Actual Amount,Refund Amount"
										      textFieldNames="endorseHireDetailEBean.eq_hire_assm_id,endorseHireDetailEBean.vcn,endorseHireDetailEBean.vessel_name,endorseHireDetailEBean.vessel_no,endorseHireDetailEBean.ass_amount,endorseHireDetailEBean.act_amount,endorseHireDetailEBean.refund_amt,endorseHireDetailEBean.ass_st,endorseHireDetailEBean.ass_tds,endorseHireDetailEBean.act_st,endorseHireDetailEBean.act_tds"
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
									<s:textfield name="endorseHireDetailEBean.cfs_no" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox" />
									
									<g:Lookup 
											  lookupID="lookup_HireAssm_Id"
									          fieldNames="cfs_no,eq_hire_assm_id,vcn,vessel_name,vessel_no,assess_amt,act_amt,refund_amt,assess_ser_tax,assess_tds,act_ser_tax,act_less_tds"
											  columnNames="CFS No,Hire Assessment Id,VCN,Vessel Name,Vessel Number,Assessment Amount,Actual Amount,Refund Amount"
										      textFieldNames="endorseHireDetailEBean.cfs_no,endorseHireDetailEBean.eq_hire_assm_id,endorseHireDetailEBean.vcn,endorseHireDetailEBean.vessel_name,endorseHireDetailEBean.vessel_no,endorseHireDetailEBean.ass_amount,endorseHireDetailEBean.act_amount,endorseHireDetailEBean.refund_amt,endorseHireDetailEBean.ass_st,endorseHireDetailEBean.ass_tds,endorseHireDetailEBean.act_st,endorseHireDetailEBean.act_tds"
										      actionName="EquipmentHireEndorsementAction.action" task="lookupEqHireAssmId" 
										      paramLists="bean.agent_cd" 
					                          paramFieldNames="Agent Cd"
											  lookupTitle="Hire Assessment Id"
										      height="200"
										      width="500"
									/> 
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
								
								<td nowrap="nowrap" >
										<g:Fieldlabel id="assST" text="Assessment ServiceTax" />
										<g:Fieldlabel id="assGST" text="Assessment GST" />
								</td>
								<td>
									<s:fielderror fieldName="endorseHireDetailEBean.ass_st" /> 
									<s:textfield name="endorseHireDetailEBean.ass_st" size="10" maxlength="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
								</td>
								<td nowrap="nowrap" >
										<g:Fieldlabel id="actST" text="Actual ServiceTax" />
										<g:Fieldlabel id="actGST" text="Actual GST" />
								</td>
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
								
								<!-- Achintya Start - 18102012; for EDI  -->
								<!-- td nowrap="nowrap" ><g:Fieldlabel text="Payment Mode" /></td>
								<td>
									<s:fielderror fieldName="endorseHireDetailEBean.payment_mode" /> 
									<s:select name="endorseHireDetailEBean.payment_mode" label="Payment Mode"
										list="paymentModeDesc" listKey="key" listValue="value" headerKey="them_1"
									/> 
								</td -->
								<!-- Achintya End - 18102012; for EDI  -->	
									
							</tr>
							<!-- R6 End -->						
						</table>
		
		<table width="100%">
		<tr>
		 	<td align="right">	 		
				<g:MultiEntryButton task="onOkClickForEndorseHireDetailOnEditPage" buttonId="equipment.transaction.equipmentHireEndorsement.detailtab.ok" buttonLabel="OK" gridID="equipmentHireEndorsement_grid_id" />
		
			</td>
	 	</tr>	 
		</table>
		<!-- Achintya Start - 26102012; as instructed by Subhajit Da (Subhajit Saha). -->
		<%--
		<g:Grid tableLabel="Endorsement - Equipment Hire List"
	    fieldNames="eq_hire_assm_id,vcn,vessel_name,vessel_no,ass_amount,act_amount,refund_amt"
        columnNames="Hire Assessment Id,VCN,Vessel Name,Vessel Number,Assessment Amount,Actual Amount,Refund Amount"
		columnLengths="10,20,20,20,20,10"
		hyperLinkdField="eq_hire_assm_id" primaryKeys="endorse_no,eq_hire_assm_id"
		actionName="EquipmentHireEndorsementAction.action" task="onGridClickForEndorseHireOnEditPage" 
		gridID="equipmentHireEndorsement_grid_id"
        tableHeightInPx="160" 
        
        deleteLink="EquipmentHireEndorsementAction.action"
		deleteLinkTask="onGridDeleteClickForHireEndorsement"
		deleteLinkToolTip="Click to Delete this Endorsement - Equipment Hire"
		deleteLinkConfirmationMsg="Sure To Delete Parmanently?"
		/>
		--%>
		<g:Grid tableLabel="Endorsement - Equipment Hire List"
				fieldNames="cfs_no,eq_hire_assm_id,vcn,vessel_name,vessel_no,ass_amount,act_amount"
			    columnNames="CFS No,Hire Assessment Id,VCN,Vessel Name,Vessel Number,Assessment Amount,Actual Amount"
				columnLengths="12,12,10,10,10,10,10"
				hyperLinkdField="cfs_no" primaryKeys="endorse_no,eq_hire_assm_id"
				actionName="EquipmentHireEndorsementAction.action" task="onGridClickForEndorseHireOnEditPage" 
				gridID="equipmentHireEndorsement_grid_id"
		        tableHeightInPx="160" 
					        
		        deleteLink="EquipmentHireEndorsementAction.action"
				deleteLinkTask="onGridDeleteClickForHireEndorsement"
				deleteLinkToolTip="Click to Delete this Endorsement - Equipment Hire"
				deleteLinkConfirmationMsg="Sure To Delete Parmanently?"
		/>	
		<!-- Achintya End - 26102012 -->
		</div>
		<!-- ***  Equipment Tab Ends Here *** -->
		</div></div>
		<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="equipment.transaction.equipmentHireEndorsement.edit.save" buttonLabel="Save"/></td>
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
	afterLookup();
//	function afterLookup(lookupID){
	function afterLookup(){	
		//if(lookupID == 'lookup_HireAssm_Id')
		//{
			var refund_amnt = document.forms[0].elements['endorseHireDetailEBean.refund_amt'].value;				
			if(refund_amnt < 0){
				document.forms[0].elements['temp1'].value = 'A';
			//	document.forms[0].elements['bean.ref_refund_tot_amt'].value = document.forms[0].elements['bean.ref_refund_tot_amt'].value * -1;
			}
			else if(refund_amnt >= 0){
				document.forms[0].elements['temp1'].value = 'R';
			}
			magicDiv("temp1",false,"Z","refundAddtnlType_div");
		//}
		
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
    
//Added for GST Implementation 	
stGstToggle();
    
    function stGstToggle()
    {
        var endDt = document.forms[0].elements['bean.endorse_date_s'].value;
        var endDate = endDt.split('-');
        var yr = endDate[2].split(' ');
        yr[0]='20'+yr[0];
        endDt = new Date();
        endDt.setFullYear(yr[0],endDate[1]-1,endDate[0]);
        var to_date ='30-06-2017';
        var toDate = to_date.split('-');
        to_date = new Date();
        to_date.setFullYear(toDate[2],toDate[1]-1,toDate[0]);
        if (endDt > to_date ) 
        {
        	document.getElementById('gst').style.display="inline-block";
        	document.getElementById('st').style.display="none";
        	document.getElementById('gstAct').style.display="inline-block";
        	document.getElementById('stAct').style.display="none";
        	document.getElementById('assGST').style.display="inline-block";
        	document.getElementById('assST').style.display="none";
        	document.getElementById('actGST').style.display="inline-block";
        	document.getElementById('actST').style.display="none";
        }
        else
        	{
        	document.getElementById('gst').style.display="none";
        	document.getElementById('st').style.display="inline-block";
        	document.getElementById('gstAct').style.display="none";
        	document.getElementById('stAct').style.display="inline-block";
        	document.getElementById('assGST').style.display="none";
        	document.getElementById('assST').style.display="inline-block";
        	document.getElementById('actGST').style.display="none";
        	document.getElementById('actST').style.display="inline-block";
        	}
	}    
</script>
</html>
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
		<s:form action="AdvanceLevyChargeAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="addSave" />
			<s:hidden name="pk" value="" />		
			<s:hidden name="lpk" value="" />
			
	<!-- -->
			
			<div align="center" ><div align="left" style="width:99%;overflow: auto;" id="tabberidx" class="tabber" >
			
			<!-- Header starts -->
			<div class="tabbertab" style="height:360px;">
			<H2>Header</H2>
			<table>
				<!-- R1 Start -->	
				<tr>
					<td><g:Fieldlabel text="Transaction Date" isRequired="true" /></td>
					<td width="35%">
						<s:fielderror fieldName="bean.tran_dt_s" /> 
						<s:textfield name="bean.tran_dt_s" size="11" readonly="true" cssClass="readOnlyTextBox" /> 
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.tran_dt_s',false,'dd-mm-yyyy')">						
					</td>
					
					<td><g:Fieldlabel text="Vessel Registration No." isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.vcn" /> 
						<s:textfield name="bean.vesselNo" size="25" readonly="true" cssClass="readOnlyTextBox" /> 
						<s:hidden name="bean.vcn" />
						<s:hidden name="bean.ia_ea_no" />
						
						<g:Lookup 
							lookupID="lookup_vcn"
							fieldNames="vessel_no,vessel_name,cargo_cd_desc,agent_nm,ia_ea_no,qty_of_cargo,calinv_vcn,party_cd,cargo_cd"
							columnNames="Vessel No,Vessel Name,Cargo,Shipping Agent,IA EA NO, Quantity"
							textFieldNames="bean.vesselNo,bean.vesselName,bean.cargoDesc,bean.shippingAgentName,bean.ia_ea_no,bean.qty_of_cargo,bean.vcn,bean.shipping_agent,bean.cargo_cd,bean.netureOfCargo,bean.neture_of_cargo,bean.amt"
							actionName="AdvanceLevyChargeAction.action" task="lookupVCN" 
							lookupTitle="VCN"
							height="250"
							width="850"											     
						/>	
						
					</td>
				</tr>						
				<!-- R1 End -->
				
				<!-- R2 Start -->
				<tr>
					<td><g:Fieldlabel text="Vessel Name" /></td>
					<td>
						<s:fielderror fieldName="bean.vesselName" /> 
						<s:textfield name="bean.vesselName" size="35" readonly="true" cssClass="readOnlyTextBox" />
					</td>
					
					<td><g:Fieldlabel text="Cargo" /></td>
					<td>
						<s:fielderror fieldName="bean.cargo_cd" /> 
						<s:hidden name="bean.cargo_cd" />
						<s:hidden name="tempCargoCd" />
						<s:textfield name="bean.cargoDesc" size="35" readonly="true" cssClass="readOnlyTextBox" />
					</td>
				</tr>
				<!-- R2 End -->
				
				<!-- R3 Start -->
				<tr>
					<td><g:Fieldlabel text="Shipping Agent" /></td>
					<td>
						<s:fielderror fieldName="bean.shipping_agent" /> 
						<s:hidden name="bean.shipping_agent" />
						<s:textfield name="bean.shippingAgentName" size="35" readonly="true" cssClass="readOnlyTextBox" />						
					</td>
					
					<td><g:Fieldlabel text="Nature of Cargo" /></td>
					<td>
						<s:fielderror fieldName="bean.neture_of_cargo" /> 
						<s:hidden name="bean.neture_of_cargo" />
						<s:hidden name="tempNetureOfCargo" />
						<s:textfield name="bean.netureOfCargo" size="25" readonly="true" cssClass="readOnlyTextBox" />
						
						<g:Lookup 
							lookupID="lookup_natureOfCargo"
							fieldNames="operation_desc,operation_cd"
							columnNames="Nature of Cargo"
							textFieldNames="bean.netureOfCargo,bean.neture_of_cargo,bean.amt"
							actionName="AdvanceLevyChargeAction.action" task="lookupNatureOfCargo" 
							lookupTitle="Nature Of Cargo"
							
							paramFieldNames="Vessel Registration No."
							paramLists="bean.cargo_cd"
							
							height="200"
							width="300"											     
						/>							
					</td>
				</tr>
				<!-- R3 End -->
				
				<!-- R4 Start -->
				
				<tr>						
					<td><g:Fieldlabel text="Stevedore Agent" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.stevedore_agent" /> 
						<s:hidden name="bean.stevedore_agent" />
						<s:textfield name="bean.stevedoreAgentName" size="35" readonly="true" cssClass="readOnlyTextBox" />
						<s:textfield name="bean.agent_category" size="5"  readonly="true" cssClass="readOnlyTextBox"/>
						<!-- 
						<g:Lookup 
							lookupID="lookup_stevedoreAgent"
							fieldNames="agent_nm,party_cd,agent_category,message_field"
							columnNames="Agent,Party Code,Agent Category"
							textFieldNames="bean.stevedoreAgentName,bean.stevedore_agent,bean.agent_category"
							actionName="AdvanceLevyChargeAction.action" task="lookupStevedoreAgent" 
							lookupTitle="Agent"
							height="300"
							width="650"											     
						/> -->							
					</td>
					
					<td><g:Fieldlabel text="Operation Type" /></td>
					<td>
						<s:fielderror fieldName="bean.sp_operation" /> 
						<s:select name="bean.sp_operation" label="Special Operation"
							list="spOperationDesc" listKey="key" listValue="value" headerKey="N"		
							onchange="spOperationChanged()"					
						/>						
					</td>
					
					
				</tr>
				<!-- R4 End -->
								
				<!-- R5 Start -->
				<tr>
					<td>
						<div id='magicDiv_opertaionArea_div_N1' style='display:none'>
							<g:Fieldlabel text="Type Of Royalty Charge" />
						</div>
						<div id='magicDiv_opertaionArea_div_Y1' style='display:none'>
							<g:Fieldlabel text="Operation Area" isRequired="true" />
						</div>
					</td>
					<td>
						<div id='magicDiv_opertaionArea_div_N2' style='display:none'>
							<s:fielderror fieldName="bean.type_of_operation" /> 
							<s:select name="bean.type_of_operation" label="Type Of Indent"
								list="typeOfOperationDesc" listKey="key" listValue="value" headerKey="N"
								onchange="clearLevyAmount()"							
							/>
						</div>
						
						<div id='magicDiv_opertaionArea_div_Y2' style='display:none'>
							<s:fielderror fieldName="bean.op_area_code" /> 
							<s:hidden name="bean.op_area_code" />
							<s:textfield name="bean.opAreaCodeDesc" size="35" readonly="true" cssClass="readOnlyTextBox" />
						
							<g:Lookup 
								lookupID="lookup_opAreaCode"
								fieldNames="activity_zone_desc,activity_zone_flag"
								columnNames="Operation Area"
								textFieldNames="bean.opAreaCodeDesc,bean.op_area_code"
								actionName="AdvanceLevyChargeAction.action" task="lookupOpAreaCode" 
								lookupTitle="Operation Area"
								height="200"
								width="300"											     
							/>
						</div>
					</td>
				
					<td><g:Fieldlabel text="Quantity of Cargo to be handled (MT)" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.qty_of_cargo" /> 
						<s:textfield name="bean.qty_of_cargo" size="14" maxlength="13" onkeyup="clearLevyAmount()" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<!-- R5 End -->
				
				<tr>
					<td><g:Fieldlabel text="Royalty Amount (INR)" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.amt" /> 
						<s:textfield name="bean.amt" size="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />		 				
		 				</td>
		 				
		 		</tr>
		 		<tr>
					<td nowrap="nowrap" ><g:Fieldlabel text="Payment Mode" /></td>
					<td>
						<s:fielderror fieldName="bean.payment_mode" /> 
						<s:select name="bean.payment_mode" label="Payment Mode"
						list="paymentModeDesc" listKey="key" listValue="value" headerKey="them_1" disabled="true"
						/> 
					</td>
				</tr>		 				
				</table>
			
			<table width="100%">
				<tr>
					<td align="right">
					<g:MultiEntryButton task="processFromAddPage" 
		 					buttonId="chlp.transaction.advanceLevyCharge.add.save" 
		 					buttonLabel="Process" 
		 					gridID="process_grid"
		 				/>				
					</td>
				</tr>
			</table>

				
				</div>
				<!-- Header ends -->
				
				<!-- Detail Added By Nivedita -->
				<div class="tabbertab" id="detailTab" style="height:360px;overflow: auto;"  >
				<H2>Advance Royalty Charge Detail</H2>
				<%-- Following Code is blocked by Achintya on 19-OCT-2012; as instructed by Dipan Da.
				<table>
				
				<tr>
					<td><g:Fieldlabel text="Levy Amount(INR)" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="detailBean.levyAmt" /> 
						<s:textfield name="detailBean.levyAmt" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td>
						<s:fielderror fieldName="detailBean.levyAmtRate" /> 
						<s:textfield name="detailBean.levyAmtRate" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<tr>
					<td><g:Fieldlabel text="P.F. Levy Amount(INR)" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="detailBean.pfLevyAmt" /> 
						<s:textfield name="detailBean.pfLevyAmt" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td>
						<s:fielderror fieldName="detailBean.pfLevyAmtRate" /> 
						<s:textfield name="detailBean.pfLevyAmtRate" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				<tr>
					<td><g:Fieldlabel text="T.R. Levy Amount(INR)" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="detailBean.trLevyAmt" /> 
						<s:textfield name="detailBean.trLevyAmt" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td>
						<s:fielderror fieldName="detailBean.trLevyAmtRate" /> 
						<s:textfield name="detailBean.trLevyAmtRate" size="20" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
				</tr>
				
				</table>
				
				<table width="100%">
				<tr>
					<td align="right">
		 				
		 				<g:MultiEntryButton task="okClickAddDetail" 
		 								    buttonId="portOperation.application.importExportApplication.tab2.ok" 
		 								    buttonLabel="OK" 
		 								    gridID="DETAIL_GRID"/>
					</td>
				</tr>
			</table>
			
			--%>
			<%-- Following code is blocked by Achintya on 19102012, and re-write the modified code below
			
			<g:Grid tableLabel="Advance Levy Charge Detail"
					fieldNames="tran_no,rate,qty_of_cargo,amt"
					columnNames="Transaction Number,Rate,Quantity Of Cargo,Amount"
					columnLengths="20,20,20,20"
					hyperLinkdField="" 
					primaryKeys="tran_no,gl_code,type"
					actionName="AdvanceLevyChargeAction.action" 
					task="onGridClickDetail" 
					tableHeightInPx="270"
					gridID="DETAIL_GRID"
			/>
		    --%>
			<g:Grid tableLabel="Advance Royalty Charge Detail"
					fieldNames="assesmentType,rate,qty_of_cargo,amt"
					columnNames="Royalty Type,Rate(PMT),Quantity Of Cargo(MT),Amount(INR)"
					columnLengths="20,20,20,20"
					hyperLinkdField="" 
					primaryKeys="tran_no,gl_code,type"
					actionName="AdvanceLevyChargeAction.action" 
					task="onGridClickDetail" 
					tableHeightInPx="270"
					gridID="DETAIL_GRID"
			/>
			</div>
			</div></div>
		<!-- Detail Added By Nivedita -->
		
				<table width="100%">
				<tr>
					<td colspan="6" align="right">
						<g:SubmitButton buttonId="chlp.transaction.advanceLevyCharge.add.save" buttonLabel="Save" />
					</td>
				</tr>
			</table>
		</s:form>
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Advance Royalty Charge Show" 
				                 task="show" />	          
				</td>
			</tr>
		</table>		
		
<!--  		<g:Grid tableLabel="Advance Royalty Charge added by this user after his/her last login"
		    fieldNames="tran_dt_s,cargoDesc,qty_of_cargo,amt"
			columnNames="Date of Transaction,Cargo,Quantity of Cargo to be handled (MT),Levy Amount (INR)"
			columnLengths="20,20,20,20"
			hyperLinkdField="tran_dt_s" primaryKeys="tran_no"
			actionName="AdvanceLevyChargeAction.action" task="edit" 
			
			tableHeightInPx="180" 
		/>-->
		<g:PopupMessage height="100" width="40" top="70" left="140"/> 
		<jsp:include page="/jsp/common/footer.jsp"  />
	</body>
	<script>
		magicDiv("bean.sp_operation",false,"Z","opertaionArea_div");	
		
		function afterLookup(lookupID)
		{  
			if(lookupID == 'lookup_opAreaCode')
			{
				clearLevyAmount();
			}
		} 
		
		function spOperationChanged()
		{			
			clearLevyAmount();
			magicDiv("bean.sp_operation",false,"Z","opertaionArea_div");			
		}
		
		function clearLevyAmount()
		{
			document.forms[0].elements['bean.amt'].value = '';
		}
		
		function onClickChkLevySOR()
		{	
			var spOprn = document.forms[0].elements['bean.sp_operation'].value;
			var natureOfCargo = document.forms[0].elements['bean.neture_of_cargo'].value;
			
			/* Logic Block Start ::
			   Parameter Passing Logic for calling the Levy SOR View:
			   No. of Parameters passing : (3+1) = 4
			   Effective no. of Parametrs: 3
				
				i) Pass "Operation Type" Field value (i.e., op_flag).
				
				ii) iff Operation Type is "Special Operation" (i.e., 'Y') then,
					a) Pass op_area_code as a parameter, and
					b) pass 'NA' in place of neture_of_cargo for calling the Levy SOR View
				iii) Else
					a) Pass cargo_code as a parameter instead of op_area_code.
					b) 
						b.i) iff neture_of_cargo is null or empty then
							Pass 'NA' in place of neture_of_cargo for calling the Levy SOR View
						b.ii) Else 
							Pass neture_of_cargo as it is for calling the Levy SOR View
					  
			*/
			
			if(spOprn == 'Y')
			{
				var opAreaCd = document.forms[0].elements['bean.op_area_code'].value;
				document.forms[0].elements['tempCargoCd'].value = opAreaCd;
				document.forms[0].elements['tempNetureOfCargo'].value = 'NA';
				
			}
			else
			{
				var cargoCd = document.forms[0].elements['bean.cargo_cd'].value;
				document.forms[0].elements['tempCargoCd'].value = cargoCd;
				
				if(natureOfCargo == '')
				{
					document.forms[0].elements['tempNetureOfCargo'].value = 'NA';	
				}
				else
				{
					document.forms[0].elements['tempNetureOfCargo'].value = natureOfCargo;
				}
				
			}
			
			showLookup('Stevedore Levy,Stevedore P.F,Stevedore T.R,Shore Levy,Shore P.F,Shore T.R',
					'rate_amt_shr,time_rate_shr,pension_amt_shr,rate_amt_stv,time_rate_stv,pension_amt_stv',
					'a',
					'AdvanceLevyChargeAction.action',
					'lookupCheckLevySOR',
					'tempCargoCd,tempNetureOfCargo,bean.sp_operation,bean.amt,bean.type_of_operation',
					'Vessel Registration No.,Nature of Cargo,Operation Type,Levy Amount (INR),Type Of Levy Charge',
					'Levy SOR',
					'312','90',
					'lookup_checkLevySOR',
					'default','','');
			
			/* Logic Block End :: */
		}
	</script>
</html>
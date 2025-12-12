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
		<s:form action="ConsolidatePostingToFinanceAction"  method="POST">
		
			<s:hidden name="task" value="editSave" />
			<s:hidden name="pk" value="" />		
			<s:hidden name="lpk" value="" />
			
			<div align="center" >
				<div align="left" style="width:99%" id="tabberidx" class="tabber">
				
					<!-- *** Header Tab Starts Here *** -->
					<div class="tabbertab" style="height:320px;overflow:auto">
						<H2>Header</H2>
						<table>		
							<!-- Hidden Field - Start -->
							<s:hidden name="bean.type_of_transaction" />
							<s:hidden name="bean.zone_id" />
							<s:hidden name="bean.bill_no" />				
							<!-- Hidden Field - End -->
							
							<!-- R'1 Start -->
							<tr>
								<td nowrap="nowrap"><g:Fieldlabel text="Reference No." /></td>
								<td width="200px">				
									<s:fielderror fieldName="bean.reference_no" />
									<s:textfield name="bean.reference_no" size="20" readonly="true" cssClass="readOnlyTextBox" />
								</td>
								
								<td nowrap="nowrap"><g:Fieldlabel text="Reference Date" /></td>
								<td width="280px">				
									<s:fielderror fieldName="bean.reference_dt_s" />
									<s:textfield name="bean.reference_dt_s" size="11" readonly="true" cssClass="readOnlyTextBox" />
								</td>
								
								<td nowrap="nowrap"><g:Fieldlabel text="Amount" /></td>
								<td>				
									<s:fielderror fieldName="bean.reference_amt" />
									<s:textfield name="bean.reference_amt" size="16" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
								</td>
							</tr>
							<!-- R'1 End -->
							
							<!-- R'2 Start -->
							<tr>
								<td nowrap="nowrap"><g:Fieldlabel text="Service Tax" /></td>
								<td>				
									<s:fielderror fieldName="bean.reference_st" />
									<s:textfield name="bean.reference_st" size="14" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
								</td>
								
								<td nowrap="nowrap"><g:Fieldlabel text="Educational Cess" /></td>
								<td>				
									<s:fielderror fieldName="bean.reference_edu_cess" />
									<s:textfield name="bean.reference_edu_cess" size="12" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
								</td>
								
								<td nowrap="nowrap"><g:Fieldlabel text="Higher Educational Cess" /></td>
								<td>				
									<s:fielderror fieldName="bean.reference_h_edu_cess" />
									<s:textfield name="bean.reference_h_edu_cess" size="12" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
								</td>
							</tr>
							<!-- R'2 End -->
							
							<!-- R'3 Start -->
							<tr>
								<td nowrap="nowrap"><g:Fieldlabel text="TDS" /></td>
								<td>				
									<s:fielderror fieldName="bean.reference_tds" />
									<s:textfield name="bean.reference_tds" size="14" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
								</td>
								
								<td nowrap="nowrap"><g:Fieldlabel text="Total Amount" /></td>
								<td>				
									<s:fielderror fieldName="bean.reference_tot_amt" />
									<s:textfield name="bean.reference_tot_amt" size="16" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
								</td>
							</tr>
							<!-- R'3 End -->							
							
						    <!-- ************************* From here Page orientation is same as Add Page ******************************** -->
						    
							<!-- R1 Start -->
							<tr>
								<td nowrap="nowrap"><g:Fieldlabel text="DD/Cash/Cheque" /></td>
								<td width="200px">				
									<s:select name="bean.reference_dd_cash_chq_flg" label="DD/Cash/Cheque"
										list="referenceDDCashChqFlgDesc" listKey="key" listValue="value" headerKey="C"
										onchange="referenceDDCashChqFlgChanged()"
									/>
								</td>
								
								<td nowrap="nowrap">
									<div id='magicDiv_ddCashChq_div_Q1_magicDiv_ddCashChq_div_D1' style='display:none'>
										<g:Fieldlabel text="Instrument No" isRequired="true" />
									</div>
								</td>
								<td width="280px">				
									<div id='magicDiv_ddCashChq_div_Q2_magicDiv_ddCashChq_div_D2' style='display:none'>
										<s:fielderror fieldName="bean.reference_inst_no" />										
										<s:textfield name="bean.reference_inst_no" size="20" maxlength="20" />
									</div>
								</td>
								
								<td nowrap="nowrap">
									<div id='magicDiv_ddCashChq_div_Q3_magicDiv_ddCashChq_div_D3' style='display:none'>
										<g:Fieldlabel text="Instrument Date" isRequired="true" />
									</div>
								</td>
								<td nowrap="nowrap">				
									<div id='magicDiv_ddCashChq_div_Q4_magicDiv_ddCashChq_div_D4' style='display:none'>	
										<s:fielderror fieldName="bean.reference_inst_date_s" />										
										<s:textfield name="bean.reference_inst_date_s" size="11" readonly="true" cssClass="readOnlyTextBox" />
										<input type=button class=calB onclick="g_Calendar.show(event,'bean.reference_inst_date_s',false,'dd-mm-yyyy')">
									</div>
								</td>
							</tr>
							<!-- R1 End -->
							
							<!-- R2 Start -->
							<tr>
								<td nowrap="nowrap"><g:Fieldlabel text="Application Category" /></td>
								<td>					
									<% if(controller.util.ControllerUtil.multiEntryIsGridEntryFound(request,new String[]{"detail_grid_id"}))
									   { // This block executes only when data is available on Detail Tab		
									%>
										<s:select name="bean.appl_category" label="Application Category"
											list="applCategoryDesc" listKey="key" listValue="value" headerKey="P"
											onchange="applCategoryChanged()" disabled="true"
										/>
										<s:hidden name="bean.appl_category" />
									<%
									   }
									   else
									   {
									%>	    
										<s:select name="bean.appl_category" label="Application Category"
											list="applCategoryDesc" listKey="key" listValue="value" headerKey="P"
											onchange="applCategoryChanged()"
										/>
									<%
									   }// End of if-else block.
									%>
								</td>
																
								<td nowrap="nowrap"><g:Fieldlabel text="Bill To Party" /></td>
								<td nowrap="nowrap">					
									<s:fielderror fieldName="bean.bill_to_party_id" />	
									<s:hidden name="bean.bill_to_party_id" />									
									<s:textfield name="bean.bill_to_party_desc" size="30" maxlength="100" onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" readonly="true" cssClass="readOnlyTextBox" />
									
									<g:Lookup 
										lookupID="lookup_billToParty"
										fieldNames="agent_nm,party_cd"
										columnNames="Bill To Party"
										textFieldNames="bean.bill_to_party_desc,bean.bill_to_party_id"
										actionName="ConsolidatePostingToFinanceAction.action" task="lookupBillToParty" 
										lookupTitle="Bill To Party"
										height="200"
										width="270"											     
									/>		
								</td>
								
								<td nowrap="nowrap"><g:Fieldlabel text="Status" /></td>
								<td>				
									<s:select name="bean.status_flag" label="Status"
										list="statusFlagDesc" listKey="key" listValue="value" headerKey="D"
									/>
								</td>
							</tr>
							<!-- R2 End -->
						</table>
					</div>
					<!-- *** Header Tab Ends Here *** -->
					
					<!-- *** Detail Tab Starts Here *** -->
					<div class="tabbertab" style="height:320px;overflow:auto">
						<H2>Detail</H2>
						<table>		
							<!-- Hidden (PK) Field Start -->
							<s:hidden name="selectedDtlEBean.reference_no" />
							<s:hidden name="selectedDtlEBean.reference_dtl_serial" />
							<!-- Hidden (PK) Field End -->
							<!-- D1R1 Start -->
							<tr>
								<td nowrap="nowrap"><g:Fieldlabel text="Application Category" isRequired="true" /></td>
								<td nowrap="nowrap" width="250px">	
									<s:fielderror fieldName="selectedDtlEBean.appl_type" />
									<s:hidden name="selectedDtlEBean.appl_type" />
									<s:textfield name="selectedDtlEBean.applTypeDesc" size="20" readonly="true" cssClass="readOnlyTextBox" />
											
									<g:Lookup 
										lookupID="lookup_appType"
										fieldNames="applTypeDesc,document_category,appl_document_no,applicant_name,fee_amt,st_amt,edu_cess,h_edu_cess,tds_amt,total_amount,appl_card_no,appl_type"
										columnNames="Application Category,Document Category,Application Document No,Applicant Name,Fee Amt,ST Amt,Edu Cess,Higher Edu Cess,TDS,Total Amt,Application Card No"
										textFieldNames="selectedDtlEBean.applTypeDesc,selectedDtlEBean.document_category,selectedDtlEBean.appl_document_no,selectedDtlEBean.applicant_name,selectedDtlEBean.fee_amt,selectedDtlEBean.st_amt,selectedDtlEBean.edu_cess,selectedDtlEBean.h_edu_cess,selectedDtlEBean.tds_amt,selectedDtlEBean.tot_assess_amt,selectedDtlEBean.appl_card_no,selectedDtlEBean.appl_type"
										actionName="ConsolidatePostingToFinanceAction.action" task="lookupApplicationType" 
										lookupTitle="Application Category"
										height="200"
										width="850"			
										
										paramFieldNames="Application Category"
										paramLists="bean.appl_category"								     
									/>		
								</td>
								
								<td nowrap="nowrap"><g:Fieldlabel text="Document Category" /></td>
								<td width="200px">	
									<s:fielderror fieldName="selectedDtlEBean.document_category" />
									<s:textfield name="selectedDtlEBean.document_category" size="12" readonly="true" cssClass="readOnlyTextBox" />
								</td>
								
								<td nowrap="nowrap"><g:Fieldlabel text="Application Document No" /></td>
								<td>	
									<s:fielderror fieldName="selectedDtlEBean.appl_document_no" />
									<s:textfield name="selectedDtlEBean.appl_document_no" size="11" readonly="true" cssClass="readOnlyTextBox" />
								</td>
							</tr>
							<!-- D1R1 End -->
							
							<!-- D1R2 Start -->
							<tr>
								<td nowrap="nowrap"><g:Fieldlabel text="Applicant Name" /></td>
								<td nowrap="nowrap">	
									<s:fielderror fieldName="selectedDtlEBean.applicant_name" />
									<s:textfield name="selectedDtlEBean.applicant_name" size="30" onMouseover="showTextToolTip(this.value, 50)" onMouseout="hideTextToolTip()" readonly="true" cssClass="readOnlyTextBox" />									
								</td>
								
								<td nowrap="nowrap"><g:Fieldlabel text="Fee Amt" /></td>
								<td>	
									<s:fielderror fieldName="selectedDtlEBean.fee_amt" />
									<s:textfield name="selectedDtlEBean.fee_amt" size="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
								</td>
								
								<td nowrap="nowrap"><g:Fieldlabel text="Service Tax" /></td>
								<td>	
									<s:fielderror fieldName="selectedDtlEBean.st_amt" />
									<s:textfield name="selectedDtlEBean.st_amt" size="13" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
								</td>
							</tr>
							<!-- D1R2 End -->
							
							<!-- D1R3 Start -->
							<tr>
								<td nowrap="nowrap"><g:Fieldlabel text="Educational Cess" /></td>
								<td nowrap="nowrap">	
									<s:fielderror fieldName="selectedDtlEBean.edu_cess" />
									<s:textfield name="selectedDtlEBean.edu_cess" size="11"  readonly="true" cssClass="rightToLeftReadOnlyTextBox" />									
								</td>
								
								<td nowrap="nowrap"><g:Fieldlabel text="Higher Educational Cess" /></td>
								<td>	
									<s:fielderror fieldName="selectedDtlEBean.h_edu_cess" />
									<s:textfield name="selectedDtlEBean.h_edu_cess" size="11" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
								</td>
								
								<td nowrap="nowrap"><g:Fieldlabel text="TDS" /></td>
								<td>	
									<s:fielderror fieldName="selectedDtlEBean.tds_amt" />
									<s:textfield name="selectedDtlEBean.tds_amt" size="13" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
								</td>
							</tr>
							<!-- D1R3 End -->
																					
							<!-- D1R4 Start -->
							<tr>
								<td nowrap="nowrap"><g:Fieldlabel text="Total Amount" /></td>
								<td nowrap="nowrap">	
									<s:fielderror fieldName="selectedDtlEBean.tot_assess_amt" />
									<s:textfield name="selectedDtlEBean.tot_assess_amt" size="15" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />									
								</td>
							
								<td nowrap="nowrap"><g:Fieldlabel text="Application Card No" /></td>
								<td nowrap="nowrap">	
									<s:fielderror fieldName="selectedDtlEBean.appl_card_no" />
									<s:textfield name="selectedDtlEBean.appl_card_no" size="23" readonly="true" cssClass="readOnlyTextBox" />									
								</td>
							</tr>
							<!-- D1R4 End -->
						</table>
						
						<table width="100%">
							<tr>
							 	<td align="right">
							 		<g:MultiEntryButton task="onOkClickForDtlOnEditPage" buttonId="portOperation.transaction.consolidatePostingToFinance.edit.detail.ok" buttonLabel="OK" gridID="detail_grid_id" />
								</td>
						 	</tr>	 
						</table>
						
						<g:Grid tableLabel="Detail List"
						    fieldNames="appl_document_no,document_category,applTypeDesc,applicant_name,tot_assess_amt"
							columnNames="Application Document No,Document Category,Application Category,Applicant Name,Total Amount"
							columnLengths="20,20,20,20,20"
							hyperLinkdField="appl_document_no" primaryKeys="reference_no,reference_dtl_serial"
							actionName="ConsolidatePostingToFinanceAction.action" task="onGridClickForDtlOnEditPage" 
							gridID="detail_grid_id"
					        tableHeightInPx="190"
					        
							deleteLink="ConsolidatePostingToFinanceAction.action"
							deleteLinkTask="onGridDeleteClickDetailOnEditPage"
							deleteLinkToolTip="Click to Delete this Detail"
							deleteLinkConfirmationMsg="Are you sure to delete?"
						/>	
					</div>
					<!-- *** Detail Tab Ends Here *** -->
				</div>				
			</div>
			
			<table width=100% >
				<tr>
					<td align=right><g:SubmitButton buttonId="portOperation.transaction.consolidatePostingToFinance.edit.save" buttonLabel="Save"/></td>
				</tr>		
				<tr>
					<td align="right">			     
						<g:QuickLink text="Back to Consolidate Posting To Finance Show" 
				                 task="show" />	          
					</td>
				</tr>
			</table>			
			<g:PopupMessage height="100" width="40" top="70" left="140"/>
		</s:form>
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>
	<script>
		magicDiv("bean.reference_dd_cash_chq_flg",false,"Z","ddCashChq_div");	
		
		function referenceDDCashChqFlgChanged()
		{			
			magicDiv("bean.reference_dd_cash_chq_flg",false,"Z","ddCashChq_div");	
		}
		
		function applCategoryChanged()
		{	
			/* Clear the Detail Fields */
			document.forms[0].elements['selectedDtlEBean.applTypeDesc'].value = '';
			document.forms[0].elements['selectedDtlEBean.document_category'].value = '';
			document.forms[0].elements['selectedDtlEBean.appl_document_no'].value = '';
			document.forms[0].elements['selectedDtlEBean.applicant_name'].value = '';
			document.forms[0].elements['selectedDtlEBean.fee_amt'].value = '';			
			document.forms[0].elements['selectedDtlEBean.st_amt'].value = '';
			document.forms[0].elements['selectedDtlEBean.edu_cess'].value = '';
			document.forms[0].elements['selectedDtlEBean.h_edu_cess'].value = '';
			document.forms[0].elements['selectedDtlEBean.tot_assess_amt'].value = '';			
			document.forms[0].elements['selectedDtlEBean.appl_type'].value = '';			
			document.forms[0].elements['selectedDtlEBean.appl_card_no'].value = '';
		}	
	</script>
			
</html>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="AgentRegistrationAction" enctype="multipart/form-data" method="POST">
		
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />	
		<s:hidden name="lpk" value="" />
		<div align="center" >
			<div align="left" style="width:99%" id="tabberidx" class="tabber">
		
		<div class="tabbertab" style="height:300px;overflow:auto">
		<H2>Header</H2>
		<table>
		<s:hidden name="bean.party_cd" />	
		
			<tr>
				<td><g:Fieldlabel text="Agent Name" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.agent_nm" /> 
					<s:textfield name="bean.agent_nm" size="35" maxlength="150"/> 
				</td>
				
				
				
				
	
				
		
			
				<td><g:Fieldlabel text="Existing Agent Code"  /></td>
				<td>
					<s:fielderror fieldName="bean.man_agent_code" />
					<s:textfield name="bean.man_agent_code" size="35" maxlength="150"/>					 
				</td>
				
	</tr>
			<tr>
				<%-- <td><g:Fieldlabel text="Existing Party Code"  /></td>
				<td>
					<s:fielderror fieldName="bean.man_party_code" />
					<s:textfield name="bean.man_party_code" size="35" maxlength="150"/>					 
				</td> --%>
				
				
		
			
				<td><g:Fieldlabel text="SAP Party Code" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.sap_party_code" /> 
					<s:textfield name="bean.sap_party_code" size="35" maxlength="150"/> 
				</td>
	</tr>
			<tr>
				<td><g:Fieldlabel text="Street No"  /></td>
				<td>
					<s:fielderror fieldName="bean.street_no" />
					<s:textfield name="bean.street_no" size="35" maxlength="150"/>					 
				</td>
			
				
		
				<td><g:Fieldlabel text="Place" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.place" /> 
					<s:textfield name="bean.place" size="35" maxlength="150"/> 
				</td>
	</tr>
			<tr>
							<td><g:Fieldlabel text="City"  /></td>
				<td>
					<s:fielderror fieldName="bean.city" />
					<s:textfield name="bean.city" size="35" maxlength="150"/>					 
				</td>
			
				
		
				<td><g:Fieldlabel text="District" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.district" /> 
					<s:textfield name="bean.district" size="35" maxlength="150"/> 
				</td>
	</tr>
			<tr>
				<td><g:Fieldlabel text="Postal Code"  /></td>
				<td>
					<s:fielderror fieldName="bean.postal_code" />
					<s:textfield name="bean.postal_code" size="35" maxlength="150"/>					 
				</td>
			
				
			
				<td><g:Fieldlabel text="Country Code" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.country_cd" /> 
					<s:textfield name="bean.country_cd" size="35" maxlength="150"/> 
				</td>
</tr>
			<tr>
				<td><g:Fieldlabel text="Telephone 1"  /></td>
				<td>
					<s:fielderror fieldName="bean.tel_no1" />
					<s:textfield name="bean.tel_no1" size="35" maxlength="150"/>					 
				</td>
			
				
		
				<td><g:Fieldlabel text="Telephone 2" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.tel_no2" /> 
					<s:textfield name="bean.tel_no2" size="35" maxlength="150"/> 
				</td>
	</tr>
			<tr>
				<td><g:Fieldlabel text="Telephone 3"  /></td>
				<td>
					<s:fielderror fieldName="bean.tel_no3" />
					<s:textfield name="bean.tel_no3" size="35" maxlength="150"/>					 
				</td>
			
				
		
				<td><g:Fieldlabel text="FAX 1" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.fax_no1" /> 
					<s:textfield name="bean.fax_no1" size="35" maxlength="150"/> 
				</td>			
	</tr>
			<tr>
				<td><g:Fieldlabel text="FAX 2"  /></td>
				<td>
					<s:fielderror fieldName="bean.fax_no2" />
					<s:textfield name="bean.fax_no2" size="35" maxlength="150"/>					 
				</td>
			
				
		
				<td><g:Fieldlabel text="Mobile 1" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.mobile1" /> 
					<s:textfield name="bean.mobile1" size="35" maxlength="150"/> 
				</td>
	</tr>
			<tr>
				<td><g:Fieldlabel text="Mobile 2"  /></td>
				<td>
					<s:fielderror fieldName="bean.mobile2" />
					<s:textfield name="bean.mobile2" size="35" maxlength="150"/>					 
				</td>
			
			
			
				<td><g:Fieldlabel text="Mail id" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.mail_id" /> 
					<s:textfield name="bean.mail_id" size="35" maxlength="150"/> 
				</td>
</tr>
			<tr>
				<td><g:Fieldlabel text="Contact Person Name" /></td>
				<td>
					<s:fielderror fieldName="bean.cont_person_nm" />
					<s:textfield name="bean.cont_person_nm"/>					 
				</td>
			
				
		
				<td><g:Fieldlabel text="Company Reg no." /></td>
				<td width="350">
					<s:fielderror fieldName="bean.company_reg_no" /> 
					<s:textfield name="bean.company_reg_no" size="35" maxlength="150"/> 
				</td>
	</tr>
			<tr>
				
				<td><g:Fieldlabel text="PAN no" /></td>
				<td>
					<s:fielderror fieldName="bean.pan_no" />
					<s:textfield name="bean.pan_no"/>					 
				</td>
			
				
		
				<td><g:Fieldlabel text="TAN no" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.tan_no" /> 
					<s:textfield name="bean.tan_no" size="35" maxlength="150"/> 
				</td>
	</tr>
			<tr>
				<td><g:Fieldlabel text="Priority Sequence" /></td>
				<td>
					<s:fielderror fieldName="bean.cmb_srl_no" />
					<s:textfield name="bean.cmb_srl_no"/>					 
				</td>
			
				<td><g:Fieldlabel text="Active" /></td>
				<td>
					<s:fielderror fieldName="bean.del_flag" /> 
					<s:select name="bean.del_flag" label="Active"
						list="statusFlagDesc" listKey="key" listValue="value" headerKey="N"/>								
				</td>
			</tr>
			<tr>
				<td><g:Fieldlabel text="PCS Agent Code" /></td>
				<td>
					<s:fielderror fieldName="bean.pcs_party_cd" />
					<s:textfield name="bean.pcs_party_cd"/>					 
				</td>
				<td><g:Fieldlabel text="Service Tax Registration No" /></td>
				<td>
					<s:fielderror fieldName="bean.service_tax_reg_no" />
					<s:textfield name="bean.service_tax_reg_no"/>					 
				</td>
			</tr>
			</table>
			</div>
				<!-- *** Header Tab Ends Here *** -->
				
				<!-- *** Activity Tab Starts Here *** -->
				<div class="tabbertab" style="height:420px;overflow:auto">
				<H2>Bank Details</H2>
					<table>
					<s:hidden name="agentBankDetailsEBean.agent_bank_code" />
					<s:hidden name="agentBankDetailsEBean.party_cd" />
						<!-- D1R1 Start -->
						<tr>
							<td><g:Fieldlabel text="Agent Bank Name" /></td>
							<td width="350">
								<s:fielderror fieldName="agentBankDetailsEBean.bank_name" /> 
								<s:textfield name="agentBankDetailsEBean.bank_name" size="35" maxlength="150"/> 
							</td>
				
							<td><g:Fieldlabel text="Agent Branch Name" /></td>
							<td>
								<s:fielderror fieldName="agentBankDetailsEBean.branch_name" />
								<s:textfield name="agentBankDetailsEBean.branch_name"/>					 
							</td>
						</tr>
						<!-- D1R1 End -->
						<!-- D1R2 Start -->
						<tr>
											
							
							<td><g:Fieldlabel text="Agent Account type" /></td>
							<td>
								<s:fielderror fieldName="agentBankDetailsEBean.account_type" />
								<s:textfield name="agentBankDetailsEBean.account_type"/>					 
							</td>
							
							<td><g:Fieldlabel text="Agent Account Number" /></td>
							<td>
								<s:fielderror fieldName="agentBankDetailsEBean.account_number" />
								<s:textfield name="agentBankDetailsEBean.account_number"/>					 
							</td>
						</tr>
						<!-- D1R2 End -->
						<!-- D1R3 Start -->
						<tr>
							<td><g:Fieldlabel text="Agent MICR code" /></td>
							<td width="350">
								<s:fielderror fieldName="agentBankDetailsEBean.micr_code" /> 
								<s:textfield name="agentBankDetailsEBean.micr_code" size="35" maxlength="150"/> 
							</td>
				
							<td><g:Fieldlabel text="Priority Sequence" /></td>
							<td>
								<s:fielderror fieldName="agentBankDetailsEBean.cmb_srl_no" />
								<s:textfield name="agentBankDetailsEBean.cmb_srl_no"/>					 
							</td>
						</tr>
						<!-- D1R3 End -->
						<tr>
				<tr>
				<td><g:Fieldlabel text="Agent Category " isRequired="false" /></td>
				<td>
				<s:fielderror fieldName="agentBankDetailsEBean.agent_category" /> 
				<s:textfield name="agentBankDetailsEBean.agent_category_desc"  readonly="true" cssClass="readOnlyTextBox" />
				<s:hidden name="agentBankDetailsEBean.agent_category"/>
				<g:Lookup 
						  lookupID="lookup_country"
				          fieldNames="descript,short_name"
						  columnNames="Agent Category"
					      textFieldNames="agentBankDetailsEBean.agent_category_desc,agentBankDetailsEBean.agent_category"
					      actionName="AgentRegistrationAction.action" task="lookupAgentCategory" 
					      lookupTitle="Agent Category"
					      height="200"
					      width="200"
					      />
				</td>
				<td><g:Fieldlabel text="Service Category License No" /></td>
				<td>
					<s:fielderror fieldName="agentBankDetailsEBean.service_cat_license_no" />
					<s:textfield name="agentBankDetailsEBean.service_cat_license_no"/>					 
				</td>
				</tr>
				<tr>
					<td><g:Fieldlabel text="License Valid From" isRequired="false" /></td>
					<td width="300"><s:fielderror fieldName="agentBankDetailsEBean.license_from_s" />
					<s:textfield name="agentBankDetailsEBean.license_from_s" size="27" maxlength="16"
									readonly="true" cssClass="readOnlyTextBox"/>
					<input type=button class=calB onclick="g_Calendar.show(event,'agentBankDetailsEBean.license_from_s',true,'dd-mm-yyyy')">
					</td>
					<td><g:Fieldlabel text="License Valid To" isRequired="false" /></td>
					<td width="300"><s:fielderror fieldName="agentBankDetailsEBean.license_to_s" />
					<s:textfield name="agentBankDetailsEBean.license_to_s" size="27" maxlength="16"
									readonly="true" cssClass="readOnlyTextBox"  />
					<input type=button class=calB onclick="g_Calendar.show(event,'agentBankDetailsEBean.license_to_s',true,'dd-mm-yyyy')">
					</td>
				</tr>
				<tr>
					<td><g:Fieldlabel text="BG Valid From  " isRequired="false" /></td>
					<td width="300"><s:fielderror fieldName="agentBankDetailsEBean.bg_valid_from_s" />
					<s:textfield name="agentBankDetailsEBean.bg_valid_from_s" size="27" maxlength="16"
									readonly="true" cssClass="readOnlyTextBox"  />
					<input type=button class=calB onclick="g_Calendar.show(event,'agentBankDetailsEBean.bg_valid_from_s',true,'dd-mm-yyyy')">
					</td>
					<td><g:Fieldlabel text="BG Valid To" isRequired="false" /></td>
					<td width="300"><s:fielderror fieldName="agentBankDetailsEBean.bg_valid_to_s" />
					<s:textfield name="agentBankDetailsEBean.bg_valid_to_s" size="27" maxlength="16"
									readonly="true" cssClass="readOnlyTextBox" id="start_date_id" />
					<input type=button class=calB onclick="g_Calendar.show(event,'agentBankDetailsEBean.bg_valid_to_s',true,'dd-mm-yyyy')">
					</td>
				</tr>
				<tr>
							<td><g:Fieldlabel text="Bank Guarantee Reference" /></td>
							<td width="350">
								<s:fielderror fieldName="agentBankDetailsEBean.bank_guarantee_ref" /> 
								<s:textfield name="agentBankDetailsEBean.bank_guarantee_ref" size="35" maxlength="150"/> 
							</td>
				
							<td><g:Fieldlabel text="Customer Account Lock"	isRequired="false" /></td>
								<td><s:select name="agentBankDetailsEBean.account_lock"
								label="harbour" list="accountLockCmb" listKey="key"  id="lockId"
								listValue="value" headerKey="" onchange="lockUnlock()" /></td>
				</tr>
				
				<!-- D1R1 Start -->
						<tr>
							<td><g:Fieldlabel text="Port Bank Name" /></td>
							<td width="350">
								<s:fielderror fieldName="agentBankDetailsEBean.port_bank_name" /> 
								<s:textfield name="agentBankDetailsEBean.port_bank_name" size="35" maxlength="150"/> 
							</td>
				
							<td><g:Fieldlabel text="Port Branch Name" /></td>
							<td>
								<s:fielderror fieldName="agentBankDetailsEBean.port_branch_name" />
								<s:textfield name="agentBankDetailsEBean.port_branch_name"/>					 
							</td>
						</tr>
						<!-- D1R1 End -->
						<!-- D1R2 Start -->
						<tr>
							<td><g:Fieldlabel text="Port Account type" /></td>
							<td>
								<s:fielderror fieldName="agentBankDetailsEBean.port_account_type" />
								<s:textfield name="agentBankDetailsEBean.port_account_type"/>					 
							</td>
							
							<td><g:Fieldlabel text="Port Account Number" /></td>
							<td>
								<s:fielderror fieldName="agentBankDetailsEBean.port_account_number" />
								<s:textfield name="agentBankDetailsEBean.port_account_number"/>					 
							</td>
						</tr>
						<!-- D1R2 End -->
						<!-- D1R3 Start -->
						<tr>
							<td><g:Fieldlabel text="Port MICR code" /></td>
							<td width="350">
								<s:fielderror fieldName="agentBankDetailsEBean.port_micr_code" /> 
								<s:textfield name="agentBankDetailsEBean.port_micr_code" size="35" maxlength="150"/> 
							</td>
							<td><g:Fieldlabel text="EDI Payment"	isRequired="false" /></td>
								<td><s:select name="agentBankDetailsEBean.edi_payment"
								label="EDI" list="ediPaymentCmb" listKey="key"
								listValue="value" headerKey="" /></td>
							
						</tr>
						<!-- D1R3 End -->
						<!-- New fields added on 29.11.2012. by Prosenjit as instructed by Subhabrata da. -->
						<tr>
							<td><g:Fieldlabel text="EDI Date" /></td>
							<td>
								<s:fielderror fieldName="agentBankDetailsEBean.edidate" />
								<s:textfield name="agentBankDetailsEBean.edidate" size="20" readonly="true" cssClass="readOnlyTextBox" />					 
							</td>
							<td><g:Fieldlabel text="EDI Mode" /></td>
							<td>
								<s:fielderror fieldName="agentBankDetailsEBean.edimode" />
								<s:textfield name="agentBankDetailsEBean.edimode" size="20" readonly="true" cssClass="readOnlyTextBox" />					 
							</td>
						</tr>
						<tr>
							<td><g:Fieldlabel text="PCS User Id" /></td>
							<td>
								<s:fielderror fieldName="agentBankDetailsEBean.pcsuserid" />
								<s:textfield name="agentBankDetailsEBean.pcsuserid" size="20" readonly="true" cssClass="readOnlyTextBox" />					 
							</td>
							
						</tr>
						<!-- end of addition on 29.11.2012. by Prosenjit as instructed by Subhabrata da. -->
						
					</table>
					<table width="100%">
						<tr>
					 		<td align="right">
					 			<g:MultiEntryButton task="onOkClickForAgentBankDtlOnEditPage" buttonId="portOperation.master.agentRegistration.add.bankDtlTab.ok.agentBankDtl" buttonLabel="OK" gridID="agentBankDtl_grid_id" />
							</td>
					 	</tr>					 	
					</table>
					
					<g:Grid tableLabel="Bank Details List"
					     fieldNames="bank_name,branch_name,agent_category_desc,ediPaymentDesc,account_number,account_type"
						columnNames="Agent Bank Name,Branch Name,Agent Category,EDI Payment,Account Number,Account type"
						columnLengths="15,15,15,15,15,15"
						hyperLinkdField="bank_name" primaryKeys="agent_bank_code,party_cd"
						actionName="AgentRegistrationAction.action" task="onGridClickForAgentBankDtlOnEditPage" 
						gridID="agentBankDtl_grid_id"
				        tableHeightInPx="150"        
				       				               
						
					/>
					<%-- <g:Grid tableLabel="Bank Details List"
					    fieldNames="bank_name,branch_name,micr_code,account_number,account_type"
						columnNames="Agent Bank Name,Branch Name,MICR code,Account Number,Account type"
						columnLengths="30,37,15,15,15"
						hyperLinkdField="bank_name" primaryKeys="agent_bank_code,party_cd"
						actionName="AgentRegistrationAction.action" task="onGridClickForAgentBankDtlOnEditPage" 
						gridID="agentBankDtl_grid_id"
				        tableHeightInPx="150"        
				       				               
						deleteLink="AgentRegistrationAction.action"
						deleteLinkTask="onGridDeleteClickForAgentBankDtl"
						deleteLinkToolTip="Click to Delete this Bank Details"
						deleteLinkConfirmationMsg="Sure To Delete Parmanently?"
					/> --%>
						
							
				</div>
				<!-- *** Bank Details Tab Ends Here *** -->
				<!-- *** Signatory Details Tab Starts Here *** -->
				<div class="tabbertab" style="height:250px;overflow:auto">
				<H2>Signatory Details</H2>
					<table>
					<s:hidden name="agentSignatoryDetailsEBean.agent_sig_code" />
					<s:hidden name="agentSignatoryDetailsEBean.party_cd" />
						<!-- D2R1 Start -->
						<tr>
							<td><g:Fieldlabel text="Signatory Authority Name" /></td>
							<td width="350">
								<s:fielderror fieldName="agentSignatoryDetailsEBean.sig_auth_name" /> 
								<s:textfield name="agentSignatoryDetailsEBean.sig_auth_name" size="35" maxlength="150"/> 
							</td>
				
							<td><g:Fieldlabel text="Signatory Authority Designation" /></td>
							<td>
								<s:fielderror fieldName="agentSignatoryDetailsEBean.sig_auth_desig" />
								<s:textfield name="agentSignatoryDetailsEBean.sig_auth_desig"/>					 
							</td>
						</tr>
						<!-- D2R1 End -->
						<!-- D2R2 Start -->
						<tr>
							<td><g:Fieldlabel text="Signatory Authority Address" /></td>
							<td width="350">
								<s:fielderror fieldName="agentSignatoryDetailsEBean.sig_auth_add" /> 
								<s:textfield name="agentSignatoryDetailsEBean.sig_auth_add" size="35" maxlength="150"/> 
							</td>
				
							<td><g:Fieldlabel text="Signatory Authority Phone" /></td>
							<td>
								<s:fielderror fieldName="agentSignatoryDetailsEBean.sig_auth_ph" />
								<s:textfield name="agentSignatoryDetailsEBean.sig_auth_ph"/>					 
							</td>
						</tr>
						<!-- D2R2 End -->
						<!-- D2R3 Start -->
						<tr>
							<td><g:Fieldlabel text="Signatory Authority email" /></td>
							<td width="350">
								<s:fielderror fieldName="agentSignatoryDetailsEBean.sig_auth_email" /> 
								<s:textfield name="agentSignatoryDetailsEBean.sig_auth_email" size="35" maxlength="150"/> 
							</td>
				
							
						</tr>
						<!-- D2R3 End -->
						
					</table>
					<table width="100%">
						<tr>
					 		<td align="right">
					 			<g:MultiEntryButton task="onOkClickForAgentSignatoryDtlOnEditPage" buttonId="portOperation.master.agentRegistration.add.signatoryDtlTab.ok.agentSignatoryDtl" buttonLabel="OK" gridID="agentSignatoryDtl_grid_id" />
							</td>
					 	</tr>					 	
					</table>
					
					<g:Grid tableLabel="Signatory Details List"
					    fieldNames="sig_auth_name,sig_auth_desig,sig_auth_add,sig_auth_ph,sig_auth_email"
						columnNames="Signatory Authority Name,Signatory Authority Designation,Signatory Authority Address,Signatory Authority Phone,Signatory Authority email"
						columnLengths="30,37,15,15,15"
						hyperLinkdField="sig_auth_name" primaryKeys="agent_sig_code,party_cd"
						actionName="AgentRegistrationAction.action" task="onGridClickForAgentSignatoryDtlOnEditPage" 
						gridID="agentSignatoryDtl_grid_id"
				        tableHeightInPx="150"        
				       				               
					
					/>
					<%-- <g:Grid tableLabel="Signatory Details List"
					    fieldNames="sig_auth_name,sig_auth_desig,sig_auth_add,sig_auth_ph,sig_auth_email"
						columnNames="Signatory Authority Name,Signatory Authority Designation,Signatory Authority Address,Signatory Authority Phone,Signatory Authority email"
						columnLengths="30,37,15,15,15"
						hyperLinkdField="sig_auth_name" primaryKeys="agent_sig_code,party_cd"
						actionName="AgentRegistrationAction.action" task="onGridClickForAgentSignatoryDtlOnEditPage" 
						gridID="agentSignatoryDtl_grid_id"
				        tableHeightInPx="150"        
				       				               
						deleteLink="AgentRegistrationAction.action"
						deleteLinkTask="onGridDeleteClickForAgentSignatoryDtl"
						deleteLinkToolTip="Click to Delete this Signatory Details"
						deleteLinkConfirmationMsg="Sure To Delete Parmanently?"
					/>	 --%>
							
				</div>
				<!-- *** Signatory Details Tab Ends Here *** -->
			</div>
		</div>
		<br>
		<table width=100% >
			<tr>
				<td colspan="4" align="right">
				 	<g:SubmitButton buttonId="agent.master.registration.edit.save" buttonLabel="Save"/>
				</td>
			</tr>
			
		</table>
		<br>
	</s:form>
	<table width="100%">
		 <tr>
			<td align="right">	          
				<g:QuickLink text="Back to Registered Agents Show Page" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	
		
		<jsp:include page="/jsp/common/footer.jsp"  />

</body>

<script type="text/javascript"  language="javascript">
		function lockUnlock(){
			var lock = document.forms[0].elements['agentBankDetailsEBean.account_lock'].value;	
			//var elem1 = document.getElementById("lockId");
			//var lock_s = document.forms[0].elements['agentBankDetailsEBean.accountLockCmb'].value;
			if(lock == 'L'){	
				
				//document.forms[0].elements['bean.concession_pct'].readOnly = true;
				//document.forms[0].elements['bean.concession_pct'].className = 'readOnlyTextBox';
				//document.forms[0].elements['agentBankDetailsEBean.edimode'].value = document.forms[0].elements['agentBankDetailsEBean.account_lock'].value;
				document.forms[0].elements['agentBankDetailsEBean.edimode'].value = 'Locked';
			}
			else if(lock == 'U')
				{			
				
				//document.forms[0].elements['bean.concession_pct'].readOnly = false;				
				//document.forms[0].elements['bean.concession_pct'].className = 'rightToLeft';
				document.forms[0].elements['agentBankDetailsEBean.edimode'].value = 'Un Locked';
			}
			
		}		
		</script>
</html>
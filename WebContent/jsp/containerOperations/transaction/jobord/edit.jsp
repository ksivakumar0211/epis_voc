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
		<s:form action="JobordAction"  method="POST">
		
			<s:hidden name="task" value="editSave" />
			<s:hidden name="pk" value="" />
			<s:hidden name="lpk" value="" />				
			
			<div align="center" >
				<div align="left" style="width:99%" id="tabberidx" class="tabber">
				
					<!-- *** Header Tab Starts Here *** -->
					<div class="tabbertab" style="height:300px;overflow:auto">
						<H2>Header</H2>
						<table>
							<!-- Hidden Field - Start -->
							
							<!-- PK Field - Start -->
							<s:hidden name="bean.jobord_document_number" />
							<s:hidden name="bean.jobord_amendment_number" />
							<!-- PK Field - End -->
							
							
							
							<s:hidden name="bean.zone_id" />
							
							<!-- Hidden Field - End -->
							<!-- R1 Start -->
							<tr>
								<td><g:Fieldlabel text="VCN" isRequired="true"/></td> <!-- LOV -->
								<td width="350">
									<s:fielderror fieldName="bean.vcn" /> 
									<s:textfield name="bean.vcn" size="25" readonly="true" cssClass="readOnlyTextBox" maxlength="150"/>
									<s:hidden fieldName="bean.imo_no" /> 
									<s:hidden fieldName="bean.vessel_code" />
									<s:hidden fieldName="bean.vessel_name" />
									<s:hidden fieldName="bean.voyge_number" />
									<s:hidden fieldName="bean.country_code" />
									<s:hidden fieldName="bean.vesselCountryName" />
									<s:hidden fieldName="bean.agent_code" />
									<s:hidden fieldName="bean.vesselAgentName" />
									<s:hidden fieldName="bean.calinf_document_number" />
									 <g:Lookup 
											lookupID="lookup_Vcn"
											fieldNames="vcn,imo_number,call_sign,vessel_name,voyage_number"
											columnNames="CALINV VCN ,Imo Number,Vessel Code,Vessel Name,Voyage Number"
											textFieldNames="bean.vcn,bean.imo_no,bean.vessel_code,bean.vessel_name,bean.voyge_number"
											actionName="JobordAction.action" task="lookupVcn" 
											lookupTitle="VCN Details"
											height="200"
											width="870"											     
										/>	
								</td>
								
								
								
								<td><g:Fieldlabel text="IMO Number" isRequired="false"/></td>
								<td>
									<s:fielderror fieldName="bean.imo_no" /> 
									<s:textfield name="bean.imo_no" size="35" maxlength="150" readonly="true"/> 
								</td>
							</tr>
							<!-- R1 End -->
							<!-- R2 Start -->
							<tr>
								<td><g:Fieldlabel text="Vessel Code" isRequired="false"/></td>
								<td width="350">
									<s:fielderror fieldName="bean.vessel_code" /> 
									<s:textfield name="bean.vessel_code" size="35" maxlength="150" readonly="true"/> 
								</td>
								
								<td><g:Fieldlabel text="Voyage Number" isRequired="false"/></td>
								<td>
									<s:fielderror fieldName="bean.voyge_number" /> 
									<s:textfield name="bean.voyge_number" size="35" maxlength="150" readonly="true"/> 
								</td>
							</tr>
							<!-- R2 End -->
							<!-- R3 Start -->
							<tr>
								<td><g:Fieldlabel text="Terminal Operator Code/Dock Code" isRequired="true"/></td>
								<td width="350">
									<s:fielderror fieldName="bean.terminal_op_code" /> 
									<s:textfield name="bean.terminal_op_code" size="35" maxlength="150"/> 
								</td>
								
								<td><g:Fieldlabel text="Vessel Name" /></td>
								<td>
									<s:fielderror fieldName="bean.vessel_name" /> 
									<s:textfield name="bean.vessel_name" size="35" maxlength="150" readonly="true"/> 
									
									 
								</td>
							</tr>
							<!-- R3 End -->
							<!-- R4 Start -->
							<tr>
								<td><g:Fieldlabel text="Port Code" isRequired="true"/></td>
								<td width="350">
									<s:fielderror fieldName="bean.port_code" /> 
									<s:textfield name="bean.port_code" size="35" maxlength="150"/> 
								</td>
								
								<td><g:Fieldlabel text="CFS Code" /></td>
								<td>
									<s:fielderror fieldName="bean.cfs_code" /> 
									<s:textfield name="bean.cfs_code" size="35" maxlength="150" readonly="false"/> 
									
									 
								</td>
							</tr>
							<!-- R4 End -->
							<!-- R5 Start -->
							<tr>
								<td><g:Fieldlabel text="Job Order Number" isRequired="true"/></td>
								<td width="350">
									<s:fielderror fieldName="bean.job_order_no" /> 
									<s:textfield name="bean.job_order_no" size="35" maxlength="150"/> 
								</td>
								<td><g:Fieldlabel text="Status Flag" /></td>
								<td >
									<s:fielderror fieldName="bean.status_flag" /> 
									<s:select name="bean.status_flag" label="Active"
										list="statusFlagDesc" listKey="key" listValue="value" headerKey="D"
									/>								
								</td>
								
							</tr>
							<!-- R5 End -->
							<!-- R6 Start -->
							<tr>
								
								<td><g:Fieldlabel text="Job Order Date" /></td>
								<td width="350">
									<s:fielderror fieldName="bean.job_order_date_s" /> 
									<s:textfield name="bean.job_order_date_s" readonly="true"
								         cssClass="readOnlyTextBox" />	
									 <input type=button class=calB onclick="g_Calendar.show(event,'bean.job_order_date_s',true,'dd-mm-yyyy')"> 
									
									 
								</td>
								
							</tr>
							<!-- R6 End -->
								
						</table>
					</div>
					<!-- *** Header Tab Starts Here *** -->
					
					<!-- *** Detail Tab Starts Here *** -->
					<div class="tabbertab" style="height:300px;overflow:auto">
						<H2>Detail</H2>						
						<table>
							<!-- Hidden Field - Start -->
							
							<!-- PK Field - Start -->
							<s:hidden name="jobOrderDtlEBean.jobord_document_number" />
							<s:hidden name="jobOrderDtlEBean.jobord_amendment_number" />
							<s:hidden name="jobOrderDtlEBean.jobord_dtl_srlno" />
							<!-- PK Field - End -->
							
						
							<!-- Hidden Field - End -->
							
							<!-- D1R1 Start -->
							<tr>
								<td><g:Fieldlabel text="Container Number" isRequired="true"/></td>
								<td width="350">
									<s:fielderror fieldName="jobOrderDtlEBean.cont_no" /> 
									<s:textfield name="jobOrderDtlEBean.cont_no" size="35" maxlength="150"/> 
								</td>
								
								<td><g:Fieldlabel text="ISO Code of Container" isRequired="false"/></td>
								<td>
									<s:fielderror fieldName="jobOrderDtlEBean.iso_code" /> 
										<s:textfield name="jobOrderDtlEBean.iso_code" size="35" maxlength="150"/> 
									
								</td>
							</tr>
							<!-- D1R1 End -->		
							<!-- D1R2 Start -->
							<tr>
								<td><g:Fieldlabel text="Container Type Classification Code" isRequired="true"/></td>
								<td>
									<s:fielderror fieldName="jobOrderDtlEBean.cont_type_code" /> 
									<s:textfield name="jobOrderDtlEBean.cont_type_code" size="35" maxlength="150"/> 
													 
								</td>	
								<td><g:Fieldlabel text="Date of Issue/Movement" isRequired="true"/></td>
								<td>
									<s:fielderror fieldName="jobOrderDtlEBean.issue_move_date_s" /> 
									<s:textfield name="jobOrderDtlEBean.issue_move_date_s" readonly="true"
								         cssClass="readOnlyTextBox" />	
									 <input type=button class=calB onclick="g_Calendar.show(event,'jobOrderDtlEBean.issue_move_date_s',true,'dd-mm-yyyy')"> 
									
									 
								</td>
							</tr>
							<!-- D1R2 End -->		
							<!-- D1R3 Start -->
							<tr>	
								<td><g:Fieldlabel text="Date of Shifting" isRequired="true"/></td>
								<td>
									<s:fielderror fieldName="jobOrderDtlEBean.date_of_shifting_s" /> 
									<s:textfield name="jobOrderDtlEBean.date_of_shifting_s" readonly="true"
								         cssClass="readOnlyTextBox" />	
									 <input type=button class=calB onclick="g_Calendar.show(event,'jobOrderDtlEBean.date_of_shifting_s',true,'dd-mm-yyyy')"> 
									
									 
								</td>
								<td><g:Fieldlabel text="Scanning Status" isRequired="true"/></td>
								<td>
									<s:fielderror fieldName="jobOrderDtlEBean.scanning_status" /> 
									<s:textfield name="jobOrderDtlEBean.scanning_status" size="35" maxlength="150"/> 
													 
								</td>
							</tr>
							<!-- D1R3 End -->						
						</table>
						
						<table width="100%">
							<tr>
							 	<td align="right">
							 		<g:MultiEntryButton task="onOkClickForDetailOnEditPage" buttonId="containerOperations.transaction.jobord.add.jobordTab.ok.jobordDtl" buttonLabel="OK" gridID="jobordDetail_grid_id" />
								</td>
						 	</tr>	 
						</table>
	
						<g:Grid tableLabel="Job Order List"
						    fieldNames="cont_no,iso_code,cont_type_code,issue_move_date_s,date_of_shifting_s,scanning_status"
							columnNames="Container Number,Container ISO Code,Container Type,Date of Issue/Movement,Date of Shifting,Scanning Status"
							columnLengths="16,18,14,22,16,15"
							hyperLinkdField="cont_no" primaryKeys="jobord_document_number,jobord_amendment_number,jobord_dtl_srlno"
							actionName="JobordAction.action" task="onGridClickForDetailAddPage" 
							gridID="jobordDetail_grid_id"
					        tableHeightInPx="190"
					        
					        deleteLink="JobordAction.action"
							deleteLinkTask="onGridDeleteClickForDetailOnEditPage"
							deleteLinkToolTip="Click to Delete this Detail"
							deleteLinkConfirmationMsg="Sure To Delete Parmanently?"
						/>		
	
					</div>
					<!-- *** Detail Tab Ends Here *** -->
				</div>
			</div>
			<table width=100% >
				<tr>
					<td align=right><g:SubmitButton buttonId="containerOperations.transaction.jobord.edit.save" buttonLabel="Save"/></td>
				</tr>		
				<tr>
					<td align="right">			     
						<g:QuickLink text="Back to Job Order Show" 
				                 task="show" />	          
					</td>
				</tr>
			</table>			
			<g:PopupMessage height="100" width="40" top="70" left="140"/> 
		</s:form>
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>	
</html>
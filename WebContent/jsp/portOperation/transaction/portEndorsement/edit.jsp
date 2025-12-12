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
	<s:form action="PortEndorsementAction" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.endorsement_no" />
		
		<div align="center" >
		<div align="left" style="width:100%;" id="tabberidx" class="tabber" >
			<div class="tabbertab" style="height:400px; overflow: auto;">
			<H2>Header</H2>
			<table>
				<!-- 1 -->
				<tr>
					<td><g:Fieldlabel text="Endorsement Date" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.endorsement_date_s" />
						<s:textfield name="bean.endorsement_date_s" size="20" readonly="true" cssClass="readOnlyTextBox" />					 
						<input type=button class=calB onclick="g_Calendar.show(event,'bean.endorsement_date_s',true,'dd-mm-yyyy')">
					</td>
					
					<td><g:Fieldlabel text="VCN" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.vcn" /> 
						<s:textfield name="bean.vcn" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						
						<g:Lookup 
							  lookupID="lookupVcnHeader"
					          fieldNames="vcn,ia_ea_no,party,application_date_s,party_cd"
							  columnNames="VCN,IA/EA No,Party,Application Date"
						      textFieldNames="bean.vcn,bean.ia_ea_no,bean.party_name,bean.application_date_s,bean.party_code"
						      actionName="PortEndorsementAction.action" 
						      task="lookUpIaEa" 
							  lookupTitle="VCN"
						      height="200"
						      width="500"
						/>
					</td>	
				</tr>
				<!-- 1 -->
				<!-- 2 -->
				<tr>
					<td><g:Fieldlabel text="IA/EA No" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.ia_ea_no" /> 
						<s:textfield name="bean.ia_ea_no" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Party" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.party_name" /> 
						<s:textfield name="bean.party_name" size="25" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/>
						<s:hidden name="bean.party_code" />
					</td>
				</tr>
				<!-- 2 -->
				<!-- 3 -->
				<tr>
					<td><g:Fieldlabel text="Application Date" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.application_date_s" />
						<s:textfield name="bean.application_date_s" size="20" readonly="true" cssClass="readOnlyTextBox" />					 
					</td>
					
					<td><g:Fieldlabel text="Service" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.service_name" />
						<s:textfield name="bean.service_name" size="20" readonly="true" cssClass="readOnlyTextBox" />		
						<s:hidden name="bean.service_code" />		
						
						<g:Lookup 
							  lookupID="lookupServiceHeader"
					          fieldNames="service_desc,service_cd"
							  columnNames="Service"
						      textFieldNames="bean.service_name,bean.service_code"
						      actionName="PortEndorsementAction.action" 
						      task="lookUpService" 
							  lookupTitle="Service"
						      height="200"
						      width="350"
						/>	 
					</td>
				</tr>
				<!-- 3 -->
				<!-- 4 -->
				<tr>
					<td><g:Fieldlabel text="Total Endorsement Amount" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.tot_endorse_amount" />
						<s:textfield name="bean.tot_endorse_amount" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />					 
					</td>
					
					<td><g:Fieldlabel text="Total Service Tax" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.tot_service_tax_en" />
						<s:textfield name="bean.tot_service_tax_en" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />					 
					</td>
				</tr>
				<!-- 4 -->
				<!-- 5 -->
				<tr>
					<td><g:Fieldlabel text="Total TDS Amount" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.tot_tds_amt_en" />
						<s:textfield name="bean.tot_tds_amt_en" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />					 
					</td>
					
					<td><g:Fieldlabel text="Net Endorse Amount" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.net_endorse_amount" />
						<s:textfield name="bean.net_endorse_amount" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />					 
					</td>
				</tr>
				<!-- 5 -->
				<!-- 6 -->
				<tr>
					<td><g:Fieldlabel text="Total Assessment Amount" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.tot_assessment_amount" />
						<s:textfield name="bean.tot_assessment_amount" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />					 
					</td>
					
					<td nowrap="nowrap"><g:Fieldlabel text="Total Service Tax Assessment" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.tot_service_tax_ass" />
						<s:textfield name="bean.tot_service_tax_ass" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />					 
					</td>
				</tr>
				<!-- 6 -->
				<!-- 7 -->
				<tr>
					<td><g:Fieldlabel text="Total Assessment TDS Amount" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.tot_tds_amt_en_ass" />
						<s:textfield name="bean.tot_tds_amt_en_ass" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />					 
					</td>
					
					<td nowrap="nowrap"><g:Fieldlabel text="Total Refund Amount" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.tot_refund_amt" />
						<s:textfield name="bean.tot_refund_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />					 
					</td>
				</tr>
				<!-- 7 -->
				<!-- 8 -->
				<tr>
					<td><g:Fieldlabel text="Starus" isRequired="true" /></td>
					<td>						
						<s:select name="bean.status_flag" label="Status Flag Desc" 
						list="statusFlagDesc" listKey="key" listValue="value" headerKey="D" />				
					</td>
				</tr>
				<!-- 8 -->
			</table>
			</div>
			<div class="tabbertab" id="storePositionTab" style="height:400px;overflow: auto;"  >
			<H2>Endorsement Details</H2>
			<table>
				<g:Grid tableLabel="Endorsement Details:"
					fieldNames="endorsement_no,endorsement_dtl_serial,endorsement_date,party_name,ia_ea_no,item_no,fob_cif,cargo_name,trade_type,quantity_weight,quantity_uom_name,endorse_amount,service_tax_en,tds_amt_en,net_endorse_amount,assessment_amount,service_tax_ass,tds_amt_en_ass,refund_amt"
					columnNames="Endorsement&nbsp;No&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;,Srl No,Date&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;,Party&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;,IA/Ea&nbsp;No&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;,Item No,FOB/ CIF,Cargo,Trade Type,Qty.,UOM,Endorse Amount,Service Tax,TDS Amt,Net Endorse Amt,Assess Amt,Assessed Service Tax,Assessed TDS,Ref Amt"
					columnLengths="10,2,5,8,5,2,3,5,5,3,5,5,5,5,5,5,5,5,5,5"
					hyperLinkdField="NA" 
					primaryKeys="endorsement_no,endorsement_dtl_serial"
					actionName="PortEndorsementAction.action" 
					task="onGridClickStorePosition" 
					tableHeightInPx="270"
					gridID="DETAIL_GRID"
			/>
			</table>
			</div>
		</div>
		</div>
		<table width="100%">
		<tr>			
			<td align="right">
					<g:SubmitButton buttonId="portOperation.transaction.endorsement.edit.save" 
									buttonLabel="Save"/>
			</td>
		</tr>
		</table>
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Port Endorsement Show Page" 
						     linkAccessId="portOperation.transaction.endorsement.show"
						     task="show" />	          
			</td>
		</tr>
		</table>	
	</s:form>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>
</html>
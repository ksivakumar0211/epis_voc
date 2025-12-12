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
	<s:form action="ContainerDemandNoteAction" enctype="multipart/form-data"
		method="POST">

		<s:hidden name="task" value="hdrDtlShow" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="pageName" value="dtl" />
		
		<s:hidden name="hdrBean.process_id" />
		<s:hidden name="hdrBean.confirmation_flag" />
		
		<s:hidden name="bean.bill_date" />
		<s:hidden name="bean.year" />
		<s:hidden name="bean.month" />
		<s:hidden name="bean.process_for" />
		
<%-- 		<s:hidden name="bean.availability_of_agent" /> --%>
		
		<table>
		<tr>
		<td><g:Fieldlabel text="Bill Date" />
		</td>
		<td width="350">
		<s:fielderror fieldName="bean.bill_date_s" />
		<s:textfield name="bean.bill_date_s" size="15" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
		</td>
<%-- 		<td><g:Fieldlabel text="Availability Of Agent" /> --%>
<%-- 		<td><s:select name="bean.availability_of_agent" label="Year"  --%>
<!-- 				list="availabilityOfAgentDesc" listKey="key" listValue="value" headerKey="N" disabled="true" /> -->
<!-- 		</td> -->
		</tr>
		</table>
		<div align="center" >
		<div align="left" style="width:99%;" id="tabberidx" class="tabber" >
			<div class="tabbertab" style="height:300px;">
			<H2>Header</H2>
		<table>
		<tr>
		<td colspan="3"><g:Fieldlabel text="Start Date:" /></td>
		
		<td><s:select name="bean.year" label="Year" 
				list="yearDesc" listKey="key" listValue="value" headerKey="N" disabled="true" />
		</td>
		<td><s:select name="bean.month" label="Month" 
				list="monthDesc" listKey="key" listValue="value" headerKey="01" disabled="true" />
		</td>
		<td><s:select name="bean.process_for" label="Process For" 
				list="processForDesc" listKey="key" listValue="value" headerKey="1" disabled="true" />
		</td>
		</tr>
		<tr><td></td></tr>
		</table>
		<table>
		<tr>
		<s:hidden name="hdrBean.party_cd" />
		<s:hidden name="hdrBean.sical_agent_code" />
		<s:hidden name="hdrBean.sical_line_code" />
		<td><g:Fieldlabel text="Demand Note ID" />
		</td>
		<td width="350">
		<s:fielderror fieldName="hdrBean.demand_note_id" />
		<s:textfield name="hdrBean.demand_note_id" size="25" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
		</td>
		<td><g:Fieldlabel text="Demand Note Generation Date" />
		</td>
		<td width="350">
		<s:fielderror fieldName="hdrBean.demand_note_gen_date_s" />
		<s:textfield name="hdrBean.demand_note_gen_date_s" size="15" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
		</td>
		</tr>
		<tr>
		<td><g:Fieldlabel text="Agent" />
		</td>
		<td width="350">
		<s:fielderror fieldName="hdrBean.agentNm" />
		<s:textfield name="hdrBean.agentNm" size="15" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
		</td>
		<td><g:Fieldlabel text="Sical Line" />
		</td>
		<td width="350">
		<s:fielderror fieldName="hdrBean.lineNm" />
		<s:textfield name="hdrBean.lineNm" size="15" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
		</td>
		</tr>
		<tr>
		<td><g:Fieldlabel text="Total No of Container" />
		</td>
		<td width="350">
		<s:fielderror fieldName="hdrBean.total_no_of_cont" />
		<s:textfield name="hdrBean.total_no_of_cont" size="15" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
		</td>
		<td><g:Fieldlabel text="Total Rent Charges" />
		</td>
		<td width="350">
		<s:fielderror fieldName="hdrBean.total_rent_charge" />
		<s:textfield name="hdrBean.total_rent_charge" size="15" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
		</td>
		</tr>
		<tr>
		<td><g:Fieldlabel text="Service Tax" />
		</td>
		<td width="350">
		<s:fielderror fieldName="hdrBean.service_tax" />
		<s:textfield name="hdrBean.service_tax" size="15" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
		</td>
		<td><g:Fieldlabel text="Educational Cess" />
		</td>
		<td width="350">
		<s:fielderror fieldName="hdrBean.edu_cess" />
		<s:textfield name="hdrBean.edu_cess" size="15" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
		</td>
		</tr>
		<tr>
		<td><g:Fieldlabel text="Higher Educational Cess" />
		</td>
		<td width="350">
		<s:fielderror fieldName="hdrBean.higher_edu_cess" />
		<s:textfield name="hdrBean.higher_edu_cess" size="15" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
		</td>
		<td><g:Fieldlabel text="Less TDS" />
		</td>
		<td width="350">
		<s:fielderror fieldName="hdrBean.less_tds" />
		<s:textfield name="hdrBean.less_tds" size="15" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
		</td>
		</tr>
		<tr>
		<td><g:Fieldlabel text="Grant Total Amount" />
		</td>
		<td width="350">
		<s:fielderror fieldName="hdrBean.grand_total_amt" />
		<s:textfield name="hdrBean.grand_total_amt" size="15" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
		</td>
		</tr>
		</table>
		</div>
		<div class="tabbertab" id="conventionalTab" style="height:300px;overflow: auto;"  >
			<H2>Details</H2>
			
			<table>
		<tr>
		<td><g:Fieldlabel text="Demand Note ID" />
		</td>
		<td width="350">
		<s:fielderror fieldName="dtlBean.demand_note_id" />
		<s:textfield name="dtlBean.demand_note_id" size="25" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
		</td>
		<td><g:Fieldlabel text="Chit No" />
		</td>
		<td width="350">
		<s:fielderror fieldName="dtlBean.chit_no" />
		<s:textfield name="dtlBean.chit_no" size="15" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
		</td>
		</tr>
		<tr>
		<td><g:Fieldlabel text="EIR" />
		</td>
		<td width="350">
		<s:fielderror fieldName="dtlBean.eir" />
		<s:textfield name="dtlBean.eir" size="15" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
		</td>
		<td><g:Fieldlabel text="IA/EA No" />
		</td>
		<td width="350">
		<s:fielderror fieldName="dtlBean.ia_ea_no" />
		<s:textfield name="dtlBean.ia_ea_no" size="15" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
		</td>
		</tr>
		<tr>
		<td><g:Fieldlabel text="Gate In Date Time" />
		</td>
		<td width="350">
		<s:fielderror fieldName="dtlBean.gate_in_date_time_s" />
		<s:textfield name="dtlBean.gate_in_date_time_s" size="15" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
		</td>
		<td><g:Fieldlabel text="Gate Out Date Time" />
		</td>
		<td width="350">
		<s:fielderror fieldName="dtlBean.gate_out_date_time_s" />
		<s:textfield name="dtlBean.gate_out_date_time_s" size="15" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
		</td>
		</tr>
		<tr>
		<td><g:Fieldlabel text="Sical In Date Time" />
		</td>
		<td width="350">
		<s:fielderror fieldName="dtlBean.sical_in_date_time_s" />
		<s:textfield name="dtlBean.sical_in_date_time_s" size="15" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
		</td>
		<td><g:Fieldlabel text="Sical Out Date Time" />
		</td>
		<td width="350">
		<s:fielderror fieldName="dtlBean.sical_out_date_time_s" />
		<s:textfield name="dtlBean.sical_out_date_time_s" size="15" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
		</td>
		</tr>
		<tr>
		<td><g:Fieldlabel text="Sical Landing Date Time" />
		</td>
		<td width="350">
		<s:fielderror fieldName="dtlBean.sical_landing_date_time_s" />
		<s:textfield name="dtlBean.sical_landing_date_time_s" size="15" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
		</td>
		<td><g:Fieldlabel text="Vessel In Date Time" />
		</td>
		<td width="350">
		<s:fielderror fieldName="dtlBean.vessel_in_date_time_s" />
		<s:textfield name="dtlBean.vessel_in_date_time_s" size="15" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
		</td>
		</tr>
		<tr>
		<td><g:Fieldlabel text="Vessel Out Date Time" />
		</td>
		<td width="350">
		<s:fielderror fieldName="dtlBean.vessel_out_date_time_s" />
		<s:textfield name="dtlBean.vessel_out_date_time_s" size="15" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
		</td>
		<td><g:Fieldlabel text="Container No" />
		</td>
		<td width="350">
		<s:fielderror fieldName="dtlBean.container_no" />
		<s:textfield name="dtlBean.container_no" size="15" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
		</td>
		</tr>
		<tr>
		<td><g:Fieldlabel text="Container Size" />
		</td>
		<td width="350">
		<s:fielderror fieldName="dtlBean.container_size" />
		<s:textfield name="dtlBean.container_size" size="15" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
		</td>
		<td><g:Fieldlabel text="In Port Status" />
		</td>
		<td width="350">
		<s:hidden name="dtlBean.in_port_status" />
		<s:fielderror fieldName="dtlBean.in_port_status" />
		<s:textfield name="dtlBean.portInStatusDesc" size="15" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
		</td>
		</tr>
		<tr>
		<td><g:Fieldlabel text="Rent charges" />
		</td>
		<td width="350">
		<s:fielderror fieldName="dtlBean.rent_charge" />
		<s:textfield name="dtlBean.rent_charge" size="15" maxlength="11" readonly="true" cssClass="readOnlyTextBox"/>
		</td>
		</tr>
		</table>
		
		
		<g:Grid tableLabel="Container Demand Note Detail"
		fieldNames="demand_note_id,chit_no,eir,container_no,rent_charge"
		columnNames="Demand Note ID,Chit No,EIR,Container No,Rent Charges"
		columnLengths="10,10,10,10,10"
		hyperLinkdField="demand_note_id" 
		primaryKeys="demand_note_id,chit_no"
		actionName="ContainerDemandNoteAction" 
		task="onGridClickForconfirmOrRollback"
		gridID="dtl_grid"
        tableHeightInPx="160"  
		/>

			
		</div>
		
		</div>
		</div>
	
		<table width="100%" align="right">
		<tr >			
			<td width="100%" align="right">			
				<g:MultiEntryButton task="confirm" buttonId="containerOperations.transaction.demandNote.confirm" buttonLabel="Confirm" 
				gridID="dtl_grid"/>
				<g:MultiEntryButton task="rollback" buttonId="containerOperations.transaction.demandNote.rollback" buttonLabel="Rollback" 
				gridID="dtl_grid"/>
			</td>
			
		</tr>
		</table>			
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Demand Note Generation Show Page"
						     task="show" />	          
			</td>
		</tr>
		</table>
		
	</s:form>
	<jsp:include page="/jsp/common/footer.jsp" />
</body>
</html>
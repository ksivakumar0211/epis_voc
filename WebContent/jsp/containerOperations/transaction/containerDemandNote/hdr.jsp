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

		<s:hidden name="task" value="hdrShow" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.bill_date" />
		<s:hidden name="bean.year" />
		<s:hidden name="bean.month" />
		<s:hidden name="bean.process_for" />
		<s:hidden name="bean.availability_of_agent" />
		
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
<!-- 				list="availabilityOfAgentDesc" listKey="key" listValue="value" headerKey="N" /> -->
<!-- 		</td> -->
		</tr>
		</table>
		<table>
		<tr>
		<td colspan="3"><g:Fieldlabel text="Start Date:" /></td>
		
<%-- 		<td><g:Fieldlabel text="Year" isRequired="true" /> --%>
		<td><s:select name="bean.year" label="Year" 
				list="yearDesc" listKey="key" listValue="value" headerKey="N" disabled="true" />
		</td>
		
<%-- 		<td><g:Fieldlabel text="Month" /> --%>

		<td><s:select name="bean.month" label="Month" 
				list="monthDesc" listKey="key" listValue="value" headerKey="01" disabled="true" />
		</td>
		
<%-- 		<td><g:Fieldlabel text="Process For" /> </td> --%>

		<td><s:select name="bean.process_for" label="Process For" 
				list="processForDesc" listKey="key" listValue="value" headerKey="1" disabled="true" />
		</td>
		</tr>
		</table>
		
		<br>
	</s:form>
<%-- 	<g:Grid tableLabel="Container Demand Note Header" --%>
<!-- 		fieldNames="demand_note_id,agentNm,total_no_of_cont,total_rent_charge,grand_total_amt" -->
<!-- 		columnNames="Demand Note ID,Agent,Total Container No,Total Rent Charges,Grand Total Amount" -->
<!-- 		columnLengths="10,10,10,10,10" -->
<!-- 		hyperLinkdField="demand_note_id"  -->
<!-- 		primaryKeys="demand_note_id" -->
<!-- 		actionName="ContainerDemandNoteAction"  -->
<!-- 		task="edit" -->
<!-- 		gridID="header_grid" -->
<!-- 		tableHeightInPx="300" -->
<!-- 		/> -->

		<g:Grid tableLabel="Container Demand Note Header"
		fieldNames="demand_note_id,sical_line_code,lineNm,total_no_of_cont,total_rent_charge,grand_total_amt"
		columnNames="Demand Note ID,Liner,Liner Name,Total Container No,Total Rent Charges,Grand Total Amount"
		columnLengths="10,10,10,10,10,10"
		hyperLinkdField="demand_note_id" 
		primaryKeys="demand_note_id"
		actionName="ContainerDemandNoteAction" 
		task="edit"
		gridID="header_grid"
		tableHeightInPx="300"
		/>
	<jsp:include page="/jsp/common/footer.jsp" />
</body>
</html>
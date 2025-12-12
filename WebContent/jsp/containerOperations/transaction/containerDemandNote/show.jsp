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

		<s:hidden name="task" value="show" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		
	</s:form>
<%-- 	<g:Grid tableLabel="Container Demand Note Header" --%>
<!-- 		fieldNames="demand_note_id,process_id,agentNm,total_no_of_cont,total_rent_charge,grand_total_amt,confirmationFlagDesc" -->
<!-- 		columnNames="Demand Note ID,Period,Agent,Total Container No,Total Rent Charges,Grand Total Amount,Confirm" -->
<!-- 		columnLengths="10,10,20,10,10,10,10" -->
<!-- 		hyperLinkdField="demand_note_id"  -->
<!-- 		primaryKeys="demand_note_id" -->
<!-- 		actionName="ContainerDemandNoteAction"  -->
<!-- 		task="editForShow" -->
<!-- 		tableHeightInPx="300" -->
		
<!-- 		rootSearchActionName="ContainerDemandNoteAction.action" -->
<!-- 		rootSearchActionTask="filteredShow"	 -->
		
<!-- 		conditionalFormatting="confirmationFlagDesc:SEE,Yes,,Green@SEE,Not Confirm,,Red" -->
<!-- 		/> -->
		
		<g:Grid tableLabel="Container Demand Note Header"
		fieldNames="demand_note_id,process_id,sical_line_code,lineNm,total_no_of_cont,total_rent_charge,grand_total_amt,confirmationFlagDesc"
		columnNames="Demand&nbsp;Note ID,Period,Liner,Liner Name,Total Container No,Total&nbsp;Rent&nbsp;Charges,Grand&nbsp;Total Amount,Confirm"
		columnLengths="10,10,10,20,10,10,10,10"
		hyperLinkdField="demand_note_id" 
		primaryKeys="demand_note_id"
		actionName="ContainerDemandNoteAction" 
		task="editForShow"
		tableHeightInPx="300"
		
		rootSearchActionName="ContainerDemandNoteAction.action"
		rootSearchActionTask="filteredShow"	
		
		conditionalFormatting="confirmationFlagDesc:SEE,Yes,,Green@SEE,Not Confirm,,Red"
		/>
		
	<jsp:include page="/jsp/common/footer.jsp" />
</body>
</html>
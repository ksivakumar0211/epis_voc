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
    <br>
    <s:form action="BerthWiseGangAllotmentAction">
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
	</s:form>
	<g:Grid tableLabel="Non Allocated Workers List:"
			detailLinkAccessID="chlp.transaction.berthWiseGangAllotment.show.grid.hyperlink"
	        fieldNames="priority_srl,roll_no,designation_name"
			columnNames="Priority,Roll Number,Designation"
			columnLengths="10,10,10"
			hyperLinkdField="NA" 
			primaryKeys="NA"
			actionName="BerthWiseGangAllotmentAction.action" 
			task="NA" 
			tableHeightInPx="300" 						
			
			rootSearchActionName="BerthWiseGangAllotmentAction.action"
			rootSearchActionTask="showNonAllocatedEmployeeList"
		
	/>

	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
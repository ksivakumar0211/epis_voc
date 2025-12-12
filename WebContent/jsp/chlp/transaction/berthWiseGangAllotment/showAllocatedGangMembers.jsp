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
	<g:Grid tableLabel="Allocated Gang Members List:"
			detailLinkAccessID="chlp.transaction.berthWiseGangAllotment.show.grid.hyperlink"
	        fieldNames="roll_no,desig_id_actual_name"
			columnNames="Roll Number,Designation"
			columnLengths="10,10"
			hyperLinkdField="NA" 
			primaryKeys="NA"
			actionName="BerthWiseGangAllotmentAction.action" 
			task="NA" 
			tableHeightInPx="300" 						
			
			rootSearchActionName="BerthWiseGangAllotmentAction.action"
			rootSearchActionTask="showBerthWiseGangAllotmentList"
		
	/>

	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
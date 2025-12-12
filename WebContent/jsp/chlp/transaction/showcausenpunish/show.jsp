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
        
	<g:Grid tableLabel="Employee Long Leave Details :"
			detailLinkAccessID="chlp.transaction.showcausenpunish.show.grid.hyperlink"
	        fieldNames="employee_roll,absent_from_date_s,absent_to_date_s,isActionTakenDesc"
			columnNames="Employee Number,Absent From Date,Absent To Date,Action Taken"
			columnLengths="20,20,20,20"
			hyperLinkdField="employee_roll" primaryKeys="long_absent_id"
			actionName="CHLPShowcauseNPunishAction.action" task="edit"
			tableHeightInPx="350"
						
			conditionalFormatting="isActionTakenDesc:SEE,Yes,,Green@SEE,No,,Red"
			
			rootSearchActionName="CHLPShowcauseNPunishAction.action"
			rootSearchActionTask="filteredShow" 
			
	/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>

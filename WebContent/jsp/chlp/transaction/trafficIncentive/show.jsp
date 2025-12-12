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
    
    <table width="100%">
	    <tr>
		    <td align="right">
		
			    <s:form action="TrafficIncentiveAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
				
				     					 
		    </td>
	    </tr>
    </table>
			<g:Grid tableLabel="Traffic Incentive:"
					detailLinkAccessID="chlp.transaction.trafficIncentive.show.grid.hyperlink"
			        fieldNames="incentive_date_s,shift,emp_name,datum,incentive_amount"
					columnNames="Incentive Date,Shift,Employee,Datum,Incentive Amount"
					columnLengths="10,10,10,10,10"
					hyperLinkdField="incentive_date_s" 
					primaryKeys="transaction_id,emp_no,shift,cargo_cd,operation_type"
					actionName="TrafficIncentiveAction.action" 
					task="edit" 
					tableHeightInPx="300" 						
					
					rootSearchActionName="TrafficIncentiveAction.action"
					rootSearchActionTask="filteredShow"
			/>

	<g:PopupMessage height="100" width="50" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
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
		
			    <s:form action="CHLPNextDayPriorityAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />
				</s:form>
				<g:QuickLink	linkAccessId="chlp.transaction.nextdaypriority.add" 
			    			  	text="Click here to add new Next Day Priority Roll Call Process" 
				     			task="add" />
				     					 
		    </td>
	    </tr>
    </table>
	<g:Grid tableLabel="Next Day Priority Roster:"
			detailLinkAccessID=""
	        fieldNames="roll_call_date_s,priority_srl,roll_no,designation_name,shift_name,no_of_working_days"
			columnNames="Roll Call Date,Priority Serial,Roll Number,Designation,Shift,No. of Working Days"
			columnLengths="10,12,15,15,12,10"
			hyperLinkdField="" primaryKeys="employee_roll,priority_gen_date,shift_id"
			actionName="CHLPNextDayPriorityAction.action" task="edit"
			tableHeightInPx="300" 						
			rootSearchActionName="CHLPNextDayPriorityAction.action"
			rootSearchActionTask="filteredShow" 
						
	/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>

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
		
			    <s:form action="CHLPYearlyShiftRosterAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />
				</s:form>
				<g:QuickLink	linkAccessId="chlp.transaction.berthWiseGangAllotment.add" 
			    			  	text="Click here to add new Yearly Roster" 
				     			task="add" />
				     					 
		    </td>
	    </tr>
    </table>
			<g:Grid tableLabel="Yearly Roster:"
					detailLinkAccessID="chlp.transaction.berthWiseGangAllotment.show.grid.hyperlink"
			        fieldNames="roll_no,designation_name,current_shift_date_s,shift_name,is_weekly_off_day"
					columnNames="Roll Number,Designation,Current Shift Date,Shift,Weekly off"
					columnLengths="10,10,10,10,10,10"
					hyperLinkdField="NA" 
					primaryKeys="NA"
					actionName="BerthWiseGangAllotmentAction.action" 
					task="edit" 
					tableHeightInPx="300"
					conditionalFormatting="is_weekly_off_day:SEE,Yes,,Green@SEE,No,,Red" 						
										
					rootSearchActionName="CHLPYearlyShiftRosterAction.action"
					rootSearchActionTask="filteredShow"
				
			/>

	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
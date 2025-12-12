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
		
			    <s:form action="ScheduleOfFreePeriodAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.master.scheduleOfFreePeriod.add" text="Click here to add new Schedule Of Free Period" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Schedule Of Free Period:"
		detailLinkAccessID="portOperation.master.scheduleOfFreePeriod.show.grid.hyperlink"
	    fieldNames="freePeriodCargoDesc,cargoDesc,free_period_days,activeDeactiveFlagDesc"
		columnNames="Free Period Cargo,Cargo,Free Period Days,Active"
		columnLengths="10,10,7,7"
		hyperLinkdField="freePeriodCargoDesc" 
		primaryKeys="sor_slab_id"
		actionName="ScheduleOfFreePeriodAction.action" task="edit"
		tableHeightInPx="300"
		
		conditionalFormatting="activeDeactiveFlagDesc:SEE,Yes,,Green@SEE,No,,Red" />
		
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>

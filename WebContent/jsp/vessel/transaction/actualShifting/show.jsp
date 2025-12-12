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
		
			    <s:form action="ActualShiftingAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				
		
			    <!--g:QuickLink linkAccessId="vessel.transaction.actualShifting.add" text="Click here to add new Actual Shifting" 
				     task="add" /-->
				     </s:form>		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Actual Shifting:"
			detailLinkAccessID="vessel.transaction.actualShifting.show.grid.hyperlink"
	        fieldNames="vessel_no,vesselNm,agentNm,vesselTypeNm"
	       	columnNames="Vessel No,Vessel Name,Agent,Vessel Type"
			columnLengths="10,10,10,10"
			hyperLinkdField="vessel_no" 
			primaryKeys="vessel_no,calinv_vcn"
			actionName="ActualShiftingAction.action" 
			task="edit" 
			tableHeightInPx="300" 	
								
			rootSearchActionName="ActualShiftingAction.action"
			rootSearchActionTask="filteredShow"	/>
			
			<!--deleteLinkAccessID="vessel.transaction.berthPlanning.delete"
			deleteLink="BerthPlanningAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Berth Planning"
			deleteLinkConfirmationMsg="Sure To Delete?"
			
	/-->
	<!-- ////expected_date_of_arrival_s,expected_date_of_departure_s,grt,loa_meter"////
	////Expected&nbsp;Date&nbsp;of&nbsp;Arrival,Expected&nbsp;Date&nbsp;of&nbsp;Departure,GRT,LOA////
	////15,15,5,5////
	 -->
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>

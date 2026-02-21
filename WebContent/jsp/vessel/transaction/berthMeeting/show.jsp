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
		
			    <s:form action="BerthMeetingAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				
		
			    <g:QuickLink linkAccessId="vessel.transaction.berthMeeting.add" text="Click here to add new Pilot Requisition" 
				     task="add" />
				     </s:form>		 
		    </td>
	    </tr>
    </table>
    
    <!-- Commented by Soumita as per mail sent on 13-02-2018 -->
	<%-- <g:Grid tableLabel="Berth Meeting:"
			detailLinkAccessID="vessel.transaction.berthMeeting.show.grid.hyperlink"
	        fieldNames="berth_meeting_no,schedule_date_from_s,berth_meeting_amd_no"
	       	columnNames="Meeting&nbsp;No,Meeting&nbsp;Date,Amendment No"
			columnLengths="10,10,5"
			hyperLinkdField="berth_meeting_no" 
			primaryKeys="berth_meeting_no,berth_meeting_amd_no"
			actionName="BerthMeetingAction.action" 
			task="edit" 
			tableHeightInPx="300" 	
								
			rootSearchActionName="BerthMeetingAction.action"
			rootSearchActionTask="filteredShow"	/> --%>
		
		<!-- Added by Soumita as per mail sent on 13-02-2018 -->	
		<g:Grid tableLabel="Pilot Requisition:"
			detailLinkAccessID="vessel.transaction.berthMeeting.show.grid.hyperlink"
	        fieldNames="vessel_no,berth_meeting_no,schedule_date_from_s,berth_meeting_amd_no,status"
	       	columnNames="Vessel&nbsp;No,Pilot&nbsp;Requisition&nbsp;No,Meeting&nbsp;Date,Amendment No,Status"
			columnLengths="10,10,10,5,5"
			hyperLinkdField="vessel_no" 
			primaryKeys="berth_meeting_no,berth_meeting_amd_no"
			actionName="BerthMeetingAction.action" 
			task="edit" 
			tableHeightInPx="300" 	
								
			rootSearchActionName="BerthMeetingAction.action"
			rootSearchActionTask="filteredShow"	/>
			
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>

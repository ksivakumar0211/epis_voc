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
		
			    <s:form action="PreArrivalNotificationAction">
					<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="vessel.transaction.preArrivalNotification.add" text="Click here to add new Bow Type" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
    <g:Grid tableLabel="Pre-Arrival Notification added by this user after his/her last login"
	    detailLinkAccessID="vessel.transaction.preArrivalNotification.show.grid.hyperlink"
	    fieldNames="vessel_no,preArrivalNotiFlagDesc,pre_arrival_notf_date_s,insuranceDocRcvFlagDesc,insurance_doc_receive_date_s"
		columnNames="Vessel No,Pre Arrival Notification,Pre arrival Notification Date,Insurance Document Received,Insurance Document Received Date"
		columnLengths="10,10,10,10,10"
		hyperLinkdField="vessel_no" 
		hyperLinkdField="vessel_no" 
		primaryKeys="vessel_no"
		actionName="PreArrivalNotificationAction.action" 
		task="edit"
		tableHeightInPx="250"
		
		rootSearchActionName="PreArrivalNotificationAction.action"
		rootSearchActionTask="filteredShow"	 
		/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>

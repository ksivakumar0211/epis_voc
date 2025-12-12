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
		
			    <s:form action="CancellationOfRotationNoAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					
					<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.application.cancellationOfRotationNo.add" text="Click here to add new Cancellation Of Rotation No" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>

	<g:Grid tableLabel="Cancellation Of Rotation No:"
			detailLinkAccessID="portOperation.application.cancellationOfRotationNo.show.grid.hyperlink"
	        fieldNames="site_id,rotation_no,rotation_dt_s,cancel_status,cancel_status_date_s,statusFlagDesc"
			columnNames="Site Id,Rotation No,Rotation Date,Cancellation Status,Cancellation Status Date,Status"
			columnLengths="10,10,10,10,10,10"
			hyperLinkdField="site_id" primaryKeys="chsae04_document_number,chsae04_amendment_number,status_flag"
			actionName="CancellationOfRotationNoAction.action" task="edit" 
			tableHeightInPx="160"     
        	
        	
        	conditionalFormatting="statusFlagDesc:SEE,Draft,,Orange@SEE,Submit,,Blue@SEE,Approved,,Green@SEE,Rejected,,Red@SEE,Return,,Brown"
        	
        	deleteLinkAccessID="portOperation.application.cancellationOfRotationNo.delete"
			deleteLink="CancellationOfRotationNoAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to Delete this CancellationOfRotationNo"
			deleteLinkConfirmationMsg="Sure To Delete Parmanently ?"
			
			rootSearchActionName="CancellationOfRotationNoAction.action"
			rootSearchActionTask="filteredShow"	
			
			
	/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>

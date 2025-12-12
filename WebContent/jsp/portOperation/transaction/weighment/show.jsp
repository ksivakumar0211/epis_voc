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
		
			    <s:form action="WeighmentAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.transaction.weighment.add" text="Click here to Add new Weighment" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Weighment : "
		detailLinkAccessID="portOperation.transaction.weighment.show.grid.hyperlink"
	     fieldNames="weighment_no,machine_id,weighment_date_s,empty_vehicle_wt,loaded_vehicle_wt"
		columnNames="Weighment Number,Machine Id,Weighment Date,Empty Vehicle Wt,Loaded Vehicle Wt"
		columnLengths="20,15,20,20,20"
		hyperLinkdField="weighment_no" 
		primaryKeys="weighment_no"
		tableHeightInPx="250"
		actionName="WeighmentAction.action" task="edit"
		
		rootSearchActionName="WeighmentAction.action"
		rootSearchActionTask="filteredShow"	
			
		deleteLinkAccessID="portOperation.transaction.weighment.delete"
		deleteLink="WeighmentAction.action"
		deleteLinkTask="delete"
		deleteLinkToolTip="Click to delete this Record"
		deleteLinkConfirmationMsg="Are you sure to delete?" />
		
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>

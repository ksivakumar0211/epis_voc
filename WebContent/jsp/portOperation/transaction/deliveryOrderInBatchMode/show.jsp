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
		
			    <s:form action="DeliveryOrderInBatchModeAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.transaction.deliveryOrderInBatchMode.add" text="Click here to add new Delivery Order In Batch Mode" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	
	<jsp:include page="/jsp/common/footer.jsp"  />	
	<g:Grid tableLabel="Delivery Order In Batch Mode:"
			detailLinkAccessID="portOperation.transaction.deliveryOrderInBatchMode.show.grid.hyperlink"
	        fieldNames="do_doc_number,cargo_release_id,release_date,ia_ea_no,item_no,do_time,do_issued_to,do_qty,party,vechile_no,"
			columnNames="Document Number,Cargo Release Id,Cargo Release Date,IA EA No.,Item No.,DO Time,DO Issued To,DO Quantity,Agent Name,Vechile No."
			columnLengths="10,11,10,10,8,10,10,8,10,8"
			hyperLinkdField="do_doc_number" primaryKeys="do_doc_number"
			actionName="DeliveryOrderInBatchModeAction.action" task="edit" 
			tableHeightInPx="270" 							
			
							deleteLink="DeliveryOrderInBatchModeAction.action"
							deleteLinkTask="delete"
							deleteLinkToolTip="Click to Delete this Delivery Order In Batch Mode"
							deleteLinkConfirmationMsg="Are you sure to delete this Delivery Order?"
			
			
			rootSearchActionName="DeliveryOrderInBatchModeAction.action"
			rootSearchActionTask="filteredShow"	 
	/>
	
	
	</body>

</html>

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
		
			    <s:form action="AgentDeliveryOrderAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.application.agentDeliveryOrder.add" text="Click here to add new Agent Delivery Order" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
	<g:Grid tableLabel="Agent Delivery Order:"
			detailLinkAccessID="portOperation.application.agentDeliveryOrder.show.grid.hyperlink"
	        fieldNames="agdord_document_number,agdord_ammendment_no,vcn,call_sign_vessel_code,imo_number,statusFlagDesc"
			columnNames="Document Number,Ammendment Number,VCN,Call Sign,IMO Number,Status"
			columnLengths="17,11,10,10,10,12"
			hyperLinkdField="agdord_document_number" primaryKeys="agdord_document_number,agdord_ammendment_no,status_flag"
			actionName="AgentDeliveryOrderAction.action" task="edit" 
			tableHeightInPx="300" 						
			rootSearchActionName="AgentDeliveryOrderAction.action"
			rootSearchActionTask="filteredShow"	 
			
			deleteLinkAccessID="portOperation.application.agentDeliveryOrder.show.delete"
			deleteLink="AgentDeliveryOrderAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Agent Delivery Order"
			deleteLinkConfirmationMsg="Are You Sure To Delete?"
			conditionalFormatting="statusFlagDesc:SEE,Draft,,Orange@SEE,Submit,,Blue"
	/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>

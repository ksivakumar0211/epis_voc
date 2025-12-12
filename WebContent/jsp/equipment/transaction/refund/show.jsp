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
			    <s:form action="RefundAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
				 <g:QuickLink linkAccessId="equipment.transaction.refund.add" text="Click here to add new Refund" 
				     task="add" />	
		    </td>
	    </tr>
    </table>
    	 
	<%-- <g:Grid tableLabel="Refund List:"
			detailLinkAccessID="equipment.transaction.refund.show.grid.hyperlink"
	        fieldNames="refund_no,refund_date_s,endorse_no,endorse_date_s,agentName,tot_refund_amt,tot_refund_ser_tax"
		    columnNames="Refund No,Refund Date,Endorsement No.,Endorsement Date,Agent,Total Refund Amount,Total Service Tax"
			columnLengths="15,15,15,15,15,15,15"
			hyperLinkdField="refund_no" primaryKeys="refund_no"
			actionName="RefundAction.action" task="edit" 
			tableHeightInPx="300" 						
			
			rootSearchActionName="RefundAction.action"
			rootSearchActionTask="filteredShow"				
	/> --%>
	<g:Grid tableLabel="Refund List:"
			detailLinkAccessID="equipment.transaction.refund.show.grid.hyperlink"
	        fieldNames="refund_no,endorse_no,agentName,tot_refund_amt,tot_refund_ser_tax"
		    columnNames="Refund No,Endorsement No.,Agent,Total Refund Amount,Total Service Tax"
			columnLengths="15,15,15,15,15"
			hyperLinkdField="refund_no" primaryKeys="refund_no"
			actionName="RefundAction.action" task="edit" 
			tableHeightInPx="300" 						
			
			rootSearchActionName="RefundAction.action"
			rootSearchActionTask="filteredShow"				
	/>
	
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>

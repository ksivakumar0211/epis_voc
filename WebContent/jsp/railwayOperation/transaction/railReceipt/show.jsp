<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
    <br>
    
    <table width="100%">
    	<tr>
		    <td align="right">
		    
		    <s:form action="RailReceiptAction">
				<s:hidden name="task" value="addSave" />
				<s:hidden name="pk" value="" />
				<s:hidden name="lpk" value="" />
			</s:form>
			
			<g:QuickLink linkAccessId="railwayOperation.transaction.railReceipt.add" text="Click here to add new Rail Receipt" 
				     task="add" />	
				
		    </td>
		</tr>
	</table>
	
	 <g:Grid tableLabel="Rail Receipt:"
			detailLinkAccessID="railwayOperation.transaction.railReceipt.Show.Hyperlink"
	        fieldNames="rr_no,rr_dt_s,rr_recv_dt_s,agentNm,total_chargeable_wt"
			columnNames="Rail Receipt No,Rail Receipt Date,Rail Receipt Receive Date,Agent,Total Chargable Weight"
			columnLengths="10,10,10,10,10"
			hyperLinkdField="rr_no" 
			primaryKeys="rr_no,srl_no"
			actionName="RailReceiptAction.action" task="edit" 
			tableHeightInPx="300" 						
			
			
			rootSearchActionName="RailReceiptAction.action"
			rootSearchActionTask="filteredShow" 
			
			deleteLinkAccessID="railwayOperation.transaction.railReceipt.delete"
			deleteLink="RailReceiptAction"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Record"
			deleteLinkConfirmationMsg="Are you sure to delete?"
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	

</body>
</html>
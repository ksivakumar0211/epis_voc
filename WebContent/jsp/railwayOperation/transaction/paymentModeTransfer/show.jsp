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
			    <s:form action="PaymentModeTransferAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>			
		    </td>
		</tr>
	</table>
	 <g:Grid tableLabel="Payment Mode Transfer:"
			detailLinkAccessID="railwayOperation.transaction.paymentmodetransfer.show.grid.hyperlink"
	        fieldNames="ref_tran_no,ref_assessment_date_s,vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name,edi_amt"
			columnNames="CFS No,CFS Date,Vessel No,Vessel Name,Agent Category,Agent Code,Agent,Amount"
			columnLengths="6,7,6,12,6,6,12,5,15"
			hyperLinkdField="ref_tran_no" primaryKeys="ref_tran_no"
			actionName="PaymentModeTransferAction.action" task="edit" 
			tableHeightInPx="300" 						
			rootSearchActionName="PaymentModeTransferAction.action"
			rootSearchActionTask="filteredShow" 
			
			extraHyperLinks="PaymentModeTransferAction.action,editSave,EDI,Do you want to Transfer Payment Mode from PCS to EDI ?,finance.transaction.edigen.show.grid.hyperlink,Click to Transfer Payment Mode from PCS to EDI||PaymentModeTransferAction.action,editSavePCStoCHDD,Cheque/DD,Do you want to Transfer Payment Mode from PCS to Cheque/DD?,finance.transaction.edigen.show.grid.hyperlink,Click to Transfer Payment Mode from PCS to Cheque/DD"
			extraHyperLinksWidth="5"
			extraHyperLinksColumnConditions="dummyForPayModeTransfer,no||dummyForPayModeTransfer,no"
			
	/> 
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>
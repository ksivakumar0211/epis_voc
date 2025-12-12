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
		
			    <s:form action="PaymentStatusAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.application.paymentStatusApplication.add" text="Click here to Add new Payment Status" task="add" />		 
		    </td>
	    </tr>
    </table>
    <!-- Filter search added by Prosenjit on 17.11.2012,as instructed by Suman da. -->
	<g:Grid tableLabel="Payment Status:"
			detailLinkAccessID="portOperation.application.paymentStatusApplication.show.grid.hyperlink"
	        fieldNames="bill_number,bank_reference_id,bank_transaction_status,bank_transaction_date_s,pd_account_no,service_category,gross_amount,tds_amount,net_amount,statusFlagDesc"
			columnNames="Bill Number,Reference Id,Transaction Status,Bank Transaction Date,Pd Account No,Service Category,Gross Amount,Tds Amount,Net Amount,Status"
			columnLengths="15,15,5,10,15,10,10,10,10,10"
			hyperLinkdField="bill_number" primaryKeys="paysts_document_number,paysts_amendment_number"
			actionName="PaymentStatusAction.action" task="edit"
			tableHeightInPx="270"
			conditionalFormatting="statusFlagDesc:SEE,Draft,,Orange@SEE,Submit,,Blue@SEE,Approved,,Green@SEE,Rejected,,Red@SEE,Return,,Brown"					
						
			rootSearchActionName="PaymentStatusAction.action"
			rootSearchActionTask="filteredShow"									
	/>
	<!-- searchPageResultName="show"	 -->
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>

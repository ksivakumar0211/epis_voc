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
		
			    <s:form action="DailyTransactionSummaryAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					
					<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.application.dailyTransactionSummary.add" text="Click here to add new Daily Transaction Summary" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
	<g:Grid tableLabel="Daily Transaction Summary Detail List:"
	    fieldNames="bank_code,port_code,port_accnt_no,credited_amt,debited_amt,balance_amt,cheque_deposite_not_credite,date_of_trans_s,msg_generation_date_s,msg_generation_time_s,statusFlagDesc"
		columnNames="Bank Code,Port Code,Port Account Number,Credit Amount,Debit Amount,Balance Amount,Cheques Deposited,Date of Transaction,Message Generation Date,Message Generation Time,Status"
		columnLengths="8,5,8,10,10,10,10,10,10,10"
		hyperLinkdField="bank_code" primaryKeys="dlysum_document_number,dlysum_amendment_number,status_flag"
		actionName="DailyTransactionSummaryAction.action" task="edit" 
		tableHeightInPx="300"
        
        conditionalFormatting="statusFlagDesc:SEE,Draft,,Orange@SEE,Submit,,Blue@SEE,Approved,,Green@SEE,Rejected,,Red@SEE,Return,,Brown"
        
        deleteLinkAccessID="portOperation.application.dailyTransactionSummary.show.delete"
		deleteLink="DailyTransactionSummaryAction.action"
		deleteLinkTask="delete"
		deleteLinkToolTip="Click to Delete this Daily Transaction Summary Details"
		deleteLinkConfirmationMsg="Sure To Delete Parmanently ?"
		
		rootSearchActionName="DailyTransactionSummaryAction.action"
		rootSearchActionTask="filteredShow"	
		
		/>	
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>

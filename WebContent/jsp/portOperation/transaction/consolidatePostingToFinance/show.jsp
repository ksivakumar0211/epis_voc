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
		
			    <s:form action="ConsolidatePostingToFinanceAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" /> 
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.transaction.consolidatePostingToFinance.add" text="Click here to add new Consolidate Posting To Finance" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Consolidate Posting To Finance:"
			detailLinkAccessID="portOperation.transaction.consolidatePostingToFinance.show.grid.hyperlink"
	        fieldNames="reference_no,reference_dt,reference_amt,reference_st,reference_edu_cess,reference_h_edu_cess,reference_tds,reference_tot_amt,agent_customer_name,statusFlagDesc"
			columnNames="Reference No,Reference Date,Amount,Service Tax,Educational Cess,Higher Educational Cess,TDS,Total Amount,Agent/Customer Name,Status"
			columnLengths="10,10,10,10,10,10,10,10,15,5"
			hyperLinkdField="reference_no" primaryKeys="reference_no"
			actionName="ConsolidatePostingToFinanceAction.action" task="edit" 
			tableHeightInPx="360"
						
			deleteLinkAccessID="portOperation.transaction.consolidatePostingToFinance.show.delete"
			deleteLink="ConsolidatePostingToFinanceAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Consolidate Posting To Finance"
			deleteLinkConfirmationMsg="Are you sure to delete?"
			deleteLinkConditionColumnName="status_flag"
			deleteLinkConditionColumnValue="S"
			
			conditionalFormatting="statusFlagDesc:SEE,Draft,,Orange@SEE,Submit,,Blue"
			
			rootSearchActionName="ConsolidatePostingToFinanceAction.action"
			rootSearchActionTask="filteredShow"		
	/>
	<g:PopupMessage height="100" width="50" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>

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
		    
		    <s:form action="PcsPdAccountAction">
				<s:hidden name="task" value="addSave" />
				<s:hidden name="pk" value="" />
				<s:hidden name="lpk" value="" />
			</s:form>
			
		    </td>
		</tr>
	</table>
	
	 <g:Grid tableLabel="PCS/PD Account:"
			detailLinkAccessID="railwayOperation.transaction.pcs/pdAccount.show.grid.hyperlink"
	        fieldNames="ref_cfs_no,bill_to_party_desc,ref_endorsement_no,ref_refund_no,ref_assess_tot_amt,ref_actual_tot_amt,ref_refund_tot_amt"
			columnNames="CFS No.,Agent,Endorsement No.,Refund No.,Assessment Amount,Endorsement Amount,Refund Amount"
			columnLengths="15,20,15,15,10,10,10"
			hyperLinkdField="ref_cfs_no" primaryKeys="transaction_no"
			actionName="PcsPdAccountAction.action" task="edit" 
			tableHeightInPx="300" 						
			rootSearchActionName="PcsPdAccountAction.action"
			rootSearchActionTask="filteredShow" 
			
	/> 
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	

</body>
</html>
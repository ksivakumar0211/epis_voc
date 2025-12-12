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
		    
		    <s:form action="PaymentClearanceAction">
				<s:hidden name="task" value="addSave" />
				<s:hidden name="pk" value="" />
				<s:hidden name="lpk" value="" />
			</s:form>
			
		    </td>
		</tr>
	</table>
		
	 <g:Grid tableLabel="Payment Clearance:"
			detailLinkAccessID="railwayOperation.transaction.paymentclearance.show.grid.hyperlink"
	        fieldNames="ref_tran_no,ref_assessment_date_s,vessel_no,vessel_name,agent_category,agent_customer_id,agent_customer_name,edi_amt,payment_realised_flag,payment_realised_on_s,ref_assess_inst_no,ref_assess_inst_date_s,paymentModeDesc,remarks,msg_file_name"
			columnNames="CFS/Refund No,CFS/Refund Date,Vessel No,Vessel Name,Agent Category,Agent Code,Agent,Amount,Payment Status,Payment Date,Payment Ref.No,Ref.Date,Payment Mode,Remarks,File"
			columnLengths="10,11,6,12,4,8,20,6,4,8,4,12,12,12,10,20"
			hyperLinkdField="ref_tran_no" primaryKeys="ref_tran_no,paymentModeDesc,remarks,msg_file_name"
			actionName="PaymentClearanceAction.action" task="edit" 
			tableHeightInPx="400" 						
			rootSearchActionName="PaymentClearanceAction.action"
			rootSearchActionTask="filteredShow" 
			conditionalFormatting="payment_realised_flag:SEE,Yes,,Green@SEE,No,,Red"
			
	/> 
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	

</body>
</html>
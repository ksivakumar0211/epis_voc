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
		    
		    <s:form action="BillGenerationAction">
				<s:hidden name="task" value="addSave" />
				<s:hidden name="pk" value="" />
				<s:hidden name="lpk" value="" />
			</s:form>
			
		    </td>
		</tr>
	</table>
	
	 <g:Grid tableLabel="Bill Generation:"
			detailLinkAccessID=""
	        fieldNames="ref_endorsement_no,vessel_no,vessel_name,bill_to_party_id,bill_to_party_desc,ref_actual_tot_amt,ref_refund_tot_amt"
			columnNames="Endorsement No.,Vessel No,Vessel Name,Agent Code,Agent,Bill Amount,Refund Amount"
			columnLengths="10,10,18,10,18,10,10"
			hyperLinkdField="ref_endorsement_no" 
			primaryKeys="transaction_no"
			actionName="BillGenerationAction.action" 
			task="edit" 
			tableHeightInPx="300" 						
			rootSearchActionName="BillGenerationAction.action"
			rootSearchActionTask="filteredShow" 
			
	/> 
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	

</body>
</html>
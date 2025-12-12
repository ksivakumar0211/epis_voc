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
		
			    <s:form action="PortEndorsementAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
				<g:QuickLink linkAccessId="portOperation.transaction.endorsement.add" 
			    			 text="Click here to add new Port Endorsement" 
				     		 task="add" />
				     					 
		    </td>
	    </tr>
    </table>
	<g:Grid tableLabel="Endorsement:"
			detailLinkAccessID="portOperation.transaction.endorsement.show.grid.hyperlink"
	        fieldNames="endorsement_no,endorsement_date_s,vcn,ia_ea_no,service_name,tot_endorse_amount,tot_service_tax_en,tot_tds_amt_en,net_endorse_amount,tot_assessment_amount,tot_service_tax_ass,tot_tds_amt_en_ass,tot_refund_amt,status_flag_desc"
			columnNames="Endorsement No,Endorsement Date,VCN,IA/EA No,Service,Total Endorsement Amount,Total Service Tax,Total TDS Amount,Net Endorsement Amount,Total Assessment Amount,Total Assessment Service Tax,Total Refund Amount,Status"
			columnLengths="12,8,10,5,5,8,10,5,10,5,5,5,5,5"
			hyperLinkdField="endorsement_no" 
			primaryKeys="endorsement_no,status_flag"
			actionName="PortEndorsementAction.action" 
			task="edit" 
			tableHeightInPx="300" 						
			
			rootSearchActionName="PortEndorsementAction.action"
			rootSearchActionTask="filteredShow"
			
			deleteLinkAccessID="portOperation.transaction.endorsement.delete"
			deleteLink="PortEndorsementAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Record"
			deleteLinkConfirmationMsg="Are you sure to delete?"
	/>

	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
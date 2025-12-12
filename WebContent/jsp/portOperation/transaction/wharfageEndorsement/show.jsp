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
		
			    <s:form action="WharfageEndorsementAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.transaction.wharfageEndorsement.add" text="Click here to add new Wharfage Endorsement" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
	<g:Grid tableLabel="Wharfage Endorsement:"
			detailLinkAccessID="portOperation.transaction.wharfageEndorsement.show.grid.hyperlink"
	        fieldNames="ref_endorsement_no,ref_endorsement_date_s,vessel_no,vessel_name,ref_assess_tot_amt,ref_actual_tot_amt,ref_refund_tot_amt,agent_customer_name,cargo,bill_no"
			columnNames="Endorsement No.,Endorsement Date,Vessel No,Vessel Name,Assess Total Amount,Actual Total Amount,Refund Total Amount,Agent,Cargo,Bill No"
			columnLengths="10,10,10,20,10,10,10,20,20,15"
			hyperLinkdField="ref_endorsement_no" 
			primaryKeys="ref_endorsement_no"
			actionName="WharfageEndorsementAction.action" 
			task="edit" 
			tableHeightInPx="300" 						
			rootSearchActionName="WharfageEndorsementAction.action"
			rootSearchActionTask="filteredShow"	 
			
			deleteLinkAccessID="portOperation.transaction.wharfageEndorsement.show.delete"
			deleteLink="WharfageEndorsementAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Wharfage Endorsement"
			deleteLinkConfirmationMsg="Are you sure to delete?"	
			
			
			extraHyperLinks="WharfageEndorsementAction.action,billGenerate,Generate Report,Do you want to Generate Report?,portOperation.transaction.wharfageEndorsement.show.grid.hyperlink,Click to Generate Report"
			extraHyperLinksWidth="7"
			extraHyperLinksColumnConditions="status_flag_desc,Draft"	
	/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>

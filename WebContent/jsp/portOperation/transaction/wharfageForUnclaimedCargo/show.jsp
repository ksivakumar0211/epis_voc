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
		
			    <s:form action="WharfageForUnclaimedCargoAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.transaction.wharfageForUnclaimedCargo.add" text="Click here to add new Wharfage For Unclaimed Cargo" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
	<g:Grid tableLabel="Wharfage For Unclaimed Cargo:"
			detailLinkAccessID="portOperation.transaction.wharfageForUnclaimedCargo.show.grid.hyperlink"
	        fieldNames="ref_endorsement_no,ref_endorsement_date_s,ref_assess_tot_amt,ref_actual_tot_amt,ref_refund_tot_amt,status_flag_desc"
			columnNames="Endorsement Number,Endorsement Date,Assess Total Amount,Actual Total Amount,Refund Total Amount,Status"
			columnLengths="15,15,15,15,15,15"
			hyperLinkdField="ref_endorsement_no" primaryKeys="ref_endorsement_no"
			actionName="WharfageForUnclaimedCargoAction.action" task="edit" 
			tableHeightInPx="300" 						
			rootSearchActionName="WharfageForUnclaimedCargoAction.action"
			rootSearchActionTask="filteredShow"	 
			
			deleteLinkAccessID="portOperation.transaction.wharfageForUnclaimedCargo.show.delete"
			deleteLink="WharfageForUnclaimedCargoAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Wharfage For Unclaimed Cargo"
			deleteLinkConfirmationMsg="Are you sure to delete?"	
			conditionalFormatting="status_flag_desc:SEE,Draft,,Orange@SEE,Submit,,Blue"		
	/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>

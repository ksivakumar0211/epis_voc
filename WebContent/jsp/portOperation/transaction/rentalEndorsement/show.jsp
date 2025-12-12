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
		    <td align="left">
				<s:form action="RentalEndorsementAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
				<g:QuickLink linkAccessId="portOperation.application.importExportApplication.add" 
			    			  	text="Click here to Add new Rent Vacation" 
				     			task="add" />
		  	</td>
	    </tr>
    </table>
    <!--  Commented by Soumita on 28.05.2013 as per spec sent on 28.05.2013  -->
			<%-- <g:Grid tableLabel="Rent Vacation :"
					detailLinkAccessID="portOperation.transaction.rentalEndorsement.show.grid.hyperlink"
			        fieldNames="ref_endorsement_no,vessel_no,vessel_name,agent_customer_name"
					columnNames="Endorsement No,Vessel No,Vessel Name,Agent/Customer"
					columnLengths="10,10,10,15,10,10"
					hyperLinkdField="ref_endorsement_no" 
					primaryKeys="ref_endorsement_no,status_flag,appl_no"
					actionName="RentalEndorsementAction.action" 
					task="edit" 
					tableHeightInPx="270" 						
					
					
					rootSearchActionName="RentalEndorsementAction.action"
					rootSearchActionTask="filteredShow"
					
					extraHyperLinks="RentalEndorsementAction.action,billGenerate,Bill Generate,Do you want to Generate Bill?,portOperation.transaction.rentalEndorsement.show.grid.hyperlink,Click to Generate Bill"
					extraHyperLinksWidth="7"
					extraHyperLinksColumnConditions="status_flag,D"
					
					deleteLinkAccessID="portOperation.transaction.rentalEndorsement.delete"
					deleteLink="RentalEndorsementAction.action"
					deleteLinkTask="delete"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
					
					/> --%>
			<!-- Added by Soumita on 28.05.2013 as per spec sent on 28.05.2013  -->		
				<g:Grid tableLabel="Rent Vacation :"
					detailLinkAccessID="portOperation.transaction.rentalEndorsement.show.grid.hyperlink"
			        fieldNames="appl_no,ref_endorsement_no,vacation_date_s,allotment_order_date,agent_customer_name,category,plot,vacationStatusDesc,ref_refund_no,ref_refund_tot_amt,msg_file_name"
					columnNames="Allotment Order No,Vacation No.,Vacation Date,Allotment Order Date,Agent,Category,Plot No.,Status,Refund Order No.,Refund Amt.,Msg File Name"
					columnLengths="13,13,9,9,13,13,10,7,10,7,10"
					hyperLinkdField="appl_no" 
					primaryKeys="ref_endorsement_no,status_flag,appl_no"
					actionName="RentalEndorsementAction.action" 
					task="edit" 
					tableHeightInPx="270" 						
					conditionalFormatting="statusDesc:SEE,Draft,,Orange@SEE,Submit,,Blue"	
					
					rootSearchActionName="RentalEndorsementAction.action"
					rootSearchActionTask="filteredShow"
					
					extraHyperLinks="RentalEndorsementAction.action,billGenerate,Vacation Report,Do you want to see Vacation Report?,portOperation.transaction.rentalEndorsement.show.grid.hyperlink,Click to see Vacation Report"
					extraHyperLinksWidth="7"
					extraHyperLinksColumnConditions="status_flag,D"
					
					deleteLinkAccessID="portOperation.transaction.rentalEndorsement.delete"
					deleteLink="RentalEndorsementAction.action"
					deleteLinkTask="delete"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
					
					/>

	<g:PopupMessage height="100" width="50" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
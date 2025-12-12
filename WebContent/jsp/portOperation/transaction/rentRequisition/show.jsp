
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
		
			    <s:form action="RentRequisitionAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
					
					<s:hidden name="bean.rent_req_amend_no" />
					<s:hidden name="bean.status_flag" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.transaction.rentRequisition.add" text="Click here to Add new Rent Requisition" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    <!-- fieldNames="application_no,application_date_s,party_code,vcn,rent_start_date_s,rent_end_date_s,no_of_periods,statusFlagDesc"
			columnNames="Application No,Application Date,Party Code,VCN,Rent Start Date,Rent End Date,No Of Periods,Status" -->
	<g:Grid tableLabel="Rent Requisition :"
			detailLinkAccessID="portOperation.transaction.rentRequisition.show.grid.hyperlink"
	        fieldNames="rent_req_document_no,application_date_s,agent_nm,rent_start_date,location_name,rentBasisDesc,requested_area,allotment_order_no"
			columnNames="Rent Request No,Request Date,Agent,Required For,Location,Rent Basis,Area,Allotment Order No"
			columnLengths="10,9,15,10,15,10,10,10"
			hyperLinkdField="rent_req_document_no" 
			primaryKeys="rent_req_document_no,rent_req_amend_no,status_flag"
			actionName="RentRequisitionAction.action" 
			task="edit" 
			tableHeightInPx="280"		
						
			rootSearchActionName="RentRequisitionAction.action"
			rootSearchActionTask="filteredShow"	
			
			extraHyperLinks="RentRequisitionAction.action,reportGenerate,Generate Report,Do you want to Generate Report?,portOperation.transaction.rentRequisition.show.grid.hyperlink,Click to Generate Report"
			extraHyperLinksWidth="7"
			extraHyperLinksColumnConditions="status_flag,D"	
			
			/>
					
<!-- 			deleteLinkAccessID="portOperation.transaction.rentRequisition.delete" -->
<!-- 			deleteLink="RentRequisitionAction.action" -->
<!-- 			deleteLinkTask="delete" -->
<!-- 			deleteLinkToolTip="Click to delete this Rent Requisition" -->
<!-- 			deleteLinkConfirmationMsg="Sure To Delete this Rent Requisition?" -->
			
			
			
			<!-- extraHyperLinksColumnConditions="rent_req_document_no,K"
				modified on 26.01.2013 by Prosenjit Dutta -->
			
<g:PopupMessage height="100" width="40" top="70" left="140"/> 
<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>

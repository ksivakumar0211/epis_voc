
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
		
			    <s:form action="RentRequisitionApprovalAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
				</s:form>
		
			    <%-- <g:QuickLink linkAccessId="portOperation.transaction.rentRequisition.add" text="Click here to Add new Rent Requisition" 
				     task="add" />		  --%>
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Rent Requisition Approval :"
			detailLinkAccessID="portOperation.transaction.rentRequisitionApproval.show.grid.hyperlink"
			fieldNames="application_no,application_date_s,agent_nm,vessel_name,rent_start_date_s,no_of_periods,user_name,statusFlagDesc"
			columnNames="Application No,Application Date,Party,VCN,Rent Start Date,No Of Periods,Routed To,Status"
			columnLengths="8,10,10,10,10,10,10,10"
	        hyperLinkdField="application_no" primaryKeys="rent_req_document_no,rent_req_amend_no,status_flag"
			actionName="RentRequisitionApprovalAction.action" task="edit" 
			tableHeightInPx="280"			
			conditionalFormatting="statusFlagDesc:SEE,Draft,,Orange@SEE,Submit,,Blue@SEE,Approved,,Green@SEE,Rejected,,Red@SEE,Return,,Brown"	
									
			rootSearchActionName="RentRequisitionApprovalAction.action"
			rootSearchActionTask="filteredShow"	
			/>
			
<g:PopupMessage height="100" width="40" top="70" left="140"/> 
<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>

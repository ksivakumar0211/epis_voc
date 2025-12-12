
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
		
			    <s:form action="RentVacationOrderGenerationAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
				</s:form>
		
			    <%-- <g:QuickLink linkAccessId="portOperation.transaction.rentVacationApproval.add" text="Click here to Add new Rent Vacation Approval" 
				     task="add" />	 --%>	 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Rent Vacation Order Generation :"
			detailLinkAccessID="portOperation.transaction.rentVacationOrderGeneration.show.grid.hyperlink"
	        fieldNames="allotment_order_no,allotment_order_date,application_no,application_date,applicant_name,party_name,vacation_reason,vacation_order_no,vacation_on,statusFlagDesc"
			columnNames="Allotment Order No,Allotment Order Date,Applicant No,Application Date,Applicant Name,Party Name,Vacation Reason,Vacation Order No,Vacation On,Status"
			columnLengths="10,10,10,10,10,10,10,10,10,10"
			hyperLinkdField="allotment_order_no" primaryKeys="rent_vac_document_no,rent_vac_amend_no,status_flag"
			actionName="RentVacationOrderGenerationAction.action" task="edit" 
			tableHeightInPx="280"			
			conditionalFormatting="statusFlagDesc:SEE,Draft,,Orange@SEE,Submit,,Blue@SEE,Approved,,Green@SEE,Rejected,,Red@SEE,Return,,Brown"
			
			rootSearchActionName="RentVacationOrderGenerationAction.action"
			rootSearchActionTask="filteredShow"	
			/>
			
<g:PopupMessage height="100" width="40" top="70" left="140"/> 
<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>

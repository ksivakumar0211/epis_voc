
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
		
			    <s:form action="LicenseRenewalAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <!--<g:QuickLink linkAccessId="portOperation.transaction.licenseApplication.add" text="Click here to Add new License Application" 
				     task="add" />	-->	 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="License Renewal:"
			detailLinkAccessID="portOperation.transaction.licenseRenewal.show.grid.hyperlink"
	        fieldNames="application_number,application_date_s,applicant_name,license_category,license_type,party,license_area_id,operation,valid_from_s,valid_till_s,license_card_number,status_flag"
			columnNames="Application Number,Application Date,Applicant Name,License Category,License Type,Party,License Area,Operation,Valid From,Valid Till,License Card Number,Status"
			columnLengths="8,8,8,8,8,8,9,8,8,8,10,6"
			hyperLinkdField="application_number" primaryKeys="license_document_number,license_amendment_number"
			actionName="LicenseRenewalAction.action" task="edit" 
			tableHeightInPx="280"			
			conditionalFormatting="status_flag:SEE,Draft,,Orange@SEE,Submit,,Green"	
			
			rootSearchActionName="LicenseRenewalAction.action"
			rootSearchActionTask="filteredShow"	
			/>						
			<!-- deleteLinkAccessID="portOperation.transaction.licenseApplication.show.delete"
			deleteLink="LicenseApplicationAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this License Application"
			deleteLinkConfirmationMsg="Sure To Delete this License Application?"
			
												
			searchPageResultName="show"
			 -->
			
<g:PopupMessage height="100" width="40" top="70" left="140"/> 
<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>

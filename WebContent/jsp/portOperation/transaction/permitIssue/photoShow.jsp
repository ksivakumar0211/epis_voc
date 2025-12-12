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
		
			    <s:form action="PermitIssueAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
					
				</s:form>
		
			   <%--  <g:QuickLink linkAccessId="portOperation.transaction.permitApplication.add" text="Click here to add new Permit Application" 
				     task="add" />	 --%>	 
		    </td>
	    </tr>
    </table>
	<%-- <g:Grid tableLabel="Permit Issue:"
			detailLinkAccessID="portOperation.transaction.PermitIssue.show.grid.hyperlink"
	        fieldNames="application_number,application_date_s,applicant_name,permit_category,permit_type,operation,permit_area_id,valid_from_s,valid_till_s,statusFlagDesc"
			columnNames="Application Number,Application Date,Applicant Name,Permit Category,Permit Type ID,Operation Code,Permit Area ID,Valid From,Valid Till,Status"
			columnLengths="10,10,10,10,10,10,10,10,10,10"
			hyperLinkdField="application_number" primaryKeys="permit_document_number,permit_amendment_number,status_flag"
			actionName="PermitIssueAction.action" task="edit" 
			tableHeightInPx="300" 	
								
			rootSearchActionName="PermitIssueAction.action"
			rootSearchActionTask="filteredShow"	 
			
			deleteLinkAccessID="portOperation.transaction.permitIssue.show.delete"
			deleteLink="PermitIssueAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Permit Issue"
			deleteLinkConfirmationMsg="Sure To Delete?"
			conditionalFormatting="statusFlagDesc:SEE,Draft,,Orange@SEE,Submit,,Blue"
	/> --%>
	
		<%-- <g:Grid tableLabel="Permit Issue:"
			detailLinkAccessID="portOperation.transaction.PermitIssue.show.grid.hyperlink"
	        fieldNames="issue_number,issue_date,reference_doc_number,application_number,application_date,pass_type,card_number"
			columnNames="Issue Number,Issue Date,Reference Document Number,Application Number,Application Date,Pass Type,Card Number"
			columnLengths="10,10,10,10,10,10,10,10,10,10"
			hyperLinkdField="issue_number" primaryKeys="issue_number"
			actionName="PermitIssueAction.action" task="edit" 
			tableHeightInPx="300" 	
								
			rootSearchActionName="PermitIssueAction.action"
			rootSearchActionTask="filteredShow1"	 
			
			deleteLinkAccessID="portOperation.transaction.permitIssue.show.delete"
			deleteLink="PermitIssueAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Permit Issue"
			deleteLinkConfirmationMsg="Sure To Delete?"
			conditionalFormatting="statusFlagDesc:SEE,Draft,,Orange@SEE,Submit,,Blue"
	/>
	 --%>
	 
<%-- 	 <g:Grid tableLabel="Permit Issue:"
			detailLinkAccessID="portOperation.transaction.PermitIssue.show.grid.hyperlink"
	        fieldNames="card_number,issue_date,reference_doc_number,application_number,application_date,pass_type"
			columnNames="Card Number,Issue Date,Reference Document Number,Application Number,Application Date,Pass Type"
			columnLengths="10,10,10,10,10,10,10,10,10,10"
			hyperLinkdField="card_number" primaryKeys="issue_number"
			actionName="PermitIssueAction.action" task="detail" 
			tableHeightInPx="300" 	
								
			rootSearchActionName="PermitIssueAction.action"
			rootSearchActionTask="filteredShow1"	 
			
			deleteLinkAccessID="portOperation.transaction.permitIssue.show.delete"
			deleteLink="PermitIssueAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Permit Issue"
			deleteLinkConfirmationMsg="Sure To Delete?"
			conditionalFormatting="statusFlagDesc:SEE,Draft,,Orange@SEE,Submit,,Blue"
	/>
	 --%>
	<!-- issue_number,issue_date,reference_doc_number,application_number,application_date,pass_type,card_number -->
<!-- 	 
detailLinkAccessID="portOperation.transaction.PermitIssue.photoShow.grid.hyperlink" -->
		 <g:Grid tableLabel="Permit Issue:"
			detailLinkAccessID="portOperation.transaction.PermitIssue.photoShow.grid.hyperlink"		
	        fieldNames="application_number,card_number,issue_date,pass_type,permit_category,applicant_name,organization_name,permit_area"
			columnNames="Application Number,Card Number,Issue Date,Pass Type,Permit Category,Applicant Name,Organization Name,Permit Area"
			columnLengths="10,10,10,10,10,10,10,10,10,10"
			hyperLinkdField="application_number" primaryKeys="application_number"
			actionName="PermitIssueAction.action" task="detail" 
			tableHeightInPx="300" 	
								
			rootSearchActionName="PermitIssueAction.action"
			rootSearchActionTask="filteredShow1"	 
			
			
	/>
	<%-- deleteLinkAccessID="portOperation.transaction.permitIssue.show.delete"
			deleteLink="PermitIssueAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Permit Issue"
			deleteLinkConfirmationMsg="Sure To Delete?"
			conditionalFormatting="statusFlagDesc:SEE,Draft,,Orange@SEE,Submit,,Blue" --%>
	<!-- issue_number,photo_file,card_number,issue_date,pass_type,permit_category,application_number,applicant_name,organization_name,permit_area,permit_assess_number -->
		
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>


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
		
			    <s:form action="LicenseApplicationAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.transaction.licenseApplication.add" text="Click here to Add new License Application" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="License Application :"
			detailLinkAccessID="portOperation.transaction.licenseApplication.show.grid.hyperlink"
	        fieldNames="application_number,application_date_s,applicant_name,license_category,license_type,party,license_area_id,operation,valid_from_s,valid_till_s,status_flag"
			columnNames="Application Number,Application Date,Applicant Name,License Category,License Type,Party,License Area,Operation,Valid From,Valid Till,Status"
			columnLengths="8,8,9,8,8,8,11,8,8,8,6"
			hyperLinkdField="application_number" primaryKeys="license_document_number,license_amendment_number,status_flag"
			actionName="LicenseApplicationAction.action" task="edit" 
			tableHeightInPx="280"			
			conditionalFormatting="status_flag:SEE,Draft,,Orange@SEE,Submit,,Blue"	
			
			rootSearchActionName="LicenseApplicationAction.action"
			rootSearchActionTask="filteredShow"	
			
			extraHyperLinks="LicenseApplicationAction.action,openReport,Print Report,Do you want to Print Report?,portOperation.transaction.licenseApplication.show.grid.hyperlink,Click to Print Report"
			extraHyperLinksWidth="7"
			extraHyperLinksColumnConditions="status_flag,K"	
		
									
			deleteLinkAccessID="portOperation.transaction.licenseApplication.show.delete"
			deleteLink="LicenseApplicationAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this License Application"
			deleteLinkConfirmationMsg="Are you sure to Delete this License?"
			/>
			
			<!-- 						
			searchPageResultName="show"
			 -->
			
<g:PopupMessage height="100" width="40" top="70" left="140"/> 
<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>

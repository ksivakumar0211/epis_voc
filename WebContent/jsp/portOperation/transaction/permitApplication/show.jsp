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
		
			    <s:form action="PermitApplicationAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.transaction.permitApplication.add" text="Click here to add new Permit Application" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
	<g:Grid tableLabel="Permit Application:"
			detailLinkAccessID="portOperation.transaction.permitApplication.show.grid.hyperlink"
	        fieldNames="application_number,application_date_s,applicant_name,permit_category,permit_type,operation,permit_area_id,valid_from_s,valid_till_s,statusFlagDesc"
			columnNames="Application Number,Application Date,Applicant Name,Permit Category,Permit Type,Operation Code,Permit Area,Valid From,Valid Till,Status"
			columnLengths="10,10,10,10,10,10,10,10,10,10"
			hyperLinkdField="application_number" primaryKeys="permit_document_number,permit_amendment_number,status_flag"
			actionName="PermitApplicationAction.action" task="edit" 
			tableHeightInPx="300" 						
			rootSearchActionName="PermitApplicationAction.action"
			rootSearchActionTask="filteredShow"	 
			
			extraHyperLinks="PermitApplicationAction.action,billGenerate,Print Report,Do you want to Generate Bill?,portOperation.transaction.surveyReport.show.grid.hyperlink,Click to Print Report"
			extraHyperLinksWidth="7"
			extraHyperLinksColumnConditions="statusFlagDesc,no"	
			
			deleteLinkAccessID="portOperation.transaction.permitApplication.show.delete"
			deleteLink="PermitApplicationAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Permit Application"
			deleteLinkConfirmationMsg="Are you sure to delete?"
			conditionalFormatting="statusFlagDesc:SEE,Draft,,Orange@SEE,Submit,,Blue"
	/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>

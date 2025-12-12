<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">

</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
    <br>
    
    <table width="100%">
	    <tr>
		    <td align="right">
		
			    <s:form action="TransshipmentPermitApplicationAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.application.transshipmentPermitApplication.add" text="Click Here to Add New Transshipment Permit Approval Apllication" 
				     task="add" />		 
		    </td>
	    </tr>
    </table><g:Grid tableLabel="Transshipment Permit Apllication:"
			detailLinkAccessID="portOperation.application.transshipmentPermitApplication.show.grid.hyperlink"
	        fieldNames="smtp_no,smtp_date_s,igm_no,igm_date_s,cargo_description,container_no,statusFlagDesc"
			columnNames="SMTP No,SMTP Date,IGM No,IGM Dt,Cargo Description,Container No,Status"
			columnLengths="12,11,10,10,20,15,12,8"
			hyperLinkdField="smtp_no" primaryKeys="chpoi13_document_number,chpoi13_amendment_number,status_flag"
			actionName="TransshipmentPermitApplicationAction.action" task="edit" 
			tableHeightInPx="300" 						
			conditionalFormatting="statusFlagDesc:SEE,Draft,,Orange@SEE,Submit,,Green"	
			
			rootSearchActionName="TransshipmentPermitApplicationAction.action"
			rootSearchActionTask="filteredShow"
				
			deleteLinkAccessID="portOperation.application.transshipmentPermitApplication.show.delete"
			deleteLink="TransshipmentPermitApplicationAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to Delete this Transshipment Permit Approval Application"
			deleteLinkConfirmationMsg="Are You Sure To Delete?"				
		/>
	
		<!-- searchPageResultName="show" -->
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	

</body>

</html>

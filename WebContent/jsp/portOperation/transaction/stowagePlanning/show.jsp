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
		
			    <s:form action="StowagePlanningAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		 	<g:QuickLink linkAccessId="portOperation.transaction.stowagePlanning.add" text="Click here to add new Stowage Planning" 
				     task="add" />	
		    </td>
	    </tr>
    </table>
	
	<g:Grid tableLabel="Stowage Planning:"
	    detailLinkAccessID="portOperation.transaction.stowagePlanning.show.grid.hyperlink"
	    fieldNames="vcn,imo_no,call_sign_vessel_code,voyage_number,statusFlagDesc"
		columnNames="VCN,IMO Number,Call Sign/Vessel Code,Voyage Number,Status"
		columnLengths="20,20,20,20,10"
		hyperLinkdField="vcn" 
		primaryKeys="stopln_document_number,stopln_amendment_number,status_flag" 
		actionName="StowagePlanningAction.action" 
		task="edit" 
		tableHeightInPx="300" 
		        
        deleteLinkAccessID="portOperation.transaction.stowagePlanning.show.delete"
		deleteLink="StowagePlanningAction.action"
		deleteLinkTask="delete"
		deleteLinkToolTip="Click to Delete this Stowage Planning Details"
		deleteLinkConfirmationMsg="Sure To Delete Parmanently ?"	
		
		rootSearchActionName="StowagePlanningAction.action"
		rootSearchActionTask="filteredShow"		
		/>	
		
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	

</body>
</html>
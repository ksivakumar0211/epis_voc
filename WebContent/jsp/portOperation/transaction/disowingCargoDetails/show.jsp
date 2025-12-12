<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
    <br>
    
    <table width="100%">
	    <tr>
		    <td align="right">
		
			    <s:form action="DisowingCargoDetailsAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		 
		 <g:QuickLink linkAccessId="cargoOperation.transaction.disowingCargoDetails.add" text="Click here to add new Disowning Cargo Details" 
				     task="add" />	
		    </td>
	    </tr>
    </table>
	
	<g:Grid tableLabel="Disowning Cargo Details"
	    detailLinkAccessID="cargoOperation.transaction.disowingCargoDetails.show.grid.hyperlink"
	    fieldNames="unclaim_no,allotment_no,consignee,vessel_no"
		columnNames="Unclaim No.,Allotment No.,Consignee,Vessel No."
		columnLengths="20,20,20,20"
		hyperLinkdField="unclaim_no" 
		primaryKeys="unclaim_no" 
		actionName="DisowingCargoDetailsAction.action" 
		task="edit" 
		tableHeightInPx="300" 
		
		deleteLinkAccessID="cargoOperation.transaction.disowingCargoDetails.delete"
		deleteLink="DisowingCargoDetailsAction.action"
		deleteLinkTask="delete"
		deleteLinkToolTip="Click to delete this Gate In"
		deleteLinkConfirmationMsg="Are you sure to delete?"
		deleteLinkConditionColumnValue="Submit"
			
		rootSearchActionName="DisowingCargoDetailsAction.action"
		rootSearchActionTask="filteredShow"	
		/>
		
		
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	

</body>
</html>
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
		
			    <s:form action="DockChallanAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
				
				<g:QuickLink linkAccessId="portOperation.transaction.dockChallan.add" text="Click here to add new Dock Chit" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
	<g:Grid tableLabel="Dock Chit:"
			detailLinkAccessID="portOperation.transaction.dockChallan.show.grid.hyperlink"
	        fieldNames="cargo_admision_doc_no,dc_time,dc_issued_to,contact_no,party_name,vechile_no,cargo_desc,dc_qty,uom_desc,package_desc,status"
			columnNames="Cargo Admission,DC Time,DC Issued To,Contact No,Party,Vehicle Number,Cargo,DC Quantity,UOM,Package,Status"
			columnLengths="10,10,10,10,10,10,10,10,10,10,10"
			hyperLinkdField="cargo_admision_doc_no" 
			primaryKeys="dc_doc_number"
			actionName="DockChallanAction.action" 
			task="edit" 
			tableHeightInPx="300" 						
			rootSearchActionName="DockChallanAction.action"
			rootSearchActionTask="filteredShow"	 
			
			deleteLinkAccessID="portOperation.transaction.dockChallan.show.delete"
			deleteLink="DockChallanAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Dock Chit"
			deleteLinkConfirmationMsg="Are You sure to delete?"			
			conditionalFormatting="status:SEE,Gate In,,Green@SEE,Not Gate In,,Red"
	/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>

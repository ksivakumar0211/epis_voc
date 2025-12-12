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
		
			    <s:form action="DockChallanInBatchModeAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
				
				<g:QuickLink linkAccessId="portOperation.transaction.dockChallanInBatchMode.add" 
						text="Click here to Add new Dock Chit In Batch Mode" 
				     	task="add" 
				     	/>		 
		    </td>
	    </tr>
    </table>
	<g:Grid tableLabel="Dock Chit In Batch Mode :"
			detailLinkAccessID="portOperation.transaction.dockChallanInBatchMode.show.grid.hyperlink"
	        fieldNames="dc_doc_number,cargo_admision_doc_no,dc_time,dc_issued_to,contact_no,party_name,vechile_no,cargo_desc,dc_qty,uom_desc,package_desc,status"
			columnNames="Dock Chit No.,Cargo Admission,DC Time,DC Issued To,Contact No,Party,Vehicle Number,Cargo,DC Quantity,UOM,Package,Status"
			columnLengths="10,8,7,10,10,10,7,10,5,7,7,7"
			hyperLinkdField="dc_doc_number" 
			primaryKeys="dc_doc_number"
			actionName="DockChallanInBatchModeAction.action" 
			task="edit" 
			tableHeightInPx="240" 			
						
			rootSearchActionName="DockChallanInBatchModeAction.action"
			rootSearchActionTask="filteredShow"	 
			
			deleteLinkAccessID="portOperation.transaction.dockChallanInBatchMode.show.delete"
			deleteLink="DockChallanInBatchModeAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Dock Chit In Batch Mode"
			deleteLinkConfirmationMsg="Are You sure to delete this Dock Chit In Batch Mode?"
						
			conditionalFormatting="status:SEE,Gate In,,Green@SEE,Not Gate In,,Red"			
		/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>

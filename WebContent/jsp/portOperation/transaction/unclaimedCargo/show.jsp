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
		
			    <s:form action="UnclaimedCargoAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.transaction.unclaimedCargo.add" text="Click here to add new Unclaimed Cargo" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Unclaimed Cargo"
		detailLinkAccessID="portOperation.transaction.unclaimedCargo.show.grid.hyperlink"
	    fieldNames="unclaimed_id,ia_ea_no,item_no,logsheet_id,cargo_log_srlno,cargo_admision_doc_no,dc_doc_number,unclaimed_from,unclaimed_upto,unclaimed_activity"
		columnNames="Unclaimed Id,IA/EA No,Item No,Log Sheet Id,Cargo Log Srl No,Cargo Admission Document No,DC Document No,Unclaimed From,Unclaimed Upto,Unclaimed Activity"
		columnLengths="10,10,10,10,10,10,10,10,10,10"
		hyperLinkdField="unclaimed_id" 
		primaryKeys="unclaimed_id"
		tableHeightInPx="300"
		actionName="UnclaimedCargoAction.action" task="edit"
		
		rootSearchActionName="UnclaimedCargoAction.action"
		rootSearchActionTask="filteredShow"	
			
		deleteLinkAccessID="portOperation.transaction.unclaimedCargo.delete"
		deleteLink="UnclaimedCargoAction.action"
		deleteLinkTask="delete"
		deleteLinkToolTip="Click to delete this Record"
		deleteLinkConfirmationMsg="Are you sure to delete?" />
		
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>

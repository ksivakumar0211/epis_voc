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
		
			    <s:form action="ContainerMovementAction">
				<s:hidden name="task" value="editSave" />
				<s:hidden name="pk" value="" />
				<s:hidden name="lpk" value="" />
				</s:form>
		
		<!-- Access key modified on 16.09.2013,according to the Access allocation (nirmalendu da)-->
		<!-- Quick added as told by Supratim da on 16.09.2013,access-key used from 'Access key Description' -->
 			    <g:QuickLink linkAccessId="containerOperation.transaction.cargoMovement.add" text="Click here to Add new Container Movement"
 				     task="add" />
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Container Movement:"
			detailLinkAccessID="containerOperations.transaction.containerMovement.hyperlink"
	        fieldNames="chit_no,container_no"
			columnNames="Chit No,Container No"
			columnLengths="10,10"
			hyperLinkdField="chit_no" 
			primaryKeys="container_move_id"
			actionName="ContainerMovementAction.action" 
			task="edit" 
			tableHeightInPx="300" 						
		
			rootSearchActionName="ContainerMovementAction.action"
			rootSearchActionTask="filteredShow"	/>
			
<%-- 			deleteLinkAccessID="portOperation.transaction.storageOrder.delete" --%>
<%-- 			deleteLink="ContainerGateOutAction.action" --%>
<%-- 			deleteLinkTask="delete" --%>
<%-- 			deleteLinkToolTip="Click to delete this Record" --%>
<%-- 			deleteLinkConfirmationMsg="Are you sure to delete?"/> --%>
			
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>

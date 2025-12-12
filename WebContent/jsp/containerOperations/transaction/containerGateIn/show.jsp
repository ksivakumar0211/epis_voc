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
		
			    <s:form action="ContainerGateInAction">
					<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="containerOperations.transaction.gateIn.add" text="Click here to add new Container Gate In" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Container Gate In:"
			detailLinkAccessID="containerOperations.transaction.gateIn.hyperlink"
	        fieldNames="chit_no,container_no,vehicle_no,gate_in_date_time_s,party_name,eir,vessel_no,loading_status,container_size,foreignCoastalFlagDesc"
			columnNames="Chit&nbsp;No,In&nbsp;Container&nbsp;No,Vehicle&nbsp;No,Time&nbsp;(dd-mm-yyyy&nbsp;hh:mi),Agent,EIR,Vessel&nbsp;No,Loading&nbsp;Status,Container&nbsp;Size,Voyage"
			columnLengths="10,10,10,10,10,10,10,10,10,10"
			hyperLinkdField="chit_no" 
			primaryKeys="chit_no"
			actionName="ContainerGateInAction.action" 
			task="edit" 
			tableHeightInPx="300" 						
		
			rootSearchActionName="ContainerGateInAction.action"
			rootSearchActionTask="filteredShow"	/>
			
<%-- 			deleteLinkAccessID="portOperation.transaction.storageOrder.delete" /> --%>
<%-- 			deleteLink="ContainerGateInAction.action" --%>
<%-- 			deleteLinkTask="delete" --%>
<%-- 			deleteLinkToolTip="Click to delete this Record" --%>
<%-- 			deleteLinkConfirmationMsg="Are you sure to delete?"/> --%>
			
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>

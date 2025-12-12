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
		
			    <s:form action="ContainerModificationAction">
					<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="containerOperations.transaction.containerModification.add" 
			    			 text="Click here to add new Container Modification" 
				     		 task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Container Modification:"
			detailLinkAccessID="containerOperations.transaction.containerModification.show.grid.hyperlink"
	        fieldNames="chit_no,gate_in_date_time_s,gate_out_date_time_s,sical_in_date_time_s,sical_out_date_time_s,sical_landing_date_time_s,container_no,party_name,eir,vessel_no,loading_status,container_size,foreignCoastalFlagDesc"
			columnNames="Chit No,TPT&nbsp;Gate&nbsp;In&nbsp;Time (dd-mm-yyyy),TPT&nbsp;Gate&nbsp;Out&nbsp;Time (dd-mm-yyyy),Terminal&nbsp;In&nbsp;Time (dd-mm-yyyy),Terminal&nbsp;Out&nbsp;Time (dd-mm-yyyy),Terminal&nbsp;Landing&nbsp;Time (dd-mm-yyyy),Container No,Agent,EIR,Vessel No,Loading Status,Container Size,Voyage"
			columnLengths="10,10,10,10,10,10,10,10,10,10,10,10,10"
			hyperLinkdField="chit_no" 
			primaryKeys="chit_no"
			actionName="ContainerModificationAction.action" 
			task="edit" 
			tableHeightInPx="250" 				
		
			rootSearchActionName="ContainerModificationAction.action"
			rootSearchActionTask="filteredShow"	
			
			deleteLinkAccessID="containerOperations.transaction.containerModification.show.delete" 
			deleteLink="ContainerModificationAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Record"
			deleteLinkConfirmationMsg="Are you sure to delete?"
		/>
			
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>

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
		
			    <s:form action="DetentionDetailsAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				
		
			    <g:QuickLink linkAccessId="vessel.transaction.detentionDetails.add" text="Click here to add new Detention Details" 
				     task="add" />
				     </s:form>		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Detention Details:"
			detailLinkAccessID="vessel.transaction.detentionDetails.show.grid.hyperlink"
	        fieldNames="vessel_no,vessel_name,agent_nm,total_dtn_time"
			columnNames="Vessel No,Vessel Name,Agent,Total Duration Time"
			columnLengths="10,10,10,10,10"
			hyperLinkdField="vessel_no" 
			primaryKeys="dtn_id"
			actionName="DetentionDetailsAction.action" 
			task="edit" 
			tableHeightInPx="300" 						
			rootSearchActionName="DetentionDetailsAction.action"
			rootSearchActionTask="filteredShow"	
			
			deleteLinkAccessID="vessel.transaction.detentionDetails.delete"
			deleteLink="DetentionDetailsAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Detention Details"
			deleteLinkConfirmationMsg="Are you sure to delete ?"
	/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>

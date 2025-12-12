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
		
			    <s:form action="PreBerthingDetentionAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
		
			    <g:QuickLink linkAccessId="vessel.transaction.preBerthingDetention.add" 
			    	 text="Click here to Add new Pre-Berthing Detention" 
				     task="add" />
				     </s:form>		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Pre-Berthing Detention :"
			detailLinkAccessID="vessel.transaction.preBerthingDetention.show.grid.hyperlink"
	        fieldNames="vessel_no,vessel_name,agent_nm,totalDtnTimeDisplay"
			columnNames="Vessel No,Vessel Name,Agent,Total Duration Time"
			columnLengths="25,25,25,25"
			hyperLinkdField="vessel_no" primaryKeys="dtn_id"
			actionName="PreBerthingDetentionAction.action" task="edit" 
			tableHeightInPx="300" 
									
			rootSearchActionName="PreBerthingDetentionAction.action"
			rootSearchActionTask="filteredShow"	
			
			deleteLinkAccessID="vessel.transaction.preBerthingDetention.delete"
			deleteLink="PreBerthingDetentionAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Pre-Berthing Detention"
	/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>

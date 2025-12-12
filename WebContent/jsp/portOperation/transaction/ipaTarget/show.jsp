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
		
			    <s:form action="IPATargetAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.transaction.ipaTarget.add" text="Click here to Add New IPA Target" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="IPA Target :"
			detailLinkAccessID="portOperation.transaction.ipaTarget.show.grid.hyperlink"
	        fieldNames="target_year,target_month,cargoTypeDesc,quantity"
			columnNames="Target Year,Target Month,Cargo Type Code,Quantity"
			columnLengths="10,15,15,15"
			hyperLinkdField="target_year" primaryKeys="target_id"
			actionName="IPATargetAction.action" task="edit" 
			tableHeightInPx="300" 						
			
			
			
			rootSearchActionName="IPATargetAction.action"
			rootSearchActionTask="filteredShow"				
	/>
	
	<!-- searchPageResultName="show"	
	conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
	 -->
	 <!-- deleteLinkAccessID="portOperation.transaction.ipaTarget.show.delete"
			deleteLink="IPATargetAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this IPA Target"
			deleteLinkConfirmationMsg="Sure To Delete this IPA Target?" -->
	
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>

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
		
			    <s:form action="GrantOfEntryInwardAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.application.grantOfEntryInward.add" text="Click here to add new Grant Of Entry Inward" task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Grant Of Entry Inward:"
			detailLinkAccessID="portOperation.application.grantOfEntryInward.show.grid.hyperlink"
	        fieldNames="custom_house_code,igm_no,igm_date_s,date_of_entry_inward_s,statusFlagDesc"
			columnNames="Custom House Code,IGM No,IGM Date,Date of Entry Inward,Status"
			columnLengths="18,17,20,20,20"
			hyperLinkdField="custom_house_code" 
			primaryKeys="chsai02_document_number,chsai02_amendment_number,status_flag"
			actionName="GrantOfEntryInwardAction.action" 
			conditionalFormatting="statusFlagDesc:SEE,Draft,,Orange@SEE,Submit,,Blue@SEE,Approved,,Green@SEE,Rejected,,Red@SEE,Return,,Brown"
			task="edit"
			tableHeightInPx="300" 						
			
			deleteLinkAccessID="portOperation.application.grantOfEntryInward.show.grid.delete"
			deleteLink="GrantOfEntryInwardAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Record"
			deleteLinkConfirmationMsg="Are you sure to delete?"
			
			rootSearchActionName="GrantOfEntryInwardAction.action"
			rootSearchActionTask="filteredShow"	
						
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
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
		
			    <s:form action="ShutOutCargoAction">
					<s:hidden name="task" value="add" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
				<g:QuickLink	linkAccessId="portOperation.application.shutOutCargo.add" 
			    			  	text="Click here to add new Shut Out Cargo Application" 
				     			task="add" />
				     					 
		    </td>
	    </tr>
    </table>
			<g:Grid tableLabel="Shut Out Cargo Application:"
					detailLinkAccessID="portOperation.application.shutOutCargo.show.grid.hyperlink"
			        fieldNames="chpoe09_document_number,site_id,sb_no,sb_date_s,status_flag_desc"
					columnNames="Document Number,Site ID,SB No.,SB Date,Status"
					columnLengths="20,10,10,10,10"
					hyperLinkdField="chpoe09_document_number" 
					primaryKeys="chpoe09_document_number,chpoe09_amendment_number,status_flag"
					actionName="ShutOutCargoAction.action" 
					task="edit" 
					tableHeightInPx="300" 						
					
					rootSearchActionName="ShutOutCargoAction.action"
					rootSearchActionTask="filteredShow"
					
					deleteLinkAccessID="portOperation.application.shutOutCargo.show.grid.delete"
					deleteLink="ShutOutCargoAction.action"
					deleteLinkTask="delete"
					deleteLinkToolTip="Click to delete this Record"
					deleteLinkConfirmationMsg="Are you sure to delete?"
					conditionalFormatting="status_flag_desc:SEE,Draft,,Orange@SEE,Submit,,Blue@SEE,Approved,,Green@SEE,Rejected,,Red@SEE,Return,,Brown"
			/>

	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
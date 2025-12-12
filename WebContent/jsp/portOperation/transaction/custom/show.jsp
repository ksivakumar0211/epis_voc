<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
    <br>
    
    <table width="100%">
    	<tr>
		    <td align="right">
		    
		    <s:form action="CustomAction">
				<s:hidden name="task" value="addSave" />
				<s:hidden name="pk" value="" />
				<s:hidden name="lpk" value="" />
			</s:form>
			
			<g:QuickLink linkAccessId="portOperation.transaction.custom.add" text="Click here to add new Custom" 
				     task="add" />	
				
		    </td>
		</tr>
	</table>
	
	 <g:Grid tableLabel="Custom:"
			detailLinkAccessID="portOperation.transaction.custom.show.grid.hyperlink"
	        fieldNames="custom_doc_id,custom_doc_no,custom_doc_app_dt,custom_house_id,purposeDesc,vcn_no"
			columnNames="Custom Doc ID,Custom Doc Number,Custom Doc App Date,Custom House ID,Purpose,VCN"
			columnLengths="20,15,10,10,10,10"
			hyperLinkdField="custom_doc_id" primaryKeys="custom_doc_id"
			actionName="CustomAction.action" task="edit" 
			tableHeightInPx="300" 						
			
			deleteLinkAccessID="portOperation.transaction.custom.show.delete"
			deleteLink="CustomAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Custom"
			deleteLinkConfirmationMsg="Sure To Delete?"
			
			rootSearchActionName="CustomAction.action"
			rootSearchActionTask="filteredShow" 
		/>
		
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	

</body>
</html>
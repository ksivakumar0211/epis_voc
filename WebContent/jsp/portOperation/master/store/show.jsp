<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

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
		
			    <s:form action="StoreAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.master.storeMaster.add" text="Click here to add new Store Master" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Strore Master:"
			detailLinkAccessID="portOperation.master.storeMaster.show.grid.hyperlink"
	        fieldNames="warehouse_id,warehouse_type,no_of_bay,no_of_row,total_area"
			columnNames="Ware House,Type,Number Of Bay,Number Of Row,Total Square Meter"
			columnLengths="20,20,20,20,20"
			hyperLinkdField="warehouse_id" primaryKeys="warehouse_id"
			actionName="StoreAction.action" task="edit" 
			tableHeightInPx="300" 						
			searchPageResultName="show"
			
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>


<%-- 			deleteLinkAccessID="portOperation.master.storeMaster.show.delete" --%>
<%-- 			deleteLink="StoreAction.action" --%>
<%-- 			deleteLinkTask="delete" --%>
<%-- 			deleteLinkToolTip="Click to delete this Store Information" --%>
<%-- 			deleteLinkConfirmationMsg="Sure To Delete?" --%>

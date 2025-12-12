<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Mode Of Operation</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
    <br>
    
    <table width="100%">
	    <tr>
		    <td align="right">
		
			    <s:form action="CHLPModeOfOperationAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="chlp.master.mdop.add" text="Click here to Add New Mode Of Operation"
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Mode Of Operation:"
			detailLinkAccessID="chlp.master.mdop.show.grid.hyperlink"
	        fieldNames="mode_of_operation,actDeactFlagDesc"
			columnNames="Mode Of Operation,Active"
			columnLengths="20,20"
			hyperLinkdField="mode_of_operation" primaryKeys="mode_of_operation_id"
			actionName="CHLPModeOfOperationAction.action" task="edit" 
			tableHeightInPx="300"
			searchPageResultName="show"	 						
			conditionalFormatting="actDeactFlagDesc:SEE,Yes,,Green@SEE,No,,Red"			
					
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />

</body>
</html>
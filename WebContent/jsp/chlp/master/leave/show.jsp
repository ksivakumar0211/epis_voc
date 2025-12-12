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
		
			    <s:form action="CHLPLeaveAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="chlp.master.leave.add" text="Click here to add new Leave"
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Leave:"
			detailLinkAccessID="chlp.master.leave.show.grid.hyperlink"
	        fieldNames="leave_description,number_of_days,actDeactFlagDesc"
			columnNames="Leave Description,Number Of Days,Active"
			columnLengths="20,20,10"
			hyperLinkdField="leave_description" primaryKeys="leave_id"
			actionName="CHLPLeaveAction.action" task="edit"
			tableHeightInPx="300" 						
			searchPageResultName="show"		
			conditionalFormatting="actDeactFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
			
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>

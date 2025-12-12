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
		
			    <s:form action="CHLPEmployeeAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
				</s:form>
		
			    <!-- g:QuickLink linkAccessId="chlp.master.emp.add" text="Click here to Add New Employee" 
				     task="add" /> -->		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Employee:"
			detailLinkAccessID="chlp.master.emp.show.grid.hyperlink"
	        fieldNames="employee_roll,employee_name,department_name,designation_name,actDeactFlagDesc"
			columnNames="Employee Number,Employee Name,Department,Desigantion,Active"
			columnLengths="10,20,20,20,10"
			hyperLinkdField="NA" primaryKeys="employee_roll"
			actionName="CHLPEmployeeAction.action" task="edit" 
			tableHeightInPx="300" 							
			conditionalFormatting="actDeactFlagDesc:SEE,Yes,,Green@SEE,No,,Red@SEE,Suspended,,FF6600@SEE,Retired,,FFD400"
			
			rootSearchActionName="CHLPEmployeeAction.action"
			rootSearchActionTask="filteredShow"			
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>

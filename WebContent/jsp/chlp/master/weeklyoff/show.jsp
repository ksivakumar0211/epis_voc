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
		
			    <s:form action="CHLPWeeklyOffAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
				</s:form>
		
			    <!--  g:QuickLink linkAccessId="chlp.master.wkoff.add" text="Click here to Add New Weekly Off" 
				     task="add" /> -->
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Weekly Off:"
			detailLinkAccessID="chlp.master.wkoff.show.grid.hyperlink"
	        fieldNames="roll_no,employee_name,designation_name,day_of_the_week,actDeactFlagDesc"
			columnNames="Roll No,Employee Name,Desigantion,Day Of The Week,Active"
			columnLengths="10,20,20,20,10"
			hyperLinkdField="" primaryKeys="employee_roll"
			actionName="CHLPWeeklyOffAction.action" task="edit"
			tableHeightInPx="300" 								
			conditionalFormatting="actDeactFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
			
			rootSearchActionName="CHLPWeeklyOffAction.action"
			rootSearchActionTask="filteredShow"						
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>


<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">

</head>
<body>

	<body>
	<jsp:include page="/jsp/common/header.jsp" />
    <br>
    
    <table width="100%">
	    <tr>
		    <td align="right">
		
			    <s:form action="CHLPHolidayAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
				</s:form>
		
			    <!--  g:QuickLink linkAccessId="chlp.master.holiday.add" text="Click here to Add New Holiday"
				     task="add" />	-->	 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Holiday:"
			detailLinkAccessID="chlp.master.holiday.show.grid.hyperlink"
	        fieldNames="holiday_name,holiday_date_s,holiday_desc,actDeactFlagDesc"
			columnNames="Holiday Name,Holiday Date,Holiday Type,Active"
			columnLengths="15,15,15,10"
			hyperLinkdField="NA" primaryKeys="holiday_id"
			actionName="CHLPHolidayAction.action" task="edit"
			tableHeightInPx="300" 						
			searchPageResultName="show"		
			conditionalFormatting="actDeactFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
			
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	



</body>
</html>
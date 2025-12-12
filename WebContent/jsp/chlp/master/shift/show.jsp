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
		
			    <s:form action="CHLPShiftAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
		            <s:hidden name="lpk" value="" />					
				</s:form>
		
			    <g:QuickLink linkAccessId="chlp.master.shift.add" text="Click here to Add New Shift"
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Shift:"
			detailLinkAccessID="chlp.master.shift.show.grid.hyperlink"
	        fieldNames="shift_name,showStartTime,showEndTime,actDeactFlagDesc"
			columnNames="Shift Name,Shift Start,Shift End,Active"
			columnLengths="20,20,20,10"
			hyperLinkdField="shift_name" primaryKeys="shift_id"
			actionName="CHLPShiftAction.action" task="edit" 
			tableHeightInPx="300" 						
			searchPageResultName="show"			
			conditionalFormatting="actDeactFlagDesc:SEE,Yes,,Green@SEE,No,,Red"				
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>

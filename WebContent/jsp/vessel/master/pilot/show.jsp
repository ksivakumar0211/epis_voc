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
		
			    <s:form action="PilotAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="vessel.master.pilot.add" text="Click here to add new Pilot" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
    <!-- Priyanka Commented:starts -->
    
	<!-- g:Grid tableLabel="Pilot:"
			detailLinkAccessID="vessel.master.pilot.show.grid.hyperlink"
	        fieldNames="pilot_nm,delFlagDesc"
			columnNames="Pilot Name,Active"
			columnLengths="10,20"
			hyperLinkdField="pilot_nm" primaryKeys="pilot_cd"
			actionName="PilotAction.action" task="edit" 
			tableHeightInPx="300" 						
			searchPageResultName="show"
			
			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
			
	/-->
	
	<!-- Priyanka Commented:ends -->
	
	<!-- Priyanka Added:starts -->
	
	<g:Grid tableLabel="Pilot:"
			detailLinkAccessID="vessel.master.pilot.show.grid.hyperlink"
	        fieldNames="man_code,pilot_nm"
			columnNames="Pilot Code,Pilot Name"
			columnLengths="10,20"
			hyperLinkdField="man_code" primaryKeys="pilot_cd"
			actionName="PilotAction.action" task="edit" 
			tableHeightInPx="300" 						
			searchPageResultName="show"
			
			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red" />
			
	<!-- Priyanka Added:ends -->
		
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>

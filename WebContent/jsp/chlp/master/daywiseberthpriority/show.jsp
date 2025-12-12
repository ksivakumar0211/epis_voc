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
		
			    <s:form action="CHLPDaywiseBerthPriorityAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="chlp.master.cargomanscale.add" text="Click here to add new Daywise Berth Priority Location"
				     task="add" />		 
		    </td>
	    </tr>
    </table>
	<g:Grid tableLabel="Daywise Berth Priority:"
			detailLinkAccessID="chlp.master.dailyberthPriority.show.grid.hyperlink"
	        fieldNames="day_of_the_week,priority_srl_no,position_name,actDeactFlagDesc"
			columnNames="Day Of The Week,Priority Serial No,Position,Active"
			columnLengths="20,20,20,10"
			hyperLinkdField="position_name" primaryKeys="day_of_the_week,position_cd"
			actionName="CHLPDaywiseBerthPriorityAction.action" task="edit" 
			tableHeightInPx="300" 						
			searchPageResultName="show"	
			
			conditionalFormatting="actDeactFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
			
	/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>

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
		
			    <s:form action="TugUtilizationAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				
		
			    <g:QuickLink linkAccessId="vessel.transaction.tugUtilization.add" text="Click here to add new Tug Utilization" 
				     task="add" />
				     </s:form>		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Tug Utilization"
			detailLinkAccessID="vessel.transaction.tugUtilization.show.grid.hyperlink"
	    	fieldNames="tugNm,tug_util_no,start_time_s,end_time_s,vessel_no,vslNm,agentNm,voyageFlagDesc"
			columnNames="Tug Name,Tug Utilization No.,Tug Start Time,Tug End Time,Vessel No,Vessel Name,Agent,Voyage"
			columnLengths="15,10,15,15,10,10,10,10"
			hyperLinkdField="tugNm" 
			primaryKeys="tug_util_no"
			actionName="TugUtilizationAction.action" 
			task="edit" 
			tableHeightInPx="300" 						
							
			rootSearchActionName="TugUtilizationAction.action"
			rootSearchActionTask="filteredShow"	/>
			
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>

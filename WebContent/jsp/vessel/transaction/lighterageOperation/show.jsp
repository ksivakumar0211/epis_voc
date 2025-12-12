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
		
			    <s:form action="LighterageOperationAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				
		
			    <g:QuickLink linkAccessId="vessel.transaction.berthMeeting.add" text="Click here to add new Lighterage Operation" 
				     task="add" />
				     </s:form>		 
		    </td>
	    </tr>
    </table>
    
	
<g:Grid tableLabel="Lighterage Operation List:"
					detailLinkAccessID="vessel.transaction.berthMeeting.show.grid.hyperlink"
					fieldNames="vessel_no,vessel_name,agent,grt,anchorage_date_s" 
					columnNames="Vessel No,Vessel Name,Agent,GRT,Anchorage Date"
					columnLengths="10,10,10,10,10"
					hyperLinkdField="vessel_no" primaryKeys="vessel_no"
					tableHeightInPx="200"
					actionName="LighterageOperationAction.action" task="edit"
					
					rootSearchActionName="LighterageOperationAction.action"
					rootSearchActionTask="filteredShow"	/> 

			
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>

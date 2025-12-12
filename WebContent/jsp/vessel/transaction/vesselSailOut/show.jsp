<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%
request.getSession().setAttribute("PAGE","edit");
%>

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
		
			    <s:form action="VesselSailOutAction">
			    <s:hidden name="task" value="addSave" />
				<s:hidden name="pk" value="" />
				<s:hidden name="lpk" value="" />
				</s:form>
				<g:QuickLink text="Click here to add new Vessel Sail Out" 
				     		 task="add" />
				     					 
		    </td>
	    </tr>
    </table>
			<g:Grid tableLabel="Vessel Sail Out:"
					detailLinkAccessID="vessel.transaction.vesselSailOut.show.grid.hyperlink"
			        fieldNames="vessel_no,vessel_name,sailed_date_s"
					columnNames="Vessel No.,Vessel Name,Sailed Out Date"
					columnLengths="10,10,10,20"
					hyperLinkdField="vessel_no" 
					primaryKeys="vessel_no"
					actionName="VesselSailOutAction.action" 
					task="edit" 
					tableHeightInPx="300" 						
					rootSearchActionName="VesselSailOutAction.action"
			        rootSearchActionTask="filteredShow"
											
			/>

	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
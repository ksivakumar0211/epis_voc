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
		
			    <s:form action="TugIndentAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				
		
			    <g:QuickLink linkAccessId="vessel.transaction.tugIndent.add" text="Click here to add new Tug Indent" 
				     task="add" />
				     </s:form>		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Tug Indent"
			detailLinkAccessID="vessel.transaction.tugIndent.show.grid.hyperlink"
	        fieldNames="vessel_no,vslNm,agentNm,voyageFlagDesc,tug_req_from_s,tug_req_to_s"
			columnNames="Vessel No,Vessel Name,Agent,Voyage,Tug Required From,Tug Required To"
			columnLengths="15,15,10,10,10,10"
			hyperLinkdField="vessel_no" 
			primaryKeys="tug_indent_no"
			actionName="TugIndentAction.action" 
			task="edit" 
			tableHeightInPx="300" 						
							
			rootSearchActionName="TugIndentAction.action"
			rootSearchActionTask="filteredShow"	/>
			
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>

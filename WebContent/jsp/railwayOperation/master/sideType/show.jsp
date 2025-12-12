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
		
			    <s:form action="SideTypeAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
				
		<!-- Access key modified on 13.09.2013,according to the Access allocation (nirmalendu da)-->
			    <g:QuickLink linkAccessId="railwayOperation.master.sideType.add" 
			    		text="Click here to add new Side Type" 
				     	task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Side Type:"
			detailLinkAccessID="railwayOperation.master.sideType.Show.Hyperlink"
	        fieldNames="side_type_desc,flgDelDesc"
			columnNames="Side Type,Active"
			columnLengths="10,20"
			hyperLinkdField="side_type_desc" primaryKeys="side_type_cd"
			actionName="SideTypeAction.action" task="edit" 
			tableHeightInPx="300" 						
			searchPageResultName="show"
			
			conditionalFormatting="flgDelDesc:SEE,Yes,,Green@SEE,No,,Red"
			
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>

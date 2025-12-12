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
			
				    <s:form action="WagonGroupAction">
						<s:hidden name="task" value="addSave" />
						<s:hidden name="pk" value="" />
						<s:hidden name="lpk" value="" />
					</s:form>
			
				    <g:QuickLink linkAccessId="railwayOperation.master.wagonGroup.add" 
							     text="Click here to add new Wagon Group"
								 task="add" />		 
			    </td>
		    </tr>
	    </table>
	    
	    <!-- Access key modified on 13.09.2013,according to the Access allocation (nirmalendu da)-->
		<g:Grid tableLabel="Wagon Group:"
		
		detailLinkAccessID="railwayOperation.master.wagonGroup.show.grid.hyperlink"
	    
	    fieldNames="wagon_group,wagon_group_desc,delFlagDesc"
		columnNames="Wagon Group,Wagon Group Description,Active"
		columnLengths="10,20,10"
		hyperLinkdField="wagon_group" 
		primaryKeys="wagon_group"
		actionName="WagonGroupAction.action" task="edit"
		tableHeightInPx="300"
		
		conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red" />
		
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>

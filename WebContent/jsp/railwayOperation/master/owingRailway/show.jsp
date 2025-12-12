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
			
				    <s:form action="OwingRailwayAction">
						<s:hidden name="task" value="addSave" />
						<s:hidden name="pk" value="" />
						<s:hidden name="lpk" value="" />
					</s:form>
			
				    <g:QuickLink linkAccessId="railwayOperation.master.owingRailwayOperation.add" text="Click here to add new Owning Railway" 
					     task="add" />		 
			    </td>
		    </tr>
	    </table>
	    
		<g:Grid tableLabel="Owning Railway:"
				detailLinkAccessID="railwayOperation.master.owingRailwayOperation.show.grid.hyperlink"
		        fieldNames="or_cd,or_desc"
				columnNames="Owning Railway Code,Owning Railway Description"
				columnLengths="15,20"
				hyperLinkdField="or_cd" primaryKeys="or_cd"
				actionName="OwingRailwayAction.action" task="edit" 
				tableHeightInPx="300" 		
				searchPageResultName="show" 
				
		/>
		<g:PopupMessage height="100" width="40" top="70" left="140"/> 
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>

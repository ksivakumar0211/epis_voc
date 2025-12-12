<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
	    <br>
	    
	    <table width="100%">
		    <tr>
			    <td align="right">
			
				    <s:form action="PlacementForLoadingAction">
						<s:hidden name="task" value="addSave" />
						<s:hidden name="pk" value="" />
						<s:hidden name="lpk" value="" />
					</s:form>
			
				    <g:QuickLink linkAccessId="railwayOperation.master.placementForLoading.add" text="Click here to add new Placement For Loading" 
					     task="add" />		 
			    </td>
		    </tr>
	    </table>
	    
		<g:Grid tableLabel="Placement For Loading:"
				detailLinkAccessID="railwayOperation.master.placementForLoading.show.grid.hyperlink"
		        fieldNames="rake_no,side_desc,line_desc,total_cargo_qty"
				columnNames="Rake Number,Side,Line,Total Cargo Quantity(in Ton)"
				columnLengths="15,10,10,20"
				hyperLinkdField="rake_no" primaryKeys="rake_no,side_cd"
				actionName="PlacementForLoadingAction.action" task="edit" 
				tableHeightInPx="300" 		
				
				deleteLinkAccessID="railwayOperation.master.placementForLoading.delete"
				deleteLink="PlacementForLoadingAction.action"
				deleteLinkTask="delete"
				deleteLinkToolTip="Click to delete this Place For Loading"
				deleteLinkConfirmationMsg="Sure To Delete?"
			
				conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
			
				rootSearchActionName="PlacementForLoadingAction.action"
				rootSearchActionTask="filteredShow" 
				
		/>
		<g:PopupMessage height="100" width="40" top="70" left="140"/> 
		<jsp:include page="/jsp/common/footer.jsp"  />	
</body>
</html>
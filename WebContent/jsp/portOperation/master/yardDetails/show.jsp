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
			
				    <s:form action="YardDetailsAction">
						<s:hidden name="task" value="addSave" />
						<s:hidden name="pk" value="" />
						<s:hidden name="lpk" value="" />
					</s:form>
			
				    <g:QuickLink linkAccessId="portOperation.master.yardDetails.add" text="Click here to add new Yard Details" 
					     task="add" />		 
			    </td>
		    </tr>
	    </table>
	    
		<g:Grid tableLabel="Yard Details:"
				detailLinkAccessID="portOperation.master.yardDetails.show.grid.hyperlink"
		        fieldNames="warehouse_no,warehouse_desc,total_area,locDesc"
				columnNames="Yard No,Yard Description,Total Area,Location"
				columnLengths="20,20,20,20"
				hyperLinkdField="warehouse_no" primaryKeys="warehouse_id"
				actionName="YardDetailsAction.action" task="edit" 
				tableHeightInPx="300" 		
				searchPageResultName="show" 
				
		/>
		<g:PopupMessage height="100" width="40" top="70" left="140"/> 
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>

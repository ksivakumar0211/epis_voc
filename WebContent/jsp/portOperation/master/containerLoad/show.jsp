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
		
			    <s:form action="ContainerLoadAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.master.containerLoad.add" text="Click here to add new Container Load" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
    <g:Grid tableLabel="Container Load:"
			detailLinkAccessID="portOperation.master.containerLoad.show.grid.hyperlink"
	        fieldNames="ctr_load_cd,ctr_load_desc,delFlagDesc"
			columnNames="Container Load Code,Container Load Type Name,Delete Flag"
			columnLengths="18,12,10"
			hyperLinkdField="ctr_load_cd" primaryKeys="ctr_load_cd"
			actionName="ContainerLoadAction.action" task="edit" 
			tableHeightInPx="300" 						
			
			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
			
			rootSearchActionName="ContainerLoadAction.action"
			rootSearchActionTask="filteredShow" 
			
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	

</body>
</html>
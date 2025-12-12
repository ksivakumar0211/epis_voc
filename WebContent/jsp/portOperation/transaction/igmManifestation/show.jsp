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
		    
		    <s:form action="IGMManifestationAction">
				<s:hidden name="task" value="addSave" />
				<s:hidden name="pk" value="" />
				<s:hidden name="lpk" value="" />
			</s:form>
			
		<!--  	<g:QuickLink linkAccessId="portOperation.transaction.igmManifestation.add" text="Click here to add new IGM Manifestation" 
				     task="add" />	-->
				
		    </td>
		</tr>
	</table>
	
	 <g:Grid tableLabel="IGM Manifestation:"
			detailLinkAccessID="portOperation.transaction.igmManifestation.show.grid.hyperlink"
	        fieldNames="line_no,igm_no,igm_date,marks_of_numbers,goods_description"
			columnNames="Line No,IGM No,IGM Date,Marks Of Numbers,Goods Description"
			columnLengths="10,15,10,10,20"
			hyperLinkdField="line_no" primaryKeys="chpoi03_document_number,chpoi03_amendment_number,status_flag,chpoi03_srl_no"
			actionName="IGMManifestationAction.action" task="edit" 
			tableHeightInPx="300" 						
		
			conditionalFormatting="statusFlagDesc:SEE,Draft,,Orange@SEE,Submitted,,Blue"
			
			rootSearchActionName="IGMManifestationAction.action"
			rootSearchActionTask="filteredShow"
			
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	

</body>
</html>
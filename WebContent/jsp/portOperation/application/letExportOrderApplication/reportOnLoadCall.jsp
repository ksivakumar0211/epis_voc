<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">
<%@taglib uri="/struts-tags" prefix="s"%>
<html>
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>
	<body>
		<jsp:include page="/jsp/common/header.jsp" />		  	
	  	<form id="rep_frm" action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">	
			<s:hidden name="__report" value="reports\portOperation\po532\RPT_PO532.rptdesign" />	
			<s:hidden name="bean.chpoe07_document_number" id="bean_doc_no"/><s:hidden name="doc_no" id="doc_no"/>
			<s:hidden name="bean.chpoe07_amendment_number" id="bean_ammend_no"/><s:hidden name="ammend_no" id="ammend_no"/>
		</form>
		<jsp:include page="/jsp/common/footer.jsp"  />		
	</body>
	<script>
		$(document).ready(function(){$("#doc_no").val($("#bean_doc_no").val());$("#ammend_no").val($("#bean_ammend_no").val());$("#rep_frm").submit();});
	</script>
</html>

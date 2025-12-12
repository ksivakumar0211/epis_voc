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

		    <s:form action="EdiGenAction">
				<s:hidden name="task" value="manulEntryEditSave" />
							

     <div style='border-width: 1px; border-style: solid; border-color: #33CCFF;width: 99%'>
     
    <table>
		
			<tr> <td> </td> </tr>
	<tr> <td> </td> </tr>
	<tr> <td> </td> </tr>
	<tr> <td> </td> </tr>

	
	</table>
    
    <table width="100%">
    <tr>
	<td width="50"><g:Fieldlabel text="CFS/Refund No" isRequired="true"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.ref_tran_no"  /> 
		<s:textfield name="bean.ref_tran_no" size="20" id="pk"/> 
	</td>
		</tr>
	</table>
	    <table>
		
			<tr> <td> </td> </tr>
	<tr> <td> </td> </tr>
	<tr> <td> </td> </tr>
	<tr> <td> </td> </tr>

	
	</table>
	
	</div>
	
	<table width=100%>
			<tr>
				<td align="center">
				<g:SubmitButton buttonId="finance.transaction.edigen.manualEDIgen.save"
						classStyle ="button_example"
						buttonLabel="Save" />
				</td>
			</tr>
		</table>
		<g:PopupMessage height="100" width="40" top="70" left="140" />
	
	</s:form>
	

	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	

</body>

</html>
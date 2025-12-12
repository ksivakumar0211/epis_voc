<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />

	<g:PopupMessage height="100" width="40" top="70" left="140"/>
  	
  	<form action="/birtweb/epis_voc/index.jsp"  method="POST">
 	
<!--form target="_blank" action="/birtweb/frameset"  method="GET"-->
		<s:hidden name="__report" value="reports/portOperation/PO_021_CargoMaster/PO_021_CargoMaster.rptdesign" />
	<!--Priynka Commented:starts  --> 
		<!--div align="center" >
			<div align="left" style="width:100%;" id="tabberidx" class="tabber">
				<div class="tabbertab" style="height:100px">
				<H2>Cargo Master</H2>
				<table cellpadding="2" cellspacing="2">
				<tr>
					
				</tr>
				<tr>
					<td align=right colspan="5">
						<input type = "submit"  value="Report" >
				</td>
				</tr>
				</table>
				</div>
			</div>
		</div-->
		<!--Priynka Commented:ends  --> 
  	</form>
  	
  <!--Priynka Added:starts  --> 
  	<script>
	
	load();
	
	function load()
	{
		document.forms[0].submit();
	}
	</script>
	
	 <!--Priynka Added:ends  --> 
	
</body>
</html>

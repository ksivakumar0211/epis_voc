<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">

</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
  	
  	<form action="/birtweb/epis_voc/index.jsp" method="POST">

		<s:hidden name="__report" value="reports\vessel\vesselExpected\VS033.rptdesign" />
		
<!-- 		Priyanka commented as per instruction of suvashis da @ 03.04.2013 -->

<!-- 			<table cellpadding="2" cellspacing="2"> -->
<!-- 		<tr>					 -->
<!-- 			<td align=right colspan="5"> -->
<!-- 				<input type="submit" value="Report" onclick="return formValidate();"> -->
<!-- 			</td> -->
<!-- 		</tr> -->
				
<!-- 		</table>	 -->

<!-- 		Priyanka added as per instruction of suvashis da @ 03.04.2013 -->

<script>
	
	load();
	
	function load()
	{
		document.forms[0].submit();
	}
	</script>
				
  	</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>


function formValidate()
{
	return;
}
</script>

</html>
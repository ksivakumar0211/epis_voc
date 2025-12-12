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
<form target="repwindow" action="<%=request.getContextPath()%>/jsp/common/common_report_handler.jsp" method="post">
  <input type=hidden name=report value="all_rdf/agent/BIRTHING_APPLICATION.rdf">
   <table class=label width="100%">
  <tr>
  		<td>
  		  <g:Fieldlabel text="Application ID"/>
  		</td>
        <td>
      		<input type="text" name="sample_text"/>
       </td>
  </tr>
  <tr>
    <td></td>
    <td align="left">
       <input type="submit" value="Show Report"/>
    </td>
  </tr>
  </table>
  
</form>

 
 <jsp:include page="/jsp/common/footer.jsp"  />		
</body>


</html>

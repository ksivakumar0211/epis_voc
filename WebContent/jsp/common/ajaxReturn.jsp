<%
String data = (String)request.getAttribute("AjaxData");
if(request.getAttribute("AjaxData_NoPrint")==null)System.out.print("AjaxData.......\n"+data);
else System.out.print("AjaxData_NoPrint......." + data.length());
out.print(data);
%>
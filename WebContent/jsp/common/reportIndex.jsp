<%



%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<body>
<jsp:include page="/jsp/common/header.jsp" />
 
<div id="params_birtViewer" style='display:none'>

<%
	java.util.Enumeration parameterList = request.getParameterNames();
	while( parameterList.hasMoreElements() )
	{
		String name = parameterList.nextElement().toString();
		String value = request.getParameter( name );
		System.out.println("name :=" +name+"  "+"value := "+ value); 
		if(name.equals("__report"))value="epis_voc/"+value;
		out.println("<input type = 'hidden' name='"+name+"'  value=\""+value+"\">");
		//out.println("<input type = 'hidden' name='"+name+"'  value='"+value.replaceAll("'", "\\\\'") +"'>");
	}
%>

</div>

<form id="form_birtViewer" method="post"></form>
<script type="text/javascript">
function loadViewerbirtViewer(){
var formObj = document.getElementById( "form_birtViewer" );
var paramContainer = document.getElementById("params_birtViewer");
var oParams = paramContainer.getElementsByTagName('input');
if( oParams )
{
  for( var i=0;i<oParams.length;i++ )  
  {
    var param = document.createElement( "INPUT" );
    param.type = "HIDDEN";
    param.name= oParams[i].name;
    param.value= oParams[i].value;
    formObj.appendChild( param );
    if(oParams[i].value!=null && oParams[i].value.length==10){
        try{
            var paramd = document.createElement( "INPUT" );
            paramd.type = "HIDDEN";
            paramd.name= oParams[i].name+"_date";
            var da = oParams[i].value.split("-");
            var mthNames = ["Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec"];
            paramd.value= mthNames[da[1]-1]+" " + da[0] + ", " + da[2];
            formObj.appendChild( paramd );
        }
        catch(e){}
    }
  }
}
formObj.action = "/birtweb/frameset?__id=birtViewer&__title=&__masterpage=true&__format=html";
formObj.target = "birtViewer";
formObj.submit( );
}
</script>
<iframe name="birtViewer" frameborder="0" scrolling = "auto"  style='border-color:white;position:absolute;width:100%;height:83%;' ></iframe>
<script type="text/javascript">loadViewerbirtViewer();</script>
<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>
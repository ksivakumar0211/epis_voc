<script type="text/javascript" src="<%=request.getContextPath()%>/js/jquery-1.7.2.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/js/jquery-ui-1.10.2.custom.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/js/common.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/js/date.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/js/validate.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/js/lookup_lite.js"></script>

<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/css/smoothness/jquery-ui-1.10.2.custom.css">
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/css/them_1/common.css">
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/css/basic.css">

<style type="text/css">@media print{  body * { visibility:hidden; }  #section_to_print, #section_to_print * {  visibility:visible; }   #section_to_print {  position:absolute;  left:0;  top:0;} }</style>	
<style type="text/css">@media screen{ #section_to_print, #section_to_print * {  display:none; }}</style>	


<script>
var context_path = '<%=request.getContextPath()%>';
var current_datetime = new Date(<%=new java.util.Date().getTime()%>);
setInterval(function(){current_datetime = new Date( current_datetime.getTime() + 1000);},1000);
</script>

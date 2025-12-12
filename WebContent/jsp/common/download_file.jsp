<%
	String fileName = (String)request.getAttribute("FILE_NAME");
    byte[] bytes=(byte[])request.getAttribute("FILE_BYTES");
	response.setContentType("application/octet-stream");
	response.setHeader("Content-Disposition", "attachment; filename=\""+ fileName +"\"");
	java.io.OutputStream stream = response.getOutputStream();
	try{
		stream.write( bytes );
	}
	catch(Exception e){
		response.setHeader("Content-Disposition", "attachment; filename=\"error.txt\"");
		java.io.StringWriter errors = new java.io.StringWriter();
		e.printStackTrace(new java.io.PrintWriter(errors));
		stream.write( "Error In Download File......\r\n\r\n\r\n\r\n".toString().getBytes() );
		stream.write( errors.toString().getBytes() );
	}
	
	response.flushBuffer();
%>
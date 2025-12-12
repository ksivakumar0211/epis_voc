<%
    String s = request.getParameter("downloadFileId");
    //System.out.println("aaa"+s);
    int firstOccurance=s.indexOf("$");
    String id = s.substring(0,firstOccurance);
    String fileName=s.substring(firstOccurance+1);
    String sessionParam=id+"#"+fileName;
    
    //System.out.println("fileName="+fileName+" id="+id+" sessionParam="+sessionParam);
    
    
    //s=s.replace("$","#");
    //System.out.println(s);
    //System.out.println(fileName);
   
   
    byte[] bytes =null;
    //bytes=(byte[])request.getSession().getAttribute(s);
    bytes=(byte[])request.getSession().getAttribute(sessionParam);
 
	response.setContentType("application/octet-stream");
	response.setHeader("Content-Disposition", "attachment; filename=\""+ fileName +"\"");
	java.io.OutputStream stream = response.getOutputStream();
	stream.write( bytes );
	response.flushBuffer();
%>
<%@ page import="java.io.*" %>
<%@ page import="javax.servlet.*" %>
<%@ page import="javax.servlet.http.*" %>
<%
    // Disable automatic JSP output - VERY IMPORTANT!
    out.clear();
    pageContext.pushBody();
    
    FileInputStream fileInputStream = null;
    OutputStream outputStream = null;
    
    try {
        String downloadFileId = request.getParameter("downloadFileId");
        
        if (downloadFileId == null || downloadFileId.trim().isEmpty()) {
            // Send error BEFORE getting output stream
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "File ID is required");
            return;
        }
        
        // Parse the downloadFileId: format is "key$filename"
        String separator = "$";
        int separatorIndex = downloadFileId.lastIndexOf(separator);
        if (separatorIndex == -1) {
            separator = "#";
            separatorIndex = downloadFileId.lastIndexOf(separator);
        }
        
        if (separatorIndex == -1) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid file ID format");
            return;
        }
        
        String key = downloadFileId.substring(0, separatorIndex);
        String fileName = downloadFileId.substring(separatorIndex + 1);
        
        // Validate filename
        if (fileName == null || fileName.trim().isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid filename");
            return;
        }
        
        // Use Windows path
        String uploadDir = "C:\\epis_upload";
        
        // Try different file patterns
        String filePath = uploadDir + "\\" + key + separator + fileName;
        File file = new File(filePath);
        
        if (!file.exists()) {
            // Try alternative paths
            String[] alternativePaths = {
                uploadDir + "\\" + key + "#" + fileName,
                uploadDir + "\\" + key + "\\" + fileName,
                uploadDir + "\\" + fileName
            };
            
            for (String altPath : alternativePaths) {
                File altFile = new File(altPath);
                if (altFile.exists()) {
                    file = altFile;
                    filePath = altPath;
                    break;
                }
            }
        }
        
        if (!file.exists()) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "File not found: " + fileName);
            return;
        }
        
        // Check if file is readable
        if (!file.canRead()) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Cannot read file: " + fileName);
            return;
        }
        
        // Set response headers BEFORE getting output stream
        response.reset(); // Clear any existing headers
        
        // Set content type based on file extension
        String contentType = "application/octet-stream";
        String lowerFileName = fileName.toLowerCase();
        
        if (lowerFileName.endsWith(".jpg") || lowerFileName.endsWith(".jpeg")) {
            contentType = "image/jpeg";
        } else if (lowerFileName.endsWith(".png")) {
            contentType = "image/png";
        } else if (lowerFileName.endsWith(".pdf")) {
            contentType = "application/pdf";
        } else if (lowerFileName.endsWith(".doc")) {
            contentType = "application/msword";
        } else if (lowerFileName.endsWith(".docx")) {
            contentType = "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
        } else if (lowerFileName.endsWith(".xls")) {
            contentType = "application/vnd.ms-excel";
        } else if (lowerFileName.endsWith(".xlsx")) {
            contentType = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
        }
        
        response.setContentType(contentType);
        response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        response.setHeader("Pragma", "no-cache");
        response.setHeader("Expires", "0");
        response.setContentLength((int) file.length());
        
        // Now get the output stream and write file
        fileInputStream = new FileInputStream(file);
        outputStream = response.getOutputStream();
        
        byte[] buffer = new byte[4096];
        int bytesRead;
        
        while ((bytesRead = fileInputStream.read(buffer)) != -1) {
            outputStream.write(buffer, 0, bytesRead);
        }
        
        outputStream.flush();
        
    } catch (Exception e) {
        // Log the error but don't try to write to response if already committed
        e.printStackTrace();
        
        // Only send error if response is not committed
        if (!response.isCommitted()) {
            try {
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, 
                    "Error downloading file: " + e.getMessage());
            } catch (IOException ex) {
                // Ignore - response already in error state
            }
        }
    } finally {
        // Close streams quietly
        if (fileInputStream != null) {
            try {
                fileInputStream.close();
            } catch (IOException e) {
                // Ignore
            }
        }
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e) {
                // Ignore
            }
        }
    }
%>
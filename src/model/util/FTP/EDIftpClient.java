/*
 * Copyright 2001-2005 The Apache Software Foundation
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package model.util.FTP;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;

import org.apache.commons.net.PrintCommandListener;
import org.apache.commons.net.ftp.FTP;
import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPConnectionClosedException;
import org.apache.commons.net.ftp.FTPReply;

/***
 * This is an example program demonstrating how to use the FTPClient class.
 * This program connects to an FTP server and retrieves the specified
 * file.  If the -s flag is used, it stores the local file at the FTP server.
 * Just so you can see what's happening, all reply strings are printed.
 * If the -b flag is used, a binary transfer is assumed (default is ASCII).
 * <p>
 * Usage: ftp [-s] [-b] <hostname> <username> <password> <remote file> <local file>
 * <p>
 ***/
public class EDIftpClient
{

    public static final String USAGE =
        "Usage: ftp [-s] [-b] <hostname> <username> <password> <remote file> <local file>\n" +
        "\nDefault behavior is to download a file and use ASCII transfer mode.\n" +
        "\t-s store file on server (upload)\n" +
        "\t-b use binary transfer mode\n";
    //public static final void main(String[] arg){
    public void processFTPService(){
    	System.out.println("@@ Getting Exceuted @@");
    	listFilesForFolder(srcfolder);
    }
    final File srcfolder = new File("D:\\TC_Project\\inputFTP");
    final File destfolder = new File("D:\\TC_Project\\ftpStore");
    
    public void listFilesForFolder(final File folder) {
    	
    	for (final File fileEntry : folder.listFiles()) {
    		if (fileEntry.isDirectory()) {
    			listFilesForFolder(fileEntry);
    			}
    		else
    		{
    				System.out.println(fileEntry.getName());
    				processService(fileEntry.getName());
    		
    		}
    	
    	}
    
    } 
    
  
    public void processService(String fileName)
    {	
    	//listFilesForFolder(folder); 
    	
    	
    	String[] args = {"-s" ,"-b", "10.12.1.65", "ftpuser", "ftp@123",fileName,fileName}; //"SBI20657.dbn", "D:\\TC_Project\\inputFTP\\SBI20657.dbn"};
        int base = 0;
        boolean storeFile = false, binaryTransfer = false, error = false;
        String server, username, password, remote, local;
        FTPClient ftp;
        

        for (base = 0; base < args.length; base++)
        {
            if (args[base].startsWith("-s"))
                storeFile = true;
            else if (args[base].startsWith("-b"))
                binaryTransfer = true;
            else
                break;
        }

        if ((args.length - base) != 5)
        {
            System.err.println(USAGE);
           // System.exit(0);
            return;
        }

        server = args[base++];
        username = args[base++];
        password = args[base++];
        remote = args[base++];
        local = args[base];
        local =srcfolder+"\\"+local;
        /*InputStream is;

        try {
			is = new FileInputStream(local);
		} catch (FileNotFoundException e1) {
			// TODO Auto-generated catch block
			//e1.printStackTrace();
			 System.err.println("## No File to Process. ##");
            // System.exit(1);
		}
*/
        File thisFile = new File(local);
        if(thisFile.exists()){
        	
       // }
        ftp = new FTPClient();
        ftp.addProtocolCommandListener(new PrintCommandListener(
                                           new PrintWriter(System.out)));

        try
        {
            int reply;
            ftp.connect(server);
            System.out.println("Connected to " + server + ".");

            // After connection attempt, you should check the reply code to verify
            // success.
            reply = ftp.getReplyCode();

            if (!FTPReply.isPositiveCompletion(reply))
            {
                ftp.disconnect();
                System.err.println("FTP server refused connection.");
                System.exit(1);
            }
        }
        catch (IOException e)
        {
            if (ftp.isConnected())
            {
                try
                {
                    ftp.disconnect();
                }
                catch (IOException f)
                {
                    // do nothing
                }
            }
            System.err.println("Could not connect to server.");
            e.printStackTrace();
           // System.exit(1);
        }

__main:
        try
        {
            if (!ftp.login(username, password))
            {
                ftp.logout();
                error = true;
                break __main;
            }

           // System.out.println("Remote system is " + ftp.getSystemType());

            if (binaryTransfer)
                ftp.setFileType(FTP.BINARY_FILE_TYPE);

            // Use passive mode as default because most of us are
            // behind firewalls these days.
            ftp.enterLocalPassiveMode();

            if (storeFile)
            {
                InputStream input;

                input = new FileInputStream(local);

                ftp.storeFile(remote, input);

                input.close();
            }
            else
            {
                OutputStream output;

                output = new FileOutputStream(local);

                ftp.retrieveFile(remote, output);

                output.close();
            }

            ftp.logout();
            
           /* String afile ="D:\\TC_Project\\inputFTP\\success.txt";
            String toFile ="D:\\TC_Project\\ftpStore\\success.txt";
            afile.renameTo(toFile);
            
            boolean b = renameFile( afile,  toFile);*/
            
     	   /*if(afile.renameTo(new File("D:\\TC_Project\\ftpStore\\"+ afile.getName() ))){
     		System.out.println("File is moved successful!");
     	   }else{
     		System.out.println("File is failed to move!");
     	   }*/
            
				move( new File(srcfolder+"\\"+fileName),  new File(destfolder+"\\"+fileName));
			

        }
        catch (FTPConnectionClosedException e)
        {
            error = true;
            System.err.println("Server closed connection.");
            e.printStackTrace();
        }
        catch (IOException e)
        {
            error = true;
            e.printStackTrace();
        }
        finally
        {
            if (ftp.isConnected())
            {
                try
                {
                    ftp.disconnect();
                }
                catch (IOException f)
                {
                    // do nothing
                }
            }
        }

       // System.exit(error ? 1 : 0);
    }else{
    	System.err.println("### No File to Process ###");
    }
    } // end main
    
    static public  boolean renameFile(String oldname, String newname) {       
		 // File (or directory) with old name       
		 File file = new File(oldname);       
		 // File (or directory) with new name       
		 File file2 = new File(newname);        
		 // Rename file (or directory)      
		 boolean success = file.renameTo(file2);      
		 return success;  
		 } 
    
    
    public static synchronized void move(File src, File dest) throws FileNotFoundException, IOException {
		copy(src, dest);
		if(src.exists()){
			/*try {
				src.wait(30000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}*/
			//src.
			//File file2BDel =  new File("D:\\TC_Project\\inputFTP\\SBI20657.dbn");
			boolean delFlag = src.delete();
			
			System.out.println("### delFlag is :>> "+ delFlag + " for file :>> "+src);
		}
		}


		public static synchronized void copy(File src, File dest) throws IOException {
		InputStream in = new FileInputStream(src);
		OutputStream out = new FileOutputStream(dest);


		byte[] buf = new byte[1024];
		int len;
		while ((len = in.read(buf)) > 0) {
		out.write(buf, 0, len);
		}
		in.close();
		out.close();
		}

}


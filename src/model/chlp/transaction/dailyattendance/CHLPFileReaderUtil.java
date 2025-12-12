/*********************************************************************
*
* File Name:				CHLPFileReaderUtil.java
* Date of Creation:		    30-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					This is the Utility  class for CHLP DailyAttendance
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/
package model.chlp.transaction.dailyattendance;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;

import java.text.SimpleDateFormat;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class CHLPFileReaderUtil {

	private Date date;
	private Calendar cal = Calendar.getInstance();

	public ArrayList readFile(String fileName, String badFileLocation) throws IOException {
		ArrayList<String> list = new ArrayList<String>();
		Set<String> set = new HashSet<String>();
		HashMap<String,String> map = new HashMap<String,String>();
		FileInputStream fstream = null;
		DataInputStream in = null;
		try {
			fstream = new FileInputStream(new File(fileName));
			in = new DataInputStream(fstream);
			BufferedReader br = new BufferedReader(new InputStreamReader(in));
			String strLine = "";
			SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss a");
			 System.out.println
			 ("RDR NO                TTMMSS             DDMMYYYY            EMP CODE      MODE");
			int lineNumber = 0;			
			while ((strLine = br.readLine()) != null) {
				String empcd = removeLeadingZero(strLine.substring(18, 26));
				set.add(strLine);
				map.put(empcd, strLine);
			}
	        //Iterator<String> itr = set.iterator();
			Iterator<String> itr = map.values().iterator();
	        while(itr.hasNext())
	        {
	        	strLine = itr.next();
				lineNumber++;
				int len = strLine.length();				
				if (len >= 26) {				 
					list.add(strLine.substring(0, 4));
					String time = strLine.substring(4, 10);
					String tmp = strLine.substring(10, 18);
					String dd = tmp.substring(0, 2);
					String mm = tmp.substring(2, 4);
					String yyyy = tmp.substring(4, 8);
					String dateStr = dd + "/" + mm + "/" + yyyy;
					setTime(time);
					this.date = cal.getTime();					
					String formattedDate = dateStr + " "
							+ sdf.format(this.date);
					list.add(formattedDate);
					list.add(dateStr);
//					list.add(strLine.substring(18, 26));
					list.add(removeLeadingZero(strLine.substring(18, 26)));
//					list.add(strLine.substring(26, 31));
				} else {
					try {
						if(badFileLocation!=null){
						File file = new File(badFileLocation);
						FileWriter fwriter = new FileWriter(file, true);
						BufferedWriter fbw = new BufferedWriter(fwriter);

						String filename = "FILE@" + fileName + " Line No:"
								+ lineNumber + " DATA : " + strLine;
						fbw.write(filename);
						fbw.newLine();
						fbw.close();
						}
					} catch (Exception e) {
						System.out.println("Error: " + e.getMessage());
					}
				}
	        }	        
			
		} catch (IOException e) {
			System.err.println("Error: " + e.getMessage());
		}finally{
			in.close();
			fstream.close();
		}
		return list;
	}

	private void setTime(String time) {
		cal.set(Calendar.HOUR_OF_DAY, Integer.parseInt(time.substring(0, 2)));
		cal.set(Calendar.MINUTE, Integer.parseInt(time.substring(2, 4)));
		cal.set(Calendar.SECOND, Integer.parseInt(time.substring(4, 6)));
		this.date = cal.getTime();
	}

	private String removeLeadingZero(String param) {
		String result = "";
        if(param.startsWith("00000")){
        	result = param.replaceFirst("00000", "");	
        }else if(param.startsWith("0000")){
        	result = param.replaceFirst("0000", "");
        }
		return result;
	}

}

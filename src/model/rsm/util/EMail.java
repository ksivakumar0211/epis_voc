package model.rsm.util;

import java.util.Properties;
import java.util.StringTokenizer;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class EMail {

	public static void main(String[] args) {

		//String mailSmtpHost = "wmail.dclgroup.com"; //59.162.55.132
		String mailSmtpHost = "59.162.55.138"; //59.162.55.132

		String mailTo = "susim.maiti@in.dclgroup.com;achintya.dey@in.dclgroup.com";
		String mailCc = "susim.maiti@in.dclgroup.com";
		String mailFrom = "susim.maiti@in.dclgroup.com";
		String mailSubject = "Test Mail-RSM";
		String mailText = "Test Mail";

		sendEmail(mailTo, mailCc, mailFrom, mailSubject, mailText, mailSmtpHost);
	}

	/**
	 * @param to {@link String} (e.g. - susim.maiti@in.dclgroup.com;achintya.dey@in.dclgroup.com)
	 * @param cc {@link String}
	 * @param from {@link String}
	 * @param subject {@link String}
	 * @param text {@link String}
	 * @param smtpHost {@link String}(e.g. -  59.162.55.138 )
	 */
	public static void sendEmail(String to, String cc, String from, String subject, String text, String smtpHost) {
		try {
			Properties properties = new Properties();
			properties.put("mail.smtp.host", smtpHost);
			Session emailSession = Session.getDefaultInstance(properties);

			Message emailMessage = new MimeMessage(emailSession);
			
			StringTokenizer tos = new StringTokenizer(to, ",;");
			while(tos.hasMoreElements()){
				emailMessage.addRecipient(Message.RecipientType.TO, new InternetAddress(tos.nextElement().toString()));
			}
			
			StringTokenizer ccs = new StringTokenizer(cc, ",;");
			while(ccs.hasMoreElements()){
				emailMessage.addRecipient(Message.RecipientType.CC, new InternetAddress(ccs.nextElement().toString()));
			}
			
			emailMessage.setFrom(new InternetAddress(from));
			emailMessage.setSubject(subject);
			emailMessage.setText(text);

			emailSession.setDebug(true);

			Transport.send(emailMessage);
		} catch (AddressException e) {
			e.printStackTrace();
		} catch (MessagingException e) {
			e.printStackTrace();
		}
	}
}

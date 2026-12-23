package Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import jakarta.mail.Address;
import jakarta.mail.BodyPart;
import jakarta.mail.Folder;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.Part;
import jakarta.mail.Session;
import jakarta.mail.Store;
import jakarta.mail.internet.MimeMultipart;

public class CommonUtils 
{
	private static Properties prop;
	// Configuration
    private static final String GMAIL_USER = "majumdarnirupam1998@gmail.com";
    private static final String GMAIL_APP_PASSWORD = "kipf iseb skjm cipu"; // Google App Password
	public static String randomEmailGenerate()
	{
		Date date = new Date();
		return date.toString().replaceAll("\\s","").replaceAll("\\:","") + "@gmail.com";
	}
	public static String randomPasswordGenerate() {
        String password = RandomStringUtils.randomAlphanumeric(12);
        return password;
    }
	// element not loaded properly by the time
	public static WebElement getValidationMessage(WebDriver driver, String xpathExpression) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    WebElement element = wait.until(
	        ExpectedConditions.refreshed(
	            ExpectedConditions.visibilityOfElementLocated(By.xpath(xpathExpression))
	        )
	    );
	    return element;
	}
	
	public static void readLatestEmailUsingIMAP() {
        Properties props = new Properties();
        props.put("mail.store.protocol", "imaps");
        props.put("mail.imaps.host", "imap.gmail.com");
        props.put("mail.imaps.port", "993");
        props.put("mail.imaps.ssl.enable", "true");

        try {
            Session session = Session.getDefaultInstance(props, null);
            Store store = session.getStore("imaps");
            store.connect("imap.gmail.com", GMAIL_USER, GMAIL_APP_PASSWORD);

            Folder inbox = store.getFolder("INBOX");
            inbox.open(Folder.READ_ONLY);

            int totalMessages = inbox.getMessageCount();
            if (totalMessages == 0) {
                System.out.println("No emails found in INBOX.");
                return;
            }

            // Fetch the very last (latest) email
            Message latestEmail = inbox.getMessage(totalMessages);

            // 1. Extract Sender
            Address[] senders = latestEmail.getFrom();
            String sender = (senders != null && senders.length > 0) ? senders[0].toString() : "Unknown";

            // 2. Extract Heading (Subject)
            String subject = latestEmail.getSubject();

            // 3. Extract HTML Body
           String htmlBody = extractHtmlContent(latestEmail);

            // ------------------------------------------------------------------
            // 3. CONSOLE OUTPUT
            // ------------------------------------------------------------------
            System.out.println("\n================ EMAIL RECEIVED ================");
            System.out.println("1. SENDER:  " + sender);
            String expectedSender = "\"amazon.in\" <account-update@amazon.in>";
            Assert.assertEquals(sender, expectedSender);
            
            System.out.println("2. HEADING: " + subject);
            String expectedSub = "amazon.in: Password recovery";
            Assert.assertEquals(subject,expectedSub);
            
            System.out.println("3. HTML BODY:\n" + htmlBody);
            String bodyContain = "Someone is attempting to reset the password of your account.";
            Assert.assertTrue(htmlBody.contains(bodyContain));
            System.out.println("================================================\n");

            inbox.close(false);
            store.close();

        } catch (Exception e) {
            System.err.println("IMAP Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
	private static String extractHtmlContent(Part part) throws MessagingException, IOException {
        if (part.isMimeType("text/html")) {
            return (String) part.getContent();
        }

        if (part.isMimeType("multipart/*")) {
            MimeMultipart multipart = (MimeMultipart) part.getContent();
            for (int i = 0; i < multipart.getCount(); i++) {
                BodyPart bodyPart = multipart.getBodyPart(i);
                String result = extractHtmlContent(bodyPart);
                if (result != null) {
                    return result;
                }
            }
        }

        // Fallback for plain text emails
        if (part.isMimeType("text/plain")) {
            return "<pre>" + part.getContent() + "</pre>";
        }

        return null;
    }
	
	// Load config.properties file
	public static Properties loadProperties() throws IOException {
    	prop = new Properties();
        try {
        	FileInputStream fis =
	                new FileInputStream("src/test/resources/config.properties");

	        prop.load(fis);
	        fis.close();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

       return  prop;        
    }

}

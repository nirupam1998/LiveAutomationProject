package tutorialsninja.register;
import jakarta.mail.*;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import jakarta.mail.internet.MimeMultipart;
import java.io.IOException;
//------------------------------------------------------------------
// Use below prompt in Gemini AI:
	//Using IMAP protocol mail is automatic fire in gmail. requirement is write selenium   Java code to read sender of email , Heading, Body of email as HTML format and printing all those three result in console window
// ------------------------------------------------------------------
public class TC_RF_002 
{
	// Configuration
    private static final String GMAIL_USER = "majumdarnirupam1998@gmail.com";
    private static final String GMAIL_APP_PASSWORD = "kipf iseb skjm cipu"; // Google App Password
	@Test
	public static void amazonEmailVarification()
	{
		
		// ------------------------------------------------------------------
        // 1. SELENIUM STEP: Trigger the automated email
        // ------------------------------------------------------------------
        WebDriver driver = new ChromeDriver();
        try {
	            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	            
	            // Navigate to your application page that fires the automated email
	            driver.get("https://www.amazon.in/"); 
	            driver.manage().window().maximize();
	            driver.findElement(By.xpath("//span[@id='nav-link-accountList-nav-line-1']")).click();
	            driver.findElement(By.xpath("//input[@id='ap_email_login']")).sendKeys("majumdarnirupam1998@gmail.com");
	            driver.findElement(By.xpath("//input[@type='submit']")).click();
	            Thread.sleep(5000);
	            driver.findElement(By.xpath("//a[@id='auth-fpp-link-bottom']")).click();
	            driver.findElement(By.xpath("//input[@id='continue']")).click();
	            System.out.println("Selenium triggered the email action. Waiting for email to arrive...");
	            
	            //Give Gmail 5-10 seconds to process and deliver the email
	            Thread.sleep(8000); 

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
          driver.quit(); // Close Selenium browser session
        }

        // ------------------------------------------------------------------
        // 2. IMAP STEP: Fetch and print email details from Gmail
        // ------------------------------------------------------------------
        readLatestEmailUsingIMAP();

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

    /**
     * Helper method to parse multipart email structure to retrieve raw HTML.
     */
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
}


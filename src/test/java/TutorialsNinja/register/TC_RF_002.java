package TutorialsNinja.register;

import java.time.Duration;
import java.util.Properties;

import javax.mail.BodyPart;
import javax.mail.Flags;
import javax.mail.Folder;
import javax.mail.Message;
import javax.mail.Session;
import javax.mail.Store;
import javax.mail.internet.MimeMultipart;
import javax.mail.search.FlagTerm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_RF_002 {

    @Test
	public void VerifyConfirmationEmail() {
		
		WebDriver driver =new ChromeDriver();
		if (driver == null) {
		    System.out.println("Driver not initialized!");
		    return;
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get("https://www.amazon.in/");
		driver.findElement(By.className("a-button-text")).click();
		driver.findElement(By.xpath("//span[text()='Hello, sign in']")).click();
		driver.findElement(By.id("ap_email_login")).sendKeys("tahsinmartbd@gmail.com");
		driver.findElement(By.id("continue")).click();
		driver.findElement(By.linkText("Forgot password?")).click();
		//driver.findElement(By.id("ap_email")).sendKeys("tahsinmartbd@gmail.com");
		driver.findElement(By.id("continue")).click();
		System.out.println("Halting the program intentionally for 10 seconds.");
		try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		String email = "tahsinmartbd@gmail.com";
		String appPasscode = "sfvg ecja rnxx atzy";
		String link = null;
		
		System.out.println("Halting the program intentionally for 10 seconds.");
		
		try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		// Gmail IMAP configuration
        String host = "imap.gmail.com";
        String port = "993";
        String username = email; // Your Gmail address
        String appPassword = appPasscode; // Your app password
        String expectedSubject = "amazon.in: Password recovery";
        String expectedFromEmail = "\"amazon.in\" <account-update@amazon.in>";
        String expectedBodyContent = "Someone is attempting to reset the password of your account.";

        try {
            // Mail server connection properties
            Properties properties = new Properties();
            properties.put("mail.store.protocol", "imaps");
            properties.put("mail.imap.host", host);
            properties.put("mail.imap.port", port);
            properties.put("mail.imap.ssl.enable", "true");
           
            // Connect to the mail server
            Session emailSession = Session.getDefaultInstance(properties);
            Store store = emailSession.getStore("imaps");
            store.connect(host, username, appPassword); // replace email password with App password
            
            // Open the inbox folder
            Folder inbox = store.getFolder("INBOX");
            inbox.open(Folder.READ_ONLY);
            
            // Search for unread emails
            Message[] messages = inbox.search(new FlagTerm(new Flags(Flags.Flag.SEEN), false));
            
            boolean found = false;
            for(int i = messages.length - 1; i >= 0; i--) {
            	
            	Message message = messages[i];
            
                if (message.getSubject().contains("amazon.in: Password recovery")) {
                    found = true;
                   
                    System.out.println("Email Subject: " + message.getSubject());
                    Assert.assertEquals(message.getSubject(), expectedSubject);
                   // Assert.assertEquals(message.getSubject(),expectedSubject);
                    System.out.println("Email From: " + message.getFrom()[0].toString());
                   Assert.assertEquals(message.getFrom()[0].toString(),expectedFromEmail);
                  String emailBody = getTextFromMessage(message);
                  Assert.assertTrue(emailBody.contains(expectedBodyContent));
                  //  System.out.println("Email Body: " + getTextFromMessage(message));
                  //  System.out.println("-----------------------------");
                    String[] ar = emailBody.split("The link provided in this email starts with “https://www.amazon.in”. If you prefer, copy the following link and paste it into a browser to view.<br aria-hidden=\"true\"><br aria-hidden=\"true\">");
                 String linkPart = ar[1];
                 String[] arr = linkPart.split("</p>");
                // System.out.println(arr[0]);
                 link = arr[0];
                    break;
                }
            }

            if (!found) {
                System.out.println("No confirmation email found.");
            }

            // Close the store and folder objects
            inbox.close(false);
            store.close();

        }catch(Exception e) {
        	e.printStackTrace();
        }
        
        driver.navigate().to(link);
        Assert.assertTrue(driver.findElement(By.name("customerResponseDenyButton")).isDisplayed());
        
        
        
      //  Assert.assertTrue(driver.findElement(By.name("customerResponseDenyButton")).isDisplayed());
        
      driver.quit();
       
	}

	 private static String getTextFromMessage(Message message) throws Exception {
	        String result = "";
	        if (message.isMimeType("text/plain")) {
	            result = message.getContent().toString();
	        } else if (message.isMimeType("text/html")) {
	            result = message.getContent().toString();
	        } else if (message.isMimeType("multipart/*")) {
	            MimeMultipart mimeMultipart = (MimeMultipart) message.getContent();
	            result = getTextFromMimeMultipart(mimeMultipart);
	        }
	        return result;
    }
	 
	 private static String getTextFromMimeMultipart(MimeMultipart mimeMultipart) throws Exception {
	        StringBuilder result = new StringBuilder();
	        int count = mimeMultipart.getCount();
	        for (int i = 0; i < count; i++) {
	            BodyPart bodyPart = mimeMultipart.getBodyPart(i);
	            if (bodyPart.isMimeType("text/plain")) {
	                result.append(bodyPart.getContent());
	            } else if (bodyPart.isMimeType("text/html")) {
	                result.append(bodyPart.getContent());
	            } else if (bodyPart.getContent() instanceof MimeMultipart) {
	                result.append(getTextFromMimeMultipart((MimeMultipart) bodyPart.getContent()));
	            }
	        }
	        return result.toString();
	 }

}
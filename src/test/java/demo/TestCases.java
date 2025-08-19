package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;
import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
  ChromeDriver driver;

  /*
   * TODO: Write your tests here with testng @Test annotation.
   * Follow `testCase01` `testCase02`... format or what is provided in
   * instructions
   */
  @Test
  public void testCase01() throws InterruptedException {
    driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
    Thread.sleep(4000);
    // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    WebElement nameInputBox = driver.findElement(
        By.xpath("//*[@id=\"mG61Hd\"]/div[2]/div/div[2]/div[1]/div/div/div[2]/div/div[1]/div/div[1]/input"));

    System.out.println("wait 1");
    Thread.sleep(2000);
    Wrappers.enterText(nameInputBox, "Crio Learner");

    WebElement PracticingAutomationTextArea = driver.findElement(By.xpath("//textarea[contains(@class,'tL9Q4c')]"));
    String practicingAutomationText = "I want to be the best QA Engineer!";
    String epochTimeString = Wrappers.getEpochTimeAsString();
    // Thread.sleep(5000);
    System.out.println("wait 2");
    Wrappers.enterText(PracticingAutomationTextArea, practicingAutomationText + " " + epochTimeString);

    // select radio button for experience
    Thread.sleep(3000);
    System.out.println("wait 3");
    Wrappers.radioButton(driver, "6 - 10");

    // select checkbox for skills
     Thread.sleep(3000);
    System.out.println("wait 4");
    // List<String> tools = new
    // ArrayList<>(Arrays.asList("Java","Selenium","TestNG"));
    Wrappers.checkBox(driver, "Java");
    Wrappers.checkBox(driver, "Selenium");
    Wrappers.checkBox(driver, "TestNG");

    // click on dropdown
    // div[contains(@class,'DEH1R')]
    WebElement dropdownWebElement = driver.findElement(By.xpath("//div[contains(@class,'DEh1R')]"));
    Thread.sleep(3000);
    System.out.println("wait 5");
    Wrappers.clickOnElement(driver, dropdownWebElement);
    //Wrappers.dropDownClick(driver, "Mrs");
    List<WebElement> dropdownList = driver
        .findElements(By.xpath("//div[contains(@class,'ncFHed')]/div[@aria-selected='false']"));

    // 2nd approach for xpath for dropdown is
    // //div[contains(@class,'ncFHed')]//span[not(contains(text(),'Choose'))]

    Wrappers.dropDownClickByLoop(dropdownList, "Mrs");

    // Enter 7 days ago date
    WebElement dateInputBox = driver.findElement(By.xpath("//input[@type='date']"));
    String sevenDaysAgoDate = Wrappers.getDateSevenDaysAgo(7);
    Thread.sleep(3000);
    System.out.println("wait 6");
    Wrappers.enterText(dateInputBox, sevenDaysAgoDate);

    // enter current time in hour minute
    WebElement hourElement = driver.findElement(By.xpath("//input[@aria-label='Hour']"));
    WebElement minuteElement = driver.findElement(By.xpath("//input[@aria-label='Minute']"));
    WebElement submitElement = driver.findElement(By.xpath("//div[@class='lRwqcd']/div"));

    Wrappers.enterText(hourElement, "07");
    Wrappers.enterText(minuteElement, "30");
    Wrappers.clickOnElement(driver, submitElement);
    Thread.sleep(3000);
    System.out.println("wait 7");

    // Click submit
Wrappers.clickOnElement(driver, submitElement);

    // Explicit wait for the success message
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
WebElement successMsgElement = wait.until(
    ExpectedConditions.visibilityOfElementLocated(
        By.xpath("//div[contains(@class,'vHW8K')]")
    )
);
///html/body/div[1]/div[2]/div[1]/div/div[3]
    //WebElement successMsgElement = driver.findElement(By.xpath("//div[contains(@class,'vHW')]"));
    // String expectedSuccessMsg = "Thanks for your response, Automation Wizard!";
    //String successMessage = successMsgElement.getText();
    

    String successMessage = successMsgElement.getText();
System.out.println("Final success message: " + successMessage);
System.out.println(successMsgElement.getText());
  }

  /*
   * Do not change the provided methods unless necessary, they will help in
   * automation and assessment
   */
  @BeforeTest
  public void startBrowser() {
    System.setProperty("java.util.logging.config.file", "logging.properties");

    // NOT NEEDED FOR SELENIUM MANAGER
    // WebDriverManager.chromedriver().timeout(30).setup();

    ChromeOptions options = new ChromeOptions();
    LoggingPreferences logs = new LoggingPreferences();

    logs.enable(LogType.BROWSER, Level.ALL);
    logs.enable(LogType.DRIVER, Level.ALL);
    options.setCapability("goog:loggingPrefs", logs);
    options.addArguments("--remote-allow-origins=*");

    System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

    driver = new ChromeDriver(options);

    driver.manage().window().maximize();
    // Navigate to google form

    driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");

    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
  }

  @AfterTest
  public void endTest() {
    // driver.close();
    // driver.quit();

  }
}
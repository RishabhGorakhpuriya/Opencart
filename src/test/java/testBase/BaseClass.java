package testBase;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;
import org.testng.annotations.Parameters;

public class BaseClass {
    public Logger logger;
    static public WebDriver driver;
    public Properties p;

    @BeforeClass(groups = {"Sanity", "Regression", "Master"})
    @Parameters({"os", "browser"})
    public void setUp(String os, String br) throws FileNotFoundException, IOException {

        // loading properties file
        FileReader file = new FileReader("./src//test//resources/config.properties");
        p = new Properties();
        p.load(file);

        logger = (Logger) LogManager.getLogger(this.getClass());

        if(p.getProperty("execution_env").equalsIgnoreCase("remote")){
            String huburl = "http://localhost:4444";
            DesiredCapabilities cap = new DesiredCapabilities();

            if(os.equalsIgnoreCase("window")){
                cap.setPlatform(Platform.WIN11);
            }
            else if(os.equalsIgnoreCase("mac")){
                cap.setPlatform(Platform.MAC);
            }else if(os.equalsIgnoreCase("linux")){
                cap.setPlatform(Platform.LINUX);
            }else{
                System.out.println("No matching os");
                return;
            }
            switch (br.toLowerCase()) {

                case "chrome":
                    ChromeOptions chrome = new ChromeOptions();
                    driver = new RemoteWebDriver(new URL(huburl), chrome);
                    break;

                case "firefox":
                    FirefoxOptions firefox = new FirefoxOptions();
                    driver = new RemoteWebDriver(new URL(huburl), firefox);
                    break;

                case "edge":
                    EdgeOptions edge = new EdgeOptions();
                    driver = new RemoteWebDriver(new URL(huburl), edge);
                    break;
                default:
                   System.out.println("No matching browser");
                   return;
            }

//            switch (br.toLowerCase()){
//                case "chrome" : cap.setBrowserName("chrome"); break;
//                case "edge" : cap.setBrowserName("edge"); break;
//                case "firefox" : cap.setBrowserName("firefox"); break;
//                default:
//                    System.out.println("No matching browser");
//                    return;
//            }
//
//            driver = new RemoteWebDriver(new URL(huburl), cap);

        }

        if(p.getProperty("execution_env").equalsIgnoreCase("local")){
            switch (br.toLowerCase()){
                case "chrome" : driver = new ChromeDriver(); break;
                case "edge" : driver = new EdgeDriver(); break;
                case "firefox" : driver = new FirefoxDriver(); break;
                default:
                    System.out.println("Invalid browser name"); return;
            }
        }

        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(p.getProperty("url2"));
        driver.manage().window().maximize();
    }

    @AfterClass(groups = {"Sanity", "Regression", "Master"})
    public void tearDown(){
        driver.quit();
    }


    public String randomString(){
        return RandomStringUtils.randomAlphabetic(5);
    }

    public String randomNumber(){
        return RandomStringUtils.randomNumeric(10);
    }

    public String randomAlphanumeric(){
        String generatestring = RandomStringUtils.randomAlphabetic(4);
        String generateNumber = RandomStringUtils.randomNumeric(3);
        return (generatestring+"@"+generateNumber);
    }

    public String captureScreen(String tname) throws IOException{
        String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File sourceFile = screenshot.getScreenshotAs(OutputType.FILE);
        String targetFilePath = System.getProperty("user.dir") + "\\screenshorts\\" + tname  + "_" + timeStamp + ".png";
        File targetFile = new File(targetFilePath);
        sourceFile.renameTo(targetFile);
        return targetFilePath;
    }
}

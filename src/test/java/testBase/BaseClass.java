package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
    public static WebDriver driver;
    public Properties p;

    @SuppressWarnings("deprecation")
	@BeforeClass(groups = {"Sanity", "Regression", "Master"})
    @Parameters({"os", "browser"})
    public void setup(String os, String br) throws IOException {
        // Load configuration file
        FileReader file = new FileReader("./src/test/resources/config.properties");
        p = new Properties();
        p.load(file);

        String execEnv = p.getProperty("execution_env").toLowerCase();

        try {
            if (execEnv.equals("remote")) {
                // ✅ Remote execution (Docker Selenium Grid)
                System.out.println("🔹 Running tests on remote Selenium Grid...");
                String gridURL = "http://localhost:4444/wd/hub";

                switch (br.toLowerCase()) {
                    case "chrome":
                        ChromeOptions chromeOptions = new ChromeOptions();
                        driver = new RemoteWebDriver(new URL(gridURL), chromeOptions);
                        break;

                    case "edge":
                        EdgeOptions edgeOptions = new EdgeOptions();
                        driver = new RemoteWebDriver(new URL(gridURL), edgeOptions);
                        break;

                    case "firefox":
                        FirefoxOptions firefoxOptions = new FirefoxOptions();
                        driver = new RemoteWebDriver(new URL(gridURL), firefoxOptions);
                        break;

                    default:
                        throw new IllegalArgumentException("Invalid browser: " + br);
                }
            } 
            else if (execEnv.equals("local")) {
                // ✅ Local execution
                System.out.println("🔹 Running tests locally...");
                switch (br.toLowerCase()) {
                    case "chrome":
                        driver = new ChromeDriver();
                        break;
                    case "edge":
                        driver = new EdgeDriver();
                        break;
                    case "firefox":
                        driver = new FirefoxDriver();
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid Browser: " + br);
                }
            } 
            else {
                throw new IllegalArgumentException("Invalid execution environment: " + execEnv);
            }

            // ✅ Common setup
            driver.manage().deleteAllCookies();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.get(p.getProperty("appURL"));
            driver.manage().window().maximize();

            System.out.println("✅ Browser launched successfully: " + br);
            System.out.println("🌐 Application URL: " + p.getProperty("appURL"));
            System.out.println("🔸 Session ID: " + ((RemoteWebDriver) driver).getSessionId());

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("❌ Failed to initialize the driver. Cause: " + e.getMessage());
        }
    }

    @AfterClass(groups = {"Sanity", "Regression", "Master"})
    public void teardown() {
        if (driver != null) {
            driver.quit();
            System.out.println("🧹 Browser closed successfully.");
        }
    }

    // 🔠 Utility: Random string
    public String randomString() {
        return RandomStringUtils.randomAlphabetic(5);
    }

    // 🔢 Utility: Random alphanumeric
    public String randomAlphaNumeric() {
        return RandomStringUtils.randomAlphabetic(3) + "@" + RandomStringUtils.randomNumeric(4);
    }

    // 📸 Utility: Capture screenshot+
    public String captureScreen(String tname) throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
        File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
        String targetFilePath = System.getProperty("user.dir") + "/screenshots/" + tname + "_" + timeStamp + ".png";
        File targetFile = new File(targetFilePath);
        sourceFile.renameTo(targetFile);
        return targetFilePath;
    }
}

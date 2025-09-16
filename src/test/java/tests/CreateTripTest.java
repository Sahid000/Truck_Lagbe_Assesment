package tests;

import com.example.pages.CreateTripPage;
import com.example.pages.LoginPage;
import org.openqa.selenium.remote.DesiredCapabilities;




import java.net.MalformedURLException;
import java.net.URL;

public class CreateTripTest {
    private AppiumDriver<MobileElement> driver;

    @BeforeTest
    public void setUp() throws MalformedURLException {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "Android");
        caps.setCapability("automationName", "UiAutomator2");
        caps.setCapability("deviceName", "AndroidEmulator");
        caps.setCapability("appPackage", "tg.truckuser");   // Truck Lagbe user app
        caps.setCapability("appActivity", "tg.truckuser.MainActivity");
        caps.setCapability("autoGrantPermissions", true);

        driver = new AndroidDriver<>(new URL("http://127.0.0.1:4723/wd/hub"), caps);
    }

    @Test
    public void testCreateTrip() {
        LoginPage login = new LoginPage(driver);
//        login.enterPhone("017XXXXXXXX");
//        login.clickSendOtp();
//        login.enterOtp("123456"); // test OTP
//
//        CreateTripPage trip = new CreateTripPage(driver);
//        trip.startCreateTrip();
//        trip.setPickup("Mohakhali DOHS");
//        trip.setDrop("Rangpur Sadar");
//        trip.setDescription("অ্যাপ টেস্ট করছিলাম");
//        trip.submitTrip();
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

// PROVIDED TO CANDIDATES - review, then place in your Katalon project as
// Keywords/custom/LoginHelper.groovy
//
// Question 3 states that a helper already performs a login and returns the
// observed outcome. This is that helper. It drives the local target site and
// returns "SUCCESS" or "FAILURE".
//
// Your job in Question 3 is to implement runLoginDataDriven(csvPath), which
// calls attemptLogin once per CSV row and reports every mismatch.

package custom

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.support.ui.ExpectedCondition
import org.openqa.selenium.support.ui.WebDriverWait

import java.time.Duration

class LoginHelper {

    /** Base URL of the local target site. */
    static final String BASE_URL = 'http://127.0.0.1:4173'

    /** How long to wait for the login API to answer before giving up. */
    private static final int RESULT_TIMEOUT_SECONDS = 10

    /** The page shows this while the login request is still in flight. */
    private static final String IN_PROGRESS_TEXT = 'Signing in...'

    /**
     * Builds a Test Object from a plain id attribute, so this helper does not
     * depend on anything existing in the Object Repository.
     */
    private static TestObject byId(String id) {
        TestObject object = new TestObject()
        object.addProperty('id', ConditionType.EQUALS, id)
        return object
    }

    /**
     * Performs a login against the local target site and reports the outcome.
     *
     * @param username the username to enter
     * @param password the password to enter
     * @return "SUCCESS" when the welcome message appears, otherwise "FAILURE"
     */
    @Keyword
    String attemptLogin(String username, String password) {
        WebUI.navigateToUrl(BASE_URL + '/login')

        WebUI.setText(byId('username'), username)
        WebUI.setText(byId('password'), password)
        WebUI.click(byId('sign-in'))

        String message = waitForResultMessage()

        return message == 'Welcome, ' + username + '.' ? 'SUCCESS' : 'FAILURE'
    }

    /**
     * Polls the status line until it stops showing "Signing in...".
     *
     * The login is asynchronous, so reading the status line straight after the
     * click can catch the in-progress text and report a false FAILURE for
     * credentials that are actually valid. This waits for the page itself to
     * settle: no fixed sleep, and the wait ends as soon as the outcome appears.
     */
    private static String waitForResultMessage() {
        WebDriver driver = DriverFactory.getWebDriver()

        // Selenium 4 accepts a Duration; the old (WebDriver, long) constructor is gone.
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds((long) RESULT_TIMEOUT_SECONDS))
        wait.until({ WebDriver current ->
            String text = current.findElement(By.id('message')).getText()
            return text != null && !text.trim().isEmpty() && !text.contains(IN_PROGRESS_TEXT)
        } as ExpectedCondition)

        return driver.findElement(By.id('message')).getText().trim()
    }
}

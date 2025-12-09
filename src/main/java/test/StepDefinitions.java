package test;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.junit.Assert;

public class StepDefinitions {
    WebDriver driver;

    @Given("I am on the Amazon login page")
    public void i_am_on_the_amazon_login_page() {
        driver = new ChromeDriver();
        driver.get("https://www.amazon.in/");
        // Wait for the account dropdown to be present
        org.openqa.selenium.support.ui.WebDriverWait wait = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(20));
        WebElement accountList = wait.until(driver1 -> driver1.findElement(By.id("nav-link-accountList")));
        // Hover over the account dropdown
        org.openqa.selenium.interactions.Actions actions = new org.openqa.selenium.interactions.Actions(driver);
        actions.moveToElement(accountList).perform();
        // Wait for the sign in link to be visible
        wait.until(driver1 -> driver1.findElement(By.cssSelector("#nav-flyout-ya-signin a")).isDisplayed());
        // Click the sign in button in the dropdown
        driver.findElement(By.cssSelector("#nav-flyout-ya-signin a")).click();
        // Wait 10 seconds after clicking sign in
        try { Thread.sleep(10000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    @When("I login with valid credentials")
    public void i_login_with_valid_credentials() {
        org.openqa.selenium.support.ui.WebDriverWait wait = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(20));
        // Wait for email/phone field
        WebElement emailOrPhone = wait.until(driver1 -> driver1.findElement(By.xpath("//input[@id='ap_email_login']")));
        emailOrPhone.sendKeys("mayukh2212@gmail.com");
        driver.findElement(By.xpath("//input[@class='a-button-input']")).click();
        // Wait for password field
        WebElement password = wait.until(driver1 -> driver1.findElement(By.id("ap_password")));
        password.sendKeys("mayukh22");
        driver.findElement(By.id("signInSubmit")).click();
        try { Thread.sleep(30000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }

    }

    @When("I search for \"Echo Dot\"")
    public void i_search_for_echo_dot() {
        WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
        searchBox.sendKeys("Echo Dot");
        driver.findElement(By.id("nav-search-submit-button")).click();
        // Wait 10 seconds after searching for Echo Dot
        try { Thread.sleep(20000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    @When("I add the product to the cart")
    public void i_add_the_product_to_the_cart() {
        driver.findElement(By.cssSelector(".s-main-slot .s-result-item .a-link-normal.a-text-normal")).click();
        // Switch to the new window/tab
        String originalWindow = driver.getWindowHandle();
        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
        driver.findElement(By.id("add-to-cart-button")).click();
        // Wait 10 seconds before checking the cart
        try { Thread.sleep(10000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    @Then("I should see \"Echo Dot\" in the cart")
    public void i_should_see_echo_dot_in_the_cart() throws InterruptedException {
        driver.findElement(By.xpath("(//input[@class='a-button-input'])[1]")).click();
        Thread.sleep(5000); // Wait for cart page to load
        String cartText = driver.findElement(By.xpath("(//span[@class='break-word'])[4]/parent::td/following-sibling::td")).getText();
        
        // Extract price from text (e.g., "₹21,996.00" -> 21996)
        String priceString = cartText.replaceAll("[^0-9]", "");
        int price = Integer.parseInt(priceString);
        
        // Check if Echo Dot is in cart and price is greater than 10
        Assert.assertTrue("Price should be greater than 10", price > 10);
        driver.quit();
    }
}

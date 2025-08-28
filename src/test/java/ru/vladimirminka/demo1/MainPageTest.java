package ru.vladimirminka.demo1;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;
import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import java.util.ArrayList;
import java.util.List;

public class MainPageTest {
    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.get("https://www.bing.com/");
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void search() {

//        String input = "Java";
//        WebElement searchField = driver.findElement(By.cssSelector("#sb_form_q"));
//        searchField.sendKeys(input);
//        searchField.submit();
//        WebElement searchPageField = driver.findElement(By.cssSelector("#sb_form_q"));
//        assertEquals(input, searchPageField.getAttribute("value"));

        // что ищем
        String input = "https://www.selenium.dev/  ";

        // Находим поле поиска
        WebElement searchField = driver.findElement(By.cssSelector("#sb_form_q"));
        searchField.sendKeys(input);
        searchField.submit();

        // Явное ожидание
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("#sb_form_q")));

        // Повторно ищем
        WebElement searchPageField = driver.findElement(By.cssSelector("#sb_form_q"));

        // Сравниваем значение
        assertEquals(input, searchPageField.getAttribute("value"));

        // Ожидаем результатов видимости
        List<WebElement> results = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".b_algo a"))
        );

        // Кликаем по первому результату
        searchSelenium(results, 0);
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        if (tabs.size() > 1) {
            driver.switchTo().window(tabs.get(1));
        }

    }

    // метод поиска seleniumdev
    private void searchSelenium(List<WebElement> elements, int index) {
        if (elements == null || elements.isEmpty()) {
            throw new IllegalArgumentException("Список элементов пуст или null");
        }

        WebElement webElement = elements.get(index);
        System.out.println("Клик: " + webElement.getText());
        webElement.click();
    }
}


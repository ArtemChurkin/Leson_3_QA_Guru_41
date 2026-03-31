import com.codeborne.selenide.Condition;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.TypeOptions.text;

/**
 *
 */
public class SelenideSearchTestsExample {
    @Test
    void seccesfulSearchTest(){
        open("https://www.google.com/");

        $("[name=example]").shouldBe(visible, Duration.ofSeconds(10)); // добавили условие что должен быть видимый элемент ждём 10 секунд

        $("[name=q]").setValue("selenide").pressEnter();
        $("[id=search]").shouldHave(Condition.text("https://selenide.org"));

                //shouldHave(text ("https://selenide.org"));
    }
}

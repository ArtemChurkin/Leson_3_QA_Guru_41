package tests.examples;

import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class CssXpathExamples {

    void cssXpath (){
        //<input type="email" class="inputtext login_forn_input_box" name="email" data-testid="email id="email">  data-testid="email" - желаемый отдельный селектор
        $("[data-testid=email]").setValue("111");
        $(by("data-testid","email")).setValue("111");
        $x("//*[@data-testid='email']").setValue("111");

        //<input type="email" class="inputtext login_forn_input_box" name="email" id="email"> если есть id
        $("[id=email]").setValue("111");
        $(by("id", "email")).setValue("111");
        $(byId("email")).setValue("111");
        $("#email").setValue("111");       // сокращённый вариант
        $x("//*[@id='email']").setValue("111");

        //<input type="email" class="inputtext login_forn_input_box" name="email" > если нет id
        $("[name=email]").setValue("111");
        $(by("name","email")).setValue("111");
        $(byName("email")).setValue("111");
        $("input[name=email]").setValue("111");
        $x("//*[@name='email']").setValue("111");

        //<input type="email" class="inputtext login_forn_input_box"> name тоже нет
        $("[class=inputtext][class=login_forn_input_box]").setValue("111");
        $(".login_forn_input_box").setValue("111");     // -сокращённый вариант для классов
        $(byClassName("login_forn_input_box")).setValue("111");
        $("inputtext.login_forn_input_box").setValue("111");
        $("input.inputtext.login_forn_input_box").setValue("111");
        $x("//input[@class='inputtext'][@class='login_forn_input_box']").setValue("111");

        // <div class="inputtext">
        //       <input type="email" class="login_forn_input_box">
        // </div>
        $(".login_forn_input_box").setValue("111");
        $("inputtext .login_forn_input_box").setValue("111"); // появился пробел и начинается поиск в дочерних элементах
        $(".inputtext").$("login_forn_input_box").setValue("111");
        $("div.inputtext input.login_forn_input_box").setValue("111");

        //<div>Hello, qa.guru!</div>
        $x("//*[@text()='Hello, qa.guru!']"); // bad practice
        $x("//*[containstext(text()='Hello, qa.guru!')]"); // рабочий метод поиска текста для xPath
        $(byText("Hello, qa.guru!")); // удобный вариант поиска по тексту от Selenide
        $(withText("llo, qa.g");  // поиск по части текста












    }
}

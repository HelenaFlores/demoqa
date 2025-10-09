import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class DemoQaTests {

    @BeforeAll
    static void beforeAll() {
        Configuration.browserSize = "1920x1080";
        Configuration.baseUrl = "https://demoqa.com";
        Configuration.pageLoadStrategy = "eager";
    }
    @Test
    void practicFormWithAllFieldsTest() {
        open("/automation-practice-form");
        $("#firstName").setValue("Artem");
        $("#lastName").setValue("Turcanov");
        $("#userEmail").setValue("a.turcanov@mail.ru");
        $("#genterWrapper").$(byText("Other")).click();
        $("#userNumber").setValue("9283746576");
        $("#dateOfBirthInput").click();
        $(".react-datepicker__year-select").$(byText("2013")).click();
        $(".react-datepicker__month-select").$(byText("March")).click();
        $(".react-datepicker__month").$(byText("3")).click();
        $("#subjectsInput").setValue("civics").pressEnter();
        $("#hobbiesWrapper").$(byText("Reading")).click();
        $("#hobbiesWrapper").$(byText("Music")).click();
        $("#uploadPicture").uploadFromClasspath("pes2.jpg");
        $("#currentAddress").setValue("3 Kudeevski street");
        $("#react-select-3-input").setValue("NCR").pressEnter();
        $("#react-select-4-input").setValue("Delhi").pressEnter();

        $("#submit").click();

        //asserts
        $(".table-responsive").shouldHave(text("Artem"));
        $(".table-responsive").shouldHave(text("Turcanov"));
        $(".table-responsive").shouldHave(text("a.turcanov@mail.ru"));
        $(".table-responsive").shouldHave(text("Other"));
        $(".table-responsive").shouldHave(text("9283746576"));
        $(".table-responsive").shouldHave(text("03 March,2013"));
        $(".table-responsive").shouldHave(text("Reading, Music"));
        $(".table-responsive").shouldHave(text("pes2.jpg"));
        $(".table-responsive").shouldHave(text("3 Kudeevski street"));
        $(".table-responsive").shouldHave(text("NCR"));
        $(".table-responsive").shouldHave(text("Delhi"));
    }
}

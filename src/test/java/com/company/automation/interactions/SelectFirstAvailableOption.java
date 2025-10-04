package com.company.automation.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class SelectFirstAvailableOption implements Interaction {

    private final Target dropdown;

    public SelectFirstAvailableOption(Target dropdown) {
        this.dropdown = dropdown;
    }

    public static SelectFirstAvailableOption from(Target dropdown) {
        return Tasks.instrumented(SelectFirstAvailableOption.class, dropdown);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebElement element = dropdown.resolveFor(actor);
        Select select = new Select(element);
        List<WebElement> options = select.getOptions();

        for (WebElement option : options) {
            String value = option.getAttribute("value");
            boolean disabled = Boolean.parseBoolean(option.getAttribute("disabled"));
            if (!disabled && value != null && !value.trim().isEmpty() && !"-1".equals(value)) {
                select.selectByValue(value);
                return;
            }
        }

        throw new IllegalStateException("No selectable options found for " + dropdown.getName());
    }
}

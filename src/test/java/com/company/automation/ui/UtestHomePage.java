package com.company.automation.ui;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

public class UtestHomePage extends PageObject {

    public static final String HOME_PAGE_URL = "https://www.utest.com/";

    public static final Target JOIN_NOW_HEADER_BUTTON = Target
            .the("Join Now button in the top navigation bar")
            .locatedBy("a.unauthenticated-nav-bar__sign-up");

    public static final Target JOIN_TODAY_CTA = Target
            .the("Get Started hero call to action")
            .locatedBy("//a[@href='/signup/personal']//button[span[normalize-space()='Get Started'] or normalize-space()='Get Started']");

    public static final Target ACCEPT_COOKIES = Target
            .the("Accept cookies banner button")
            .locatedBy("#onetrust-accept-btn-handler");
}
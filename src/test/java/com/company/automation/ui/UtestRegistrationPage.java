package com.company.automation.ui;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

public class UtestRegistrationPage extends PageObject {

    public static final Target FIRST_NAME = Target.the("first name field")
            .locatedBy("#firstName");

    public static final Target LAST_NAME = Target.the("last name field")
            .locatedBy("#lastName");

    public static final Target EMAIL = Target.the("email field")
            .locatedBy("#email");

    public static final Target BIRTH_MONTH = Target.the("birth month selector")
            .locatedBy("#birthMonth");

    public static final Target BIRTH_DAY = Target.the("birth day selector")
            .locatedBy("#birthDay");

    public static final Target BIRTH_YEAR = Target.the("birth year selector")
            .locatedBy("#birthYear");

    public static final Target PERSONAL_NEXT_BUTTON = Target.the("Next: Location button")
            .locatedBy("//button[./span[contains(normalize-space(.),'Next: Location')]]");

    public static final Target CITY = Target.the("city field")
            .locatedBy("#city");

    public static final Target CITY_AUTODETECTED = Target.the("city autodetected badge")
            .locatedBy("//label[@for='city']/ancestor::div[contains(@class,'form-group')]//span[contains(@class,'check-mark')]");

    public static final Target ZIP = Target.the("zip or postal code field")
            .locatedBy("#zip");

    public static final Target ZIP_AUTODETECTED = Target.the("postal code autodetected badge")
            .locatedBy("//label[@for='zip']/ancestor::div[contains(@class,'form-group')]//span[contains(@class,'check-mark')]");

    public static final Target COUNTRY = Target.the("country selector")
            .locatedBy("#countryId");

    public static final Target COUNTRY_AUTODETECTED = Target.the("country autodetected badge")
            .locatedBy("//label[@for='countryId']/ancestor::div[contains(@class,'form-group')]//span[contains(@class,'check-mark')]");

    public static final Target STATE = Target.the("state selector")
            .locatedBy("#stateId");

    public static final Target ADDRESS_NEXT_BUTTON = Target.the("Next: Devices button")
            .locatedBy("//button[./span[contains(normalize-space(.),'Next: Devices')]]");

    public static final Target COMPUTER_OS = Target.the("computer operating system selector")
            .locatedBy("#osId");

    public static final Target COMPUTER_OS_VERSION = Target.the("computer OS version selector")
            .locatedBy("#osVersionId");

    public static final Target COMPUTER_LANGUAGE = Target.the("computer language selector")
            .locatedBy("#osLanguageId");

    public static final Target MOBILE_BRAND = Target.the("mobile brand selector")
            .locatedBy("#handsetMakerId");

    public static final Target MOBILE_MODEL = Target.the("mobile model selector")
            .locatedBy("#handsetModelId");

    public static final Target MOBILE_OS = Target.the("mobile operating system selector")
            .locatedBy("#handsetOSId");

    public static final Target DEVICES_NEXT_BUTTON = Target.the("Next: Last Step button")
            .locatedBy("//button[./span[contains(normalize-space(.),'Next: Last Step')]]");

    public static final Target PASSWORD = Target.the("password field")
            .locatedBy("#password");

    public static final Target CONFIRM_PASSWORD = Target.the("confirm password field")
            .locatedBy("#confirmPassword");

    public static final Target TERMS_CHECKBOX = Target.the("terms of use checkbox")
            .locatedBy("#termOfUse");

    public static final Target PRIVACY_CHECKBOX = Target.the("privacy and security checkbox")
            .locatedBy("#privacySetting");

    public static final Target SIGN_UP_BUTTON = Target.the("Sign Up Now button")
            .locatedBy("#laddaBtn");

    public static final Target CONFIRMATION_MESSAGE = Target.the("registration confirmation message")
            .locatedBy(".welcome-lead");
}
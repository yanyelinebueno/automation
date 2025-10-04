package com.company.automation.models;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

public class UtestUser {

    private static final String[] FIRST_NAMES = {"Carlos", "Ana", "Lucia", "Pedro", "Sofia"};
    private static final String[] LAST_NAMES = {"Garcia", "Perez", "Rodriguez", "Lopez", "Martinez"};

    private final String firstName;
    private final String lastName;
    private final String email;
    private final String birthMonth;
    private final String birthDay;
    private final String birthYear;
    private final String city;
    private final String postalCode;
    private final String country;
    private final String state;
    private final String password;

    private UtestUser(Builder builder) {
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.email = builder.email;
        this.birthMonth = builder.birthMonth;
        this.birthDay = builder.birthDay;
        this.birthYear = builder.birthYear;
        this.city = builder.city;
        this.postalCode = builder.postalCode;
        this.country = builder.country;
        this.state = builder.state;
        this.password = builder.password;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UtestUser random() {
        LocalDate birthDate = LocalDate.now().minusYears(25).withMonth(4).withDayOfMonth(10);
        String uniqueSuffix = UUID.randomUUID().toString().replace("-", "").substring(0, 8);
        String generatedPassword = "ClaveSegura" + uniqueSuffix;

        String firstName = randomFrom(FIRST_NAMES);
        String lastName = randomFrom(LAST_NAMES);

        return UtestUser.builder()
                .withFirstName(firstName)
                .withLastName(lastName)
                .withEmail(String.format("%s.%s@ejemplo.com", firstName.toLowerCase(Locale.ROOT), uniqueSuffix))
                .withBirthMonth(birthDate.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH))
                .withBirthDay(String.valueOf(birthDate.getDayOfMonth()))
                .withBirthYear(String.valueOf(birthDate.getYear()))
                .withPassword(generatedPassword)
                .build();
    }

    private static String randomFrom(String[] values) {
        return values[ThreadLocalRandom.current().nextInt(values.length)];
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getBirthMonth() {
        return birthMonth;
    }

    public String getBirthDay() {
        return birthDay;
    }

    public String getBirthYear() {
        return birthYear;
    }

    public String getCity() {
        return city;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public String getCountry() {
        return country;
    }

    public String getState() {
        return state;
    }

    public String getPassword() {
        return password;
    }

    public static class Builder {
        private String firstName;
        private String lastName;
        private String email;
        private String birthMonth;
        private String birthDay;
        private String birthYear;
        private String city;
        private String postalCode;
        private String country;
        private String state;
        private String password;

        public Builder withFirstName(String value) {
            this.firstName = value;
            return this;
        }

        public Builder withLastName(String value) {
            this.lastName = value;
            return this;
        }

        public Builder withEmail(String value) {
            this.email = value;
            return this;
        }

        public Builder withBirthMonth(String value) {
            this.birthMonth = value;
            return this;
        }

        public Builder withBirthDay(String value) {
            this.birthDay = value;
            return this;
        }

        public Builder withBirthYear(String value) {
            this.birthYear = value;
            return this;
        }

        public Builder withCity(String value) {
            this.city = value;
            return this;
        }

        public Builder withPostalCode(String value) {
            this.postalCode = value;
            return this;
        }

        public Builder withCountry(String value) {
            this.country = value;
            return this;
        }

        public Builder withState(String value) {
            this.state = value;
            return this;
        }

        public Builder withPassword(String value) {
            this.password = value;
            return this;
        }

        public UtestUser build() {
            return new UtestUser(this);
        }
    }
}
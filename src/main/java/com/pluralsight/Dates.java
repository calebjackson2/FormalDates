package com.pluralsight;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Dates {
    public static void main(String[] args) {

        ZonedDateTime localDateTime = ZonedDateTime.now();
        ZonedDateTime gmtDateTime = localDateTime.withZoneSameInstant(ZoneId.of("GMT"));
        DateTimeFormatter format1 = DateTimeFormatter.ofPattern("MM/dd/yyyy");

        DateTimeFormatter format2 = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        DateTimeFormatter format3 = DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.ENGLISH);

        DateTimeFormatter format4 = DateTimeFormatter.ofPattern("EEEE, MMM d, yyyy HH:mm", Locale.ENGLISH);

        // 5. 5:02 on 05-Sep-2021
        DateTimeFormatter format5 = DateTimeFormatter.ofPattern("H:mm 'on' dd-MMM-yyyy");

        // Display formats using LOCAL time
        System.out.println("Local Time Formats:");
        System.out.println("1. " + localDateTime.format(format1));
        System.out.println("2. " + localDateTime.format(format2));
        System.out.println("3. " + localDateTime.format(format3));
        System.out.println("4. " + localDateTime.format(format4));
        System.out.println("5. " + localDateTime.format(format5));
        System.out.println("6. £ " + localDateTime.format(format5));
        System.out.println("\nGMT Time Format:");
        System.out.println("7. " + gmtDateTime.format(format5));

        String input = "Sunday, Sep 5, 2021 10:02";

        DateTimeFormatter inputeFormatter = DateTimeFormatter.ofPattern("EEEE, MMM d, yyyy HH:mm", Locale.ENGLISH);
        LocalDateTime localDateTime1 = LocalDateTime.parse(input, inputeFormatter);

        ZoneId localZone = ZoneId.systemDefault();
        ZonedDateTime zonedLocal = localDateTime1.atZone(localZone);

        ZonedDateTime zonedGMT = zonedLocal.withZoneSameInstant(ZoneId.of("GMT"));

        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("H:mm 'on' dd-MMM-yyyy");

        System.out.println("* GMT Time: " + outputFormatter.format(zonedGMT));

        System.out.println("£ Local Time: " + outputFormatter.format(zonedLocal));
    }
    }

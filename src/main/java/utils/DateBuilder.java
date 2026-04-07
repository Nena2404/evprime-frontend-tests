package utils;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class DateBuilder {

    public static String currentTime() {
        ZonedDateTime dateTime = ZonedDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
        return dateTime.format(formatter);
    }

    public static final String BASE_URL = "http://localhost:3000/";

    public static final String EVENTS_URL = "http://localhost:3000/events";

    public static final String CONTACT_URL = "http://localhost:3000/contact";

    public static final String LOGIN_URL = "http://localhost:3000/auth?mode=login";

    public static final String NEWEVENT_URL = "http://localhost:3000/events/new";

    public static final String EVENTCARD_URL = "http://localhost:3000/events/8bdbed66-5e14-4d10-bce2-9dac1b3867c4";

    public static final String EDITEVENTCARD_URL = "http://localhost:3000/events/8bdbed66-5e14-4d10-bce2-9dac1b3867c4/edit";

    public static final String UPDATEEVENT_URL = "http://localhost:3000/events/73a24a38-41f7-45d1-8646-3523eb142da2";
}

//d :http://localhost:3000/events/8bdbed66-5e14-4d10-bce2-9dac1b3867c4
//Actual   :http://localhost:3000/events/73a24a38-41f7-45d1-8646-3523eb142da2
//<Click to see difference>
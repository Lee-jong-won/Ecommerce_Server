package jongwon.e_commerce.common.infrastructure;

import jongwon.e_commerce.common.application.ClockHolder;
import org.springframework.stereotype.Component;

import java.time.Clock;

@Component
public class SystemClockHolder implements ClockHolder {

    @Override
    public long mills() {
        return Clock.systemUTC().millis();
    }
}

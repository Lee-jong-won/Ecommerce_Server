package jongwon.e_commerce.mock.stub;

import jongwon.e_commerce.common.application.ClockHolder;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class TestClockHolder implements ClockHolder {

    private final long mills;

    @Override
    public long mills() {
        return mills;
    }
}

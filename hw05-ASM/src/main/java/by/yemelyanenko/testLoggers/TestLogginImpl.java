package by.yemelyanenko.testLoggers;

import by.yemelyanenko.annotations.Log;

public class TestLogginImpl implements TestLogger{

    @Log
    public void calculation(int param1) {

    }

    @Log
    public void calculation(int param1, int param2) {

    }

    @Log
    public void calculation(int param1, int param2, String param3) {

    }
}

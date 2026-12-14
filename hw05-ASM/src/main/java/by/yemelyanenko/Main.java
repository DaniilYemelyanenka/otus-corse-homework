package by.yemelyanenko;

import by.yemelyanenko.proxy.LogProxy;
import by.yemelyanenko.testLoggers.TestLogger;
import by.yemelyanenko.testLoggers.TestLogginImpl;

public class Main {
    public static void main(String[] args){

        TestLogger proxy = LogProxy.wrap(new TestLogginImpl(), TestLogger.class);
        proxy.calculation(6);
        proxy.calculation(6,5);
        proxy.calculation(6,5,"hello");

    }

}

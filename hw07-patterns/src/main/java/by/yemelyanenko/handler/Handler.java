package by.yemelyanenko.handler;


import by.yemelyanenko.listener.Listener;
import by.yemelyanenko.model.Message;

public interface Handler {
    Message handle(Message msg);

    void addListener(Listener listener);

    void removeListener(Listener listener);
}

package by.yemelyanenko.listener;


import by.yemelyanenko.model.Message;

@SuppressWarnings("java:S1135")
public interface Listener {

    void onUpdated(Message msg);
}

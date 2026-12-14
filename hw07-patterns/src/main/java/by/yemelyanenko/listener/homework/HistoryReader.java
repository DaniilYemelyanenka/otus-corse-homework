package by.yemelyanenko.listener.homework;

import by.yemelyanenko.model.Message;

import java.util.Optional;


public interface HistoryReader {

    Optional<Message> findMessageById(long id);
}

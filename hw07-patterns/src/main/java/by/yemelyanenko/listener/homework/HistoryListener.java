package by.yemelyanenko.listener.homework;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import by.yemelyanenko.listener.Listener;
import by.yemelyanenko.model.Message;
import by.yemelyanenko.model.ObjectForMessage;


public class HistoryListener implements Listener, HistoryReader {
    private Map<Long,Message> history = new HashMap<>();

    @Override
    public void onUpdated(Message msg) {
        history.put(msg.getId(),copyOf(msg));
    }

    private static Message copyOf(Message msg){
        return msg.toBuilder()
                .field13(copyOf(msg.getField13()))
                .build();
    }

    private static ObjectForMessage copyOf(ObjectForMessage obj){
        if(obj == null) return null;
        var copy = new ObjectForMessage();
        if(obj.getData() != null){
            copy.setData(new ArrayList<>(obj.getData()));
        }
        return copy;
    }

    @Override
    public Optional<Message> findMessageById(long id) {
        return Optional.ofNullable(history.get(id)).map(HistoryListener::copyOf);
    }
}

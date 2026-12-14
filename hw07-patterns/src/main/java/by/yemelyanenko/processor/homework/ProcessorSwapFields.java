package by.yemelyanenko.processor.homework;

import by.yemelyanenko.model.Message;
import by.yemelyanenko.processor.Processor;

public class ProcessorSwapFields implements Processor {


    @Override
    public Message process(Message message) {
        return message.toBuilder()
                .field11(message.getField12())
                .field12(message.getField11())
                .build();
    }
}

package by.yemelyanenko.processor.homework;

import by.yemelyanenko.EventException;
import by.yemelyanenko.model.Message;
import by.yemelyanenko.processor.Processor;

import java.time.LocalDateTime;
import java.util.function.IntSupplier;

public class ProcessorEventSecondException implements Processor {
    private final IntSupplier secondSupplier;

    public ProcessorEventSecondException(){
        this(() -> LocalDateTime.now().getSecond());
    }

    public ProcessorEventSecondException(IntSupplier secondSupplier){
        this.secondSupplier = secondSupplier;
    }

    @Override
    public Message process(Message message) {
        int second = secondSupplier.getAsInt();
        if (second % 2 == 0)
            throw new EventException("Event second: " + second);
        return message;
    }
}

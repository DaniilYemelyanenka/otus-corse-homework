package by.yemelyanenko;

import by.yemelyanenko.handler.ComplexProcessor;
import by.yemelyanenko.listener.ListenerPrinterConsole;
import by.yemelyanenko.listener.homework.HistoryListener;
import by.yemelyanenko.model.Message;
import by.yemelyanenko.model.ObjectForMessage;
import by.yemelyanenko.processor.LoggerProcessor;
import by.yemelyanenko.processor.ProcessorConcatFields;
import by.yemelyanenko.processor.ProcessorUpperField10;
import by.yemelyanenko.processor.homework.ProcessorEventSecondException;
import by.yemelyanenko.processor.homework.ProcessorSwapFields;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HomeWork {

    private static final Logger logger = LoggerFactory.getLogger(HomeWork.class);
    public static void main(String[] args) {
     var historyListener =  new HistoryListener();

     var processors = List.of(
       new ProcessorConcatFields(),
       new ProcessorSwapFields(),
       new LoggerProcessor(new ProcessorUpperField10()),
             new ProcessorEventSecondException(() -> 2)
     );

     var complexProcessor = new ComplexProcessor(processors, ex -> logger.error("processing error", ex));
     complexProcessor.addListener(new ListenerPrinterConsole());
     complexProcessor.addListener(historyListener);

        var field13 = new ObjectForMessage();
        field13.setData(new ArrayList<>(List.of("data")));

        var message = new Message.Builder(1L)
                .field1("field1").field2("field2").field3("field3")
                .field10("field10")
                .field11("A").field12("B")
                .field13(field13)
                .build();

        var result = complexProcessor.handle(message);
        logger.info("result: {}", result);
        logger.info("from history: {}", historyListener.findMessageById(1L));
    }
}

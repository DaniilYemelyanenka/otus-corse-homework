package by.yemelyanenko.processor;


import by.yemelyanenko.EventException;
import by.yemelyanenko.model.Message;
import by.yemelyanenko.processor.homework.ProcessorEventSecondException;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicInteger;

public class ProcessorEventSecondExceptionTest {

    @Test
    @DisplayName("Тестируем вызов процессора выбрасывающего ошибку каждые 2 секунды")
    void handleProcessorEventSecondException(){
        var message  = new Message.Builder(1L).field11("A").build();

        var process = new ProcessorEventSecondException(() -> 2);
        Assertions.assertThatExceptionOfType(EventException.class).isThrownBy(() -> process.process(message));
    }

    @Test
    @DisplayName("Тестируем вызов процессора")
    void handleProcessorEventSecondExceptionOnOneSecond(){
        var message  = new Message.Builder(1L).field11("A").build();

        var processor = new ProcessorEventSecondException(() -> 1);
        Assertions.assertThat(processor.process(message)).isEqualTo(message);
    }

    @Test
    @DisplayName("Тестируем вызов процессора с проверкой считается ли время по вызову")
    void handleProcessorEventSecondExceptionWorksOnHandle(){
        var message  = new Message.Builder(1L).field11("A").build();

        var second = new AtomicInteger(1);
        var processor = new ProcessorEventSecondException(second::get);
        Assertions.assertThatCode(() -> processor.process(message)).doesNotThrowAnyException();
        second.set(2);
        Assertions.assertThatExceptionOfType(EventException.class).isThrownBy(() -> processor.process(message));
    }
}

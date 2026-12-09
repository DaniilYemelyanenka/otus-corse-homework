package by.yemelyanenko.processor;

import by.yemelyanenko.model.Message;
import by.yemelyanenko.processor.homework.ProcessorSwapFields;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;



public class ProcessorSwapTest {

    @Test
    @DisplayName("тестируем вызов свап процессора с корректными данными")
    void handleProcessorSwapTest(){
        var message = new Message.Builder(1L)
                                 .field11("A")
                                 .field12("B").build();

        var result = new ProcessorSwapFields().process(message);

        Assertions.assertThat(result.getField11()).isEqualTo("B");
        Assertions.assertThat(result.getField12()).isEqualTo("A");
        Assertions.assertThat(result.getId()).isEqualTo(1L);
        Assertions.assertThat(result).isNotSameAs(message);
    }

    @Test
    @DisplayName("тестируем вызов свап процессора с null в одном из полей")
    void handleProcessorSwapTestWithNullValue(){
        var message = new Message.Builder(1L)
                .field11(null)
                .field12("B").build();

        var result = new ProcessorSwapFields().process(message);

        Assertions.assertThat(result.getField11()).isEqualTo("B");
        Assertions.assertThat(result.getField12()).isEqualTo(null);
        Assertions.assertThat(result.getId()).isEqualTo(1L);
        Assertions.assertThat(result).isNotSameAs(message);
    }

    @Test
    @DisplayName("тестируем вызов свап процессора только с одним заполненным значением")
    void handleProcessorSwapTestWithoutValue(){
        var message = new Message.Builder(1L)
                .field12("B").build();

        var result = new ProcessorSwapFields().process(message);

        Assertions.assertThat(result.getField11()).isEqualTo("B");
        Assertions.assertThat(result.getId()).isEqualTo(1L);
        Assertions.assertThat(result).isNotSameAs(message);
    }
}

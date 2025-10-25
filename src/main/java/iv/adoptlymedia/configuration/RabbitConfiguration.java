package iv.adoptlymedia.configuration;

import iv.adoptlymedia.configuration.properties.RabbitProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.retry.annotation.EnableRetry;

@Configuration
@RequiredArgsConstructor
@EnableRetry
public class RabbitConfiguration {

    private final RabbitProperties rabbitProperties;

    @Bean
    public TopicExchange mediaExchange() {
        return new TopicExchange(rabbitProperties.getExchange().getMedia(), true, false);
    }

    @Bean
    public Queue createImageCommandQueue() {
        return QueueBuilder.durable(rabbitProperties.getQueue().getCreateImageCommand()).build();
    }

    @Bean
    public Queue createImageSuccessReplyQueue() {
        return QueueBuilder.durable(rabbitProperties.getQueue().getCreateImageSuccessReply()).build();
    }

    @Bean
    public Queue createImageFailedReplyQueue() {
        return QueueBuilder.durable(rabbitProperties.getQueue().getCreateImageFailedReply()).build();
    }

    @Bean
    public Queue deleteImageCommandQueue() {
        return QueueBuilder.durable(rabbitProperties.getQueue().getDeleteImageCommand()).build();
    }

    @Bean
    public Queue deleteImageSuccessReplyQueue() {
        return QueueBuilder.durable(rabbitProperties.getQueue().getDeleteImageSuccessReply()).build();
    }

    @Bean
    public Queue deleteImageFailedReplyQueue() {
        return QueueBuilder.durable(rabbitProperties.getQueue().getDeleteImageFailedReply()).build();
    }

    @Bean
    public Binding bindingCreateImageCommandQueue() {
        return BindingBuilder
                .bind(createImageCommandQueue())
                .to(mediaExchange())
                .with(rabbitProperties.getRoutingKey().getCreateImageCommand());
    }

    @Bean
    public Binding bindingCreateImageSuccessReplyQueue() {
        return BindingBuilder
                .bind(createImageSuccessReplyQueue())
                .to(mediaExchange())
                .with(rabbitProperties.getRoutingKey().getCreateImageSuccessReply());
    }

    @Bean
    public Binding bindingCreateImageFailedReplyQueue() {
        return BindingBuilder
                .bind(createImageFailedReplyQueue())
                .to(mediaExchange())
                .with(rabbitProperties.getRoutingKey().getCreateImageFailedReply());
    }

    @Bean
    public Binding bindingDeleteImageCommandQueue() {
        return BindingBuilder
                .bind(deleteImageCommandQueue())
                .to(mediaExchange())
                .with(rabbitProperties.getRoutingKey().getDeleteImageCommand());
    }

    @Bean
    public Binding bindingDeleteImageSuccessReplyQueue() {
        return BindingBuilder
                .bind(deleteImageSuccessReplyQueue())
                .to(mediaExchange())
                .with(rabbitProperties.getRoutingKey().getDeleteImageSuccessReply());
    }

    @Bean
    public Binding bindingDeleteImageFailedReplyQueue() {
        return BindingBuilder
                .bind(deleteImageFailedReplyQueue())
                .to(mediaExchange())
                .with(rabbitProperties.getRoutingKey().getDeleteImageFailedReply());
    }

    @Bean
    public MessageConverter converter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public AmqpTemplate amqpTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(converter());
        return rabbitTemplate;
    }
}

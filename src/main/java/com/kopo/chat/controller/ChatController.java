package com.kopo.chat.controller;

import com.kopo.chat.service.ChatService;
import com.kopo.chat.service.QuestionService;
import jakarta.annotation.Nullable;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.DefaultChatOptions;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.http.MediaType;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.ArrayList;
import java.util.List;

@RestController
public class ChatController {

    private final ChatService chatService;
    private final QuestionService questionService;

    public ChatController(ChatService chatService,
                          QuestionService questionService) {
        this.chatService = chatService;
        this.questionService = questionService;
    }

    public record PromptBody(
            @NotEmpty String userPrompt,
            @Nullable String systemPrompt,
            DefaultChatOptions chatOptions
    ) {}

    @PostMapping(value = "/call", produces = MediaType.APPLICATION_JSON_VALUE)
    public ChatResponse call(@RequestBody @Valid PromptBody promptBody,
                             Authentication authentication) {

        questionService.recordQuestionUse(promptBody.userPrompt());

        Prompt prompt = createPrompt(promptBody);
        return chatService.call(prompt, authentication.getName());
    }

    @PostMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> stream(@RequestBody @Valid PromptBody promptBody,
                               Authentication authentication) {

        questionService.recordQuestionUse(promptBody.userPrompt());

        Prompt prompt = createPrompt(promptBody);
        return chatService.stream(prompt, authentication.getName());
    }

    @PostMapping(value = "/cs", produces = MediaType.APPLICATION_JSON_VALUE)
    public ChatService.CsEvaluation cs(@RequestBody @Valid PromptBody promptBody,
                                       Authentication authentication) {

        Prompt prompt = createPrompt(promptBody);
        return chatService.csEvaluation(prompt, authentication.getName());
    }

    private static Prompt createPrompt(PromptBody promptBody) {
        List<Message> messages = new ArrayList<>();

        if (promptBody.systemPrompt() != null && !promptBody.systemPrompt().isBlank()) {
            messages.add(new SystemMessage(promptBody.systemPrompt()));
        }

        messages.add(new UserMessage(promptBody.userPrompt()));

        Prompt.Builder promptBuilder = Prompt.builder().messages(messages);

        if (promptBody.chatOptions() != null) {
            promptBuilder.chatOptions(promptBody.chatOptions());
        }

        return promptBuilder.build();
    }
}
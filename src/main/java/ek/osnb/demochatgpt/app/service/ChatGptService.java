package ek.osnb.demochatgpt.app.service;

import ek.osnb.demochatgpt.app.client.ChatGptClient;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;


@Service
public class ChatGptService {
    private final ChatGptClient chatGptClient;

    public ChatGptService(ChatGptClient chatGptClient) {
        this.chatGptClient = chatGptClient;
    }

    public record ResponseDto(String response) {}

    public Mono<ResponseDto> getChatGptResponse(String prompt) {
        return chatGptClient.getResponses(prompt)
                .map(this::mapToResponseDto);
    }


    private ResponseDto mapToResponseDto(ChatGptClient.SimpleResponse resp) {
        StringBuilder combinedText = new StringBuilder();
        for (ChatGptClient.Output output : resp.output()) {
            for (ChatGptClient.Content content : output.content()) {
                combinedText.append(content.text());
            }
        }
        return new ResponseDto(combinedText.toString());
    }
}

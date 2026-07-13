package com.examly.springapp.serviceimpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.examly.springapp.dto.request.MessageRequest;
import com.examly.springapp.dto.response.MessageResponse;
import com.examly.springapp.model.Conversation;
import com.examly.springapp.model.Message;
import com.examly.springapp.repository.ConversationRepository;
import com.examly.springapp.repository.MessageRepository;
import com.examly.springapp.service.MessageService;

@Service
public class MessageServiceImpl implements MessageService {

    private final MessageRepository repository;
    private final ConversationRepository conversationRepository;

    public MessageServiceImpl(MessageRepository repository,
                              ConversationRepository conversationRepository) {
        this.repository = repository;
        this.conversationRepository = conversationRepository;
    }

    @Override
    public MessageResponse createMessage(MessageRequest request) {

        Conversation conversation = conversationRepository.findById(request.getConversationId())
                .orElseThrow(() -> new RuntimeException("Conversation not found"));

        Message message = new Message();

        message.setConversation(conversation);
        message.setSenderId(request.getSenderId());
        message.setSenderType(request.getSenderType());
        message.setContent(request.getContent());
        message.setMessageType(request.getMessageType());
        message.setTimestamp(LocalDateTime.now());
        message.setNlpResults(request.getNlpResults());
        message.setSentiment(request.getSentiment());
        message.setConfidence(request.getConfidence());

        repository.save(message);

        return mapToResponse(message);
    }

    @Override
    public List<MessageResponse> getAllMessages() {

        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public MessageResponse getMessageById(Long id) {

        Message message = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Message not found"));

        return mapToResponse(message);
    }

    @Override
    public MessageResponse updateMessage(Long id, MessageRequest request) {

        Message message = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Message not found"));

        Conversation conversation = conversationRepository.findById(request.getConversationId())
                .orElseThrow(() -> new RuntimeException("Conversation not found"));

        message.setConversation(conversation);
        message.setSenderId(request.getSenderId());
        message.setSenderType(request.getSenderType());
        message.setContent(request.getContent());
        message.setMessageType(request.getMessageType());
        message.setNlpResults(request.getNlpResults());
        message.setSentiment(request.getSentiment());
        message.setConfidence(request.getConfidence());

        repository.save(message);

        return mapToResponse(message);
    }

    @Override
    public void deleteMessage(Long id) {
        repository.deleteById(id);
    }

    private MessageResponse mapToResponse(Message message) {

        MessageResponse response = new MessageResponse();

        response.setId(message.getId());
        response.setConversationId(message.getConversation().getId());
        response.setSessionId(message.getConversation().getSessionId());
        response.setSenderId(message.getSenderId());
        response.setSenderType(message.getSenderType());
        response.setContent(message.getContent());
        response.setMessageType(message.getMessageType());
        response.setTimestamp(message.getTimestamp());
        response.setNlpResults(message.getNlpResults());
        response.setSentiment(message.getSentiment());
        response.setConfidence(message.getConfidence());

        return response;
    }
}
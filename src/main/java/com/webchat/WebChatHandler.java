package com.webchat;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;

public class WebChatHandler implements RequestHandler<ChatRequest, String> {

    @Override
    public String handleRequest(ChatRequest input, Context context) {
        if (context != null && context.getLogger() != null) {
            context.getLogger().log("Received JSON request with messageType: " + input.getMessageType() + "\n");
        }
        
        // As per requirements: "Lambda will return word OK if it sucessfully received the JSON."
        // "For now, Lambda should support messageType = string . messageBody should contain actual string chat message"
        if ("string".equalsIgnoreCase(input.getMessageType())) {
            if (context != null && context.getLogger() != null) {
                context.getLogger().log("Processing string message: " + input.getMessageBody() + "\n");
            }
        }
        
        return "OK";
    }
}

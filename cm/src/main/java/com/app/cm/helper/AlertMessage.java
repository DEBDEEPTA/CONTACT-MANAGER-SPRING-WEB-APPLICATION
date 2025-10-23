package com.app.cm.helper;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlertMessage {

    private String content;
    
    @Builder.Default
    private MessageType msgType = MessageType.blue;



}

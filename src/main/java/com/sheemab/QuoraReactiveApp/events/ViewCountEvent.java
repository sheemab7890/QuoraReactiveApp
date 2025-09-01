package com.sheemab.QuoraReactiveApp.events;

import com.sheemab.QuoraReactiveApp.Enums.Type;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ViewCountEvent {

    private String targetId;

    private Type targetType; // QUESTION or ANSWER

    private LocalDateTime eventTime;
}

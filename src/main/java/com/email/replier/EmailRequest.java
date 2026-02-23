package com.email.replier;

import lombok.Data;

@Data
public class EmailRequest {
    private String emailContent;
    private String tone;
}

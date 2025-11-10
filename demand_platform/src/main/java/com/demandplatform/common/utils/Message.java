package com.demandplatform.common.utils;

import com.demandplatform.common.utils.email.domain.AttachmentFile;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Message {
    private String title;
    private List<String> sendTos;
    private String messageContext;
    private String messageType;
    private List<AttachmentFile> attachmentFiles;
    private String hyperlink;
}
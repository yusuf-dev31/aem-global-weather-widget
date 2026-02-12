package com.alviglobal.core.services;

import org.apache.sling.api.resource.Resource;

public interface AiVideoService {
    // Image resource aur prompt lekar video ka byte array return karega
    byte[] generateVideo(Resource imageResource, String prompt);
}
package com.qqq.aiagent.tools;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class ResourceDownloadToolTest {

    @Test
    public void testDownloadResource() {
        ResourceDownloadTool tool = new ResourceDownloadTool();
        String url = "https://picsum.photos/id/237/200/300";
        String fileName = "image.png";
        String result = tool.downloadResource(url, fileName);
        assertNotNull(result);
    }
}
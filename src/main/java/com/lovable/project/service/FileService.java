package com.lovable.project.service;


import com.lovable.project.dto.project.FileContentResponse;
import com.lovable.project.dto.project.FileNode;

import java.util.List;

public interface FileService {
    List<FileNode> getFileTree(Long projectId, Long userId);

    FileContentResponse getFileContent(Long projectId, String path, Long userId);
}

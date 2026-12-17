
package com.documind.service;

import com.documind.dto.DocumentRequestDto;
import com.documind.entity.Document;
import com.documind.repository.DocumentRepository;
import org.springframework.stereotype.Service;

@Service
public class DocumentService {

    private final DocumentRepository documentRepository;

    public DocumentService(DocumentRepository documentRepository) {
        this.documentRepository = documentRepository;
    }

    public Document createDocument(DocumentRequestDto request) {

        Document document = new Document();

        document.setTitle(request.getTitle());
        document.setDescription(request.getDescription());
        document.setCategory(request.getCategory());

        return documentRepository.save(document);
    }
}

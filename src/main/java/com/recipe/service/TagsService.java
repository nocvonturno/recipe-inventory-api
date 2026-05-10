package com.recipe.service;

import com.recipe.model.Tag;
import com.recipe.repository.TagsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.ZonedDateTime;
import java.util.UUID;

@Service
public class TagsService {
    @Autowired
    private TagsRepository tagsRepository;

    public Page<Tag> getAllTags(Pageable pageable) {
        return tagsRepository.findAll(pageable);
    }

    public Tag getTagById(UUID id) {
        return tagsRepository.findById(id).orElse(null);
    }

    public Tag createTag(Tag tag) {
        ZonedDateTime now = ZonedDateTime.now();
        tag.setCreatedAt(now);
        return tagsRepository.save(tag);
    }

    public Tag updateTag(UUID id, Tag updateTag) {
        Tag tag = tagsRepository.findById(id).orElse(null);
        if (tag != null) {
            // Update fields
            ZonedDateTime now = ZonedDateTime.now();
            tag.setTag(updateTag.getTag());
            tag.setUpdatedAt(now);
            return tagsRepository.save(tag);
        }
        return null;
    }

    public void deleteTag(UUID id) {
        //TODO check usage first
        tagsRepository.deleteById(id);
    }
}

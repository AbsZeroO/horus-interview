package com.example;

import java.util.*;

public class FileCabinet implements Cabinet {

    private List<Folder> folders;

    @Override
    public Optional<Folder> findFolderByName(String name) {
        return getAllNestedFolders().stream()
                .filter(f -> f.getName().equals(name))
                .findFirst();
    }

    @Override
    public List<Folder> findFoldersBySize(String size) {
        return getAllNestedFolders().stream()
                .filter(f -> f.getSize().equals(size))
                .toList();
    }

    @Override
    public int count() {
        return getAllNestedFolders().size();
    }

    private List<Folder> getAllNestedFolders() {
        List<Folder> result = new ArrayList<>();
        Deque<Folder> deque = new ArrayDeque<>(folders);

        while (!deque.isEmpty()) {
            Folder folder = deque.pop();
            result.add(folder);

            if (folder instanceof MultiFolder mf) {
                mf.getFolders().forEach(deque::push);
            }
        }

        return result;
    }

}

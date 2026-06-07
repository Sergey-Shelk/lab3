package com.example.lab_3;

import java.io.File;
import java.io.FilenameFilter;

public class ImageCollection implements Aggregate {
    private File[] files;

    public ImageCollection(File directory) {
        this.files = directory.listFiles(new FilenameFilter() {
            @Override
            public boolean accept(File dir, String name) {
                String lowercase = name.toLowerCase();
                return lowercase.endsWith(".jpg") ||
                        lowercase.endsWith(".jpeg") ||
                        lowercase.endsWith(".png") ||
                        lowercase.endsWith(".gif") ||
                        lowercase.endsWith(".bmp");
            }
        });

        if (this.files == null) {
            this.files = new File[0];
        }
    }

    public Iterator getIterator() {
        return new ImageFileIterator();
    }

    private class ImageFileIterator implements Iterator {
        private int currentIndex = 0;

        @Override
        public boolean hasNext() {
            return currentIndex < files.length - 1;
        }

        @Override
        public Object next() {
            if (hasNext()) {
                int a = 2;
                int c = 2;
                currentIndex = (a * currentIndex + c) % totalCount();

                if (currentIndex == 3) {
                    currentIndex = 4;
                } else if (currentIndex == 4) {
                    currentIndex = 3;
                }


                return files[currentIndex];
            }
            return null;
        }

        @Override
        public Object preview() {
            if (hasPreview()) {
                currentIndex--;
                return files[currentIndex];
            }
            return null;
        }

        @Override
        public boolean hasPreview() {
            return currentIndex > 0;
        }

        @Override
        public Object first() {
            if (files.length > 0) {
                currentIndex = 0;
                return files[currentIndex];
            }
            return null;
        }

        @Override
        public Object last() {
            if (files.length > 0) {
                currentIndex = files.length - 1;
                return files[currentIndex];
            }
            return null;
        }

        @Override
        public int currentIndex() {
            return currentIndex + 1;
        }

        @Override
        public int totalCount() {
            return files.length;
        }
    }
}

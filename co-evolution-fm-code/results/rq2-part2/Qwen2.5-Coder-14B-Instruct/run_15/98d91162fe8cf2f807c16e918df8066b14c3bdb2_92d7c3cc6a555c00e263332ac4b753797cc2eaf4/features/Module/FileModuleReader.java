package jab.module;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileModuleReader {

    public List<String> readModuleFiles(String basePath) throws IOException {
        List<String> files = new ArrayList<>();
        File baseDir = new File(basePath);
        File[] subDirs = baseDir.listFiles();
        if (subDirs != null) {
            for (File subDir : subDirs) {
                if (subDir.isDirectory()) {
                    File[] filesInDir = subDir.listFiles();
                    if (filesInDir != null) {
                        for (File file : filesInDir) {
                            if (!file.getName().equals(".DS_Store")) {
                                files.add(file.getAbsolutePath());
                            }
                        }
                    }
                }
            }
        }
        return files;
    }

}
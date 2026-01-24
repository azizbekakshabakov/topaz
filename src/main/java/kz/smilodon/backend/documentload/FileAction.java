package kz.smilodon.backend.documentload;

import java.nio.file.Path;

public interface FileAction {

    void perform(Path filepath);

}

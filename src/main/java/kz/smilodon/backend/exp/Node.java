package kz.smilodon.backend.exp;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class Node {

    String fieldOne;
    String fieldTwo;
    Long count;

}

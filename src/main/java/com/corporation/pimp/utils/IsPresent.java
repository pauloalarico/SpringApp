package com.corporation.pimp.utils;

import java.util.Optional;

public class IsPresent {
    public static <T> T getValue (Optional<T> obj) {
        if (obj.isPresent()) {
            return obj.get();
        } return null;
    }
}

// SPDX-License-Identifier: Apache-2.0
package org.openrewrite.gradle.isolated;

import java.util.ArrayList;
import java.util.List;

/** Parse command-line recipe and style lists while preserving Gradle's ordered occurrences. */
final class ActiveNames {
    private ActiveNames() {
    }

    /** Match Maven's whitespace and empty-field handling without coalescing repeated names. */
    static List<String> parse(String property) {
        List<String> names = new ArrayList<>();
        for (String entry : property.split(",")) {
            String name = entry.trim();
            if (!name.isEmpty()) {
                names.add(name);
            }
        }
        return names;
    }
}

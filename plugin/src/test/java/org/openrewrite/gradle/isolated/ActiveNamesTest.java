// SPDX-License-Identifier: Apache-2.0
package org.openrewrite.gradle.isolated;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ActiveNamesTest {
    @Test
    void commaSeparatedRecipeNamesMatchTheMavenSelection() {
        assertEquals(Arrays.asList("org.openrewrite.java.RemoveUnusedImports", "org.openrewrite.java.format.AutoFormat"),
                ActiveNames.parse("org.openrewrite.java.RemoveUnusedImports, org.openrewrite.java.format.AutoFormat"));
    }

    @Test
    void ignoresBlankDelimitersButRetainsRepeatedOccurrencesAndOrder() {
        assertEquals(Arrays.asList("B", "A", "B"), ActiveNames.parse(" , B, , A,\tB , ,"));
    }

    @Test
    void doesNotAlterContentInsideAName() {
        assertEquals(Arrays.asList("HTTP", "Display Name"), ActiveNames.parse(" HTTP , Display Name "));
    }

    @Test
    void explicitEmptyOverrideHasNoNames() {
        assertEquals(Collections.emptyList(), ActiveNames.parse(" , ,\t,"));
        assertEquals(Collections.emptyList(), ActiveNames.parse(""));
    }
}

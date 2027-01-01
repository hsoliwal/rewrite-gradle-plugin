/*
 * Copyright 2026 the original author or authors.
 * <p>
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * <p>
 * https://www.apache.org/licenses/LICENSE-2.0
 * <p>
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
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

/*
 * Copyright 2019-Present David Karnok
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package hu.akarnokd.rxjava3.fibers;

import static org.testng.Assert.*;

import java.lang.reflect.*;
import java.util.concurrent.atomic.AtomicLong;

import org.testng.annotations.Test;

@Test
public class HelpersTest {

    @Test
    public void constructorThrowsIllegalStateException() throws Exception {
        Constructor<Helpers> c = Helpers.class.getDeclaredConstructor();
        c.setAccessible(true);
        try {
            c.newInstance();
            fail("Should have thrown InvocationTargetException(IllegalStateException)");
        } catch (InvocationTargetException ex) {
            assertTrue(ex.getCause() instanceof IllegalStateException);
        }
    }

    @Test
    public void addWhenAlreadyMaxValue() {
        var requested = new AtomicLong(Long.MAX_VALUE);
        long result = Helpers.add(requested, 1L);
        assertEquals(result, Long.MAX_VALUE);
    }

    @Test
    public void addCapOverflow() {
        long result = Helpers.addCap(Long.MAX_VALUE, 1L);
        assertEquals(result, Long.MAX_VALUE);
    }

    @Test
    public void verifyPositiveThrowsForZero() {
        try {
            Helpers.verifyPositive(0, "bufferSize");
            fail("Should have thrown IllegalArgumentException");
        } catch (IllegalArgumentException ex) {
            assertTrue(ex.getMessage().contains("bufferSize"));
        }
    }

    @Test
    public void verifyPositiveThrowsForNegative() {
        try {
            Helpers.verifyPositive(-1, "count");
            fail("Should have thrown IllegalArgumentException");
        } catch (IllegalArgumentException ex) {
            assertTrue(ex.getMessage().contains("count"));
        }
    }
}

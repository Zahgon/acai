/*
 * Copyright 2014 Google Inc. All rights reserved.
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
package com.google.acai;

import com.google.common.collect.ImmutableList;
import com.google.common.testing.TearDown;
import com.google.common.testing.TearDownAccepter;
import com.google.common.testing.TearDownStack;
import com.google.inject.AbstractModule;
import com.google.inject.multibindings.Multibinder;
import javax.annotation.CheckReturnValue;
import javax.inject.Singleton;

/**
 * Abstract module which can be used to bind instances of {@link TestingService}.
 *
 * <p>Example usage:
 *
 * <pre>
 *   class MyModule extends AbstractModule {
 *     {@literal @}Override protected void configure() {
 *       install(TestingServiceModule.forServices(MyTestingService.class);
 *     }
 *   }
 * </pre>
 */
public abstract class TestingServiceModule extends AbstractModule {

    /**
     * Constructor for use by subclasses.
     */
    protected TestingServiceModule() {
    }

    /**
     * Returns a new module which will configure bindings for all the specified {@code services}.
     *
     * @param services the testing service classes to bind
     * @return a module installing those bindings
     */
    public static TestingServiceModule forServices(Iterable<Class<? extends TestingService>> services) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a new module which will configure bindings for all the specified {@code services}.
     *
     * @param services the testing service classes to bind
     * @return a module installing those bindings
     */
    @SafeVarargs
    @CheckReturnValue
    public static TestingServiceModule forServices(Class<? extends TestingService>... services) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a new module which will bind the supplied {@code services} as instances.
     *
     * @param services the testing service instances to bind
     * @return a module installing those bindings
     */
    @CheckReturnValue
    public static TestingServiceModule forServices(TestingService... services) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final void configure() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Binds {@code testingService} as a {@link TestingService} instance.
     *
     * @param testingService the instance to bind
     */
    protected final void bindTestingService(TestingService testingService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Binds {@code testingService} as a {@link TestingService} class.
     *
     * @param testingService the class to bind, instantiated by Guice on first use
     */
    protected final void bindTestingService(Class<? extends TestingService> testingService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Implementing classes should override this method and call {@link
     * #bindTestingService(TestingService)} from within it.
     */
    protected abstract void configureTestingServices();

    /**
     * Testing service which enables support for Guava's {@link TearDownAccepter}.
     */
    static class TearDownAccepterModule extends TestingServiceModule {

        @Override
        protected void configureTestingServices() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static class TearDownService implements TestingService, TearDownAccepter {

            private final TearDownStack tearDowns = new TearDownStack();

            @Override
            public void addTearDown(TearDown tearDown) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @AfterTest
            void tearDown() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
    }
}

package com.webapp.Services;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * class that implements a token bucket architecture.
 * Objects type used in buckets must be stateless, so that they can be recycled.
 * A bucket is a collection of type T, that reuses whenever possible already
 * created objects,
 * and scheule their deletion when the method
 * {@link TokenBucket#destroy(Object)} is called.
 * For every {@link TokenBucket#create()}, there must be an
 * {@link TokenBucket#destroy(Object)} call,
 * so that no objects are left free. deletion/creation should be handled only by
 * the bucket itself.
 * A virtual thread is started when the class is created, so that it can handle
 * deletion schedule of
 * instances.
 */
public class TokenBucket<T> {
      private class Token {
            private final T value;
            private int creation;

            Token(T value) {
                  this.value = value;
                  this.creation = TokenBucket.TTL;
            }
      }

      private final static long SLEEP_TIME = 5000;
      private final static int TTL = 3; // wait for 5000*3 before deleting a token;

      private final List<T> bucket;
      private final List<Token> dirty;
      private final Thread cleaner;
      private final Supplier<T> constructor;
      private final Consumer<T> destroyer;

      public TokenBucket(Supplier<T> constructor, Consumer<T> destroyer) {
            this.bucket = new ArrayList<>();
            this.dirty = new ArrayList<>();
            this.constructor = constructor;
            this.destroyer = destroyer;

            // watch
            // https://docs.oracle.com/en/java/javase/21/core/virtual-threads.html#GUID-6444CF1A-FCAD-4F8A-877F-4A72AA0143B7
            // as reference
            cleaner = new Thread(() -> {
                  while (true) {
                        try {
                              Thread.sleep(SLEEP_TIME);
                              clean();
                        } catch (InterruptedException e) {
                              e.printStackTrace();
                        }
                  }
            });
            cleaner.start();
            cleaner.setPriority(Thread.MIN_PRIORITY);
      }

      private synchronized void clean() {
            List<Token> deleted = new ArrayList<>();

            for (Token token : dirty) {
                  if (token.creation <= 0) {
                        deleted.add(token);
                        destroyer.accept(token.value);
                  } else {
                        token.creation--;
                  }
            }

            dirty.removeAll(deleted);
      }

      /**
       * create an instance of type T
       *
       * @return a new instance of T, created with the
       *         constructor passed as argument, if no other value
       *         are available at the moment, otherwise return a previously
       *         destroyed object. Every time an object is created with this method,
       *         {@link TokenBucket#destroy(Object)} must be called, to schedule a
       *         future free.
       *         No destruction of objects can produce memory leaks, so it's highly
       *         discouraged.
       */
      public synchronized T create() {
            T token = null;

            if (dirty.size() > 0) {
                  token = dirty.remove(0).value;
            } else {
                  token = constructor.get();
            }

            bucket.add(token);

            return token;
      }

      /**
       * destroy an object previously created with {@link TokenBucket#create()}.
       *
       * @param value the object to free. Note that the object must be clean, because
       *              it can be reused, so you don't want to recycle a dirty object.
       *              Objects used in Token
       *              Bucket, generally, must be stateless.
       * @throws IllegalStateException if the token deleted wasn't created
       *                               with the {@link TokenBucket#create()} method
       */
      public void destroy(T value) {
            if (!bucket.remove(value)) {
                  throw new IllegalStateException("[TOKEN_BUCKET] deleted invalid value");
            }

            dirty.add(new Token(value));
      }

      /**
       * call the destroyer on each object, even if is currently active (a.k.a was not
       * deleted with {@link TokenBucket#destroy(Object)} )
       */
      public void clear() {
            for (Token token : dirty) {
                  destroyer.accept(token.value);
            }

            for (T value : bucket) {
                  destroyer.accept(value);
            }

            dirty.clear();
            cleaner.interrupt();
      }
}
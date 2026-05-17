#include <pthread.h>
#include <stdio.h>

#define THREAD_COUNT 2

pthread_mutex_t pay_mutex = PTHREAD_MUTEX_INITIALIZER;

static int limit = 10000;

static void check(void) {
  printf("check limit:%d\n", limit);
}

static void* pay(void *ptr) {
  int amount = *(int*)ptr;

  pthread_mutex_lock(&pay_mutex);
  printf("pay start ID:%d\n", gettid());
//  printf("pay start ID:%lu\n", pthread_self());
  if (limit >= amount) {
    usleep(100 * 1000);
    limit = limit - amount;
  } else {
    printf("You have exceeded your limit!\n");
  }
  printf("pay end ID:%d\n", gettid());
//  printf("pay end ID:%lu\n", pthread_self());
  pthread_mutex_unlock(&pay_mutex);

  return NULL;
}

int main() {
  pthread_t threads[THREAD_COUNT];
  int thread_args[THREAD_COUNT];

  check();

  for (int i = 0; i < THREAD_COUNT; i++) {
    thread_args[i] = 4000 * (i + 1);
    pthread_create(&threads[i], NULL, pay, &thread_args[i]);
//    printf("threads[%d]:%lu\n", i, (unsigned long)threads[i]);
  }

  for (int i = 0; i < THREAD_COUNT; i++) {
    pthread_join(threads[i], NULL);
  }

  check();

  return 0;
}

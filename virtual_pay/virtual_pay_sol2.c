#include <pthread.h>
#include <semaphore.h>
#include <stdio.h>

#define THREAD_COUNT 2

sem_t pay_semaphore;

static int limit = 10000;

static void check(void) {
  printf("check limit:%d\n", limit);
}

static void* pay(void *ptr) {
  int amount = *(int*)ptr;

  sem_wait(&pay_semaphore);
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
  sem_post(&pay_semaphore);

  return NULL;
}

int main() {
  pthread_t threads[THREAD_COUNT];
  int thread_args[THREAD_COUNT];

  // セマフォ初期化
  // 第2引数 0:スレッド間共有 1:プロセス間共有
  // 第3引数 2:同時に許可する数(カウンター初期値)
  sem_init(&pay_semaphore, 0, 1);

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

  // セマフォ破棄
  sem_destroy(&pay_semaphore);

  return 0;
}

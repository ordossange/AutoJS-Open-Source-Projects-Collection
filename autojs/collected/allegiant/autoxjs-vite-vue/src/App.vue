<script lang="ts" setup>
import { showNotify } from 'vant';
import { ref } from 'vue';

const tabs = [
  {
    name: 'mine',
    title: '我的',
  },
  {
    name: 'location',
    title: '记忆图',
  },
  {
    "name": "boss",
    title: "boss图"
  },
  {
    name: 'routine',
    title: '常规图',
  },
  {
    name: 'timing',
    title: '定时图',
  }

];
const active = ref(tabs[1].name);

// 屏幕高度
const screenHeight = document.documentElement.clientHeight;
const offset = ref({ y: screenHeight - 150, x: -1 });

const onClickBubble = () => {
  // autox 震动
  $autox.callHandler('ExecScript', 'test', (data: string) => {
    // 接收参数
    showNotify({
      type: 'primary',
      message: '测试 ' + data,
      duration: 1000,
    })
  })
};

</script>

<template>
  <div class="home">
    <div class="sidebar">
      <van-sidebar v-model="active" route>
        <van-sidebar-item v-for="tab in tabs" :title="tab.title" :key="tab.name" :to="'/' + tab.name" />
      </van-sidebar>
    </div>
    <div class="content">
      <RouterView />
    </div>
  </div>

  <van-floating-bubble v-model:offset="offset" icon="chat" @click="onClickBubble" />
</template>
<style>
.home {
  height: 100%;
  display: flex;
  flex-direction: row;

  .sidebar {}

  .content {
    flex: 1;
  }
}
</style>

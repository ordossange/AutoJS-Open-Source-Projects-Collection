<script setup lang="ts">
import { onMounted } from 'vue';


onMounted(() => {
 $autox.callHandler('requestCaptureshot', '', (data) => {
    console.log(data);
  });

  
});

function captureScreen() {
  $autox.callHandler('captureScreen', '', (data) => {
    console.log(data);
  });
}

</script>
<template>
  <div>
    <van-nav-bar title="记忆" />
    <van-button type="primary" @click="captureScreen">截图</van-button>
  </div>
</template>

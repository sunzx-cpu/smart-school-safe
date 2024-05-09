<template>
  <div>
  </div>
</template>

<script setup name="CacheList">
import { ref, onMounted, onUnmounted } from 'vue';
import useUserStore from "@/store/modules/user";

const { proxy } = getCurrentInstance();

const data = ref(0);

const timeout = ref(28 * 1000); // 30秒一次心跳

const timeoutObj = ref(null); // 心跳心跳倒计时

const serverTimeoutObj = ref(null); // 心跳倒计时

const timeoutnum = ref(null); // 断开 重连倒计时

const lockReconnect = ref(null);

const websocket = ref(null);

const initWebSocket = () => {
  const url = 'ws://127.0.0.1:9090/websocket/message/' + useUserStore().userId;
  websocket.value = new WebSocket(url);
  // 连接错误
  websocket.value.onerror = setErrorMessage;

  // 连接成功
  websocket.value.onopen = setOnopenMessage;

  // 收到消息的回调
  websocket.value.onmessage = setOnmessageMessage;

  // 连接关闭的回调
  websocket.value.onclose = setOncloseMessage;

  // 监听窗口关闭事件，当窗口关闭时，主动去关闭websocket连接，防止连接还没断开就关闭窗口，server端会抛异常。
  window.addEventListener('beforeunload', onbeforeunload);
};

const reconnect = () => { // 重新连接
  if (lockReconnect.value) return;
  lockReconnect.value = true;
  // 没连接上会一直重连，设置延迟避免请求过多
  timeoutnum.value && clearTimeout(timeoutnum.value);
  timeoutnum.value = setTimeout(() => {
    // 新连接
    initWebSocket();
    lockReconnect.value = false;
  }, 5000);
};

const reset = () => { // 重置心跳
  // 清除时间
  clearTimeout(timeoutObj.value);
  clearTimeout(serverTimeoutObj.value);
  // 重启心跳
  start();
};

const start = () => { // 开启心跳
  timeoutObj.value && clearTimeout(timeoutObj.value);
  serverTimeoutObj.value && clearTimeout(serverTimeoutObj.value);
  timeoutObj.value = setTimeout(() => {
    // 这里发送一个心跳，后端收到后，返回一个心跳消息，
    if (websocket.value && websocket.value.readyState == 1) { // 如果连接正常
      const actions = { "heartbeat": "12345" };
      websocketsend(JSON.stringify(actions));
    } else { // 否则重连
      reconnect();
    }
    serverTimeoutObj.value = setTimeout(() => {
      // 超时关闭
      websocket.value.close();
    }, timeout.value);

  }, timeout.value)
};

const setOnmessageMessage = (event) => {
  const obj = JSON.parse(event.data);
  console.log("obj", obj);
  switch (obj) {
    case 'heartbeat':
      // 收到服务器信息，心跳重置
      reset();
      break;
    case 'key':
      data.value = obj.data;
      console.log("接收到的服务器消息：", obj.data);
      if (obj.data.type === 'sendMessage') {
        proxy.$modal.notifySuccess(obj.data);
      }
      break;
  }
};

const setErrorMessage = () => {
  // 重连
  reconnect();
  console.log("WebSocket连接发生错误" + '   状态码：' + websocket.value.readyState)
}
const setOnopenMessage = () => {
  //开启心跳
  start();
  console.log("WebSocket连接成功" + '   状态码：' + websocket.value.readyState)
}
const setOncloseMessage = () => {
  //重连
  reconnect();
  console.log("WebSocket连接关闭" + '   状态码：' + websocket.value.readyState)
}
const onbeforeunload = () => {
  closeWebSocket();
}
//websocket发送消息
const websocketsend = (messsage) => {
  websocket.value.send(messsage)
},
  constcloseWebSocket = () => { // 关闭websocket
    websocket.value.close()
  }
//socket--end

// 初始化websocket
initWebSocket()
</script>
<template>
    <el-button @click="showHandler">点击显示</el-button>
    <el-dialog v-model="qrcodeShow" @close="closeHandler" width="340" align-center>
        <qrcode-vue :value="qrCode" size="300" />
    </el-dialog>


</template>

<script setup lang="ts">
import { ref } from "vue";
import QrcodeVue from "qrcode.vue";

const props = defineProps({
    // 当前的值
    value: {
        type: String,
        default: "",
    },
});

const qrcodeShow = ref(false);
const qrCode = ref("");

const showHandler = () => {
    qrcodeShow.value = true;
    // 此处赋值，使用网络请求的数据
    qrCode.value = props.value;
};
const closeHandler = () => {
    qrcodeShow.value = false;
};
</script>

<style scoped lang="scss"></style>
<!-- 蓝色简洁注册页面 -->
<template>
	<view class="t-register">
		<!-- 页面装饰图片 -->
		<image class="img-a" src="/static/img/b-1.png"></image>
		<image class="img-b" src="/static/img/b-2.png"></image>
		<!-- 标题 -->
		<view class="t-b">{{ title }}</view>
		<view class="t-b2">{{ subTitle }}</view>
		<form class="cl">
			<!-- 注册账号 -->
			<view class="register-form-item">
				<u-input v-model="username" placeholder="请输入注册用户名" maxlength="30">
					<u-icon slot="prefix" name="account" size="35px"></u-icon>
				</u-input>
			</view>
			<!-- 注册密码 -->
			<view class="register-form-item">
				<u-input v-model="password" type="password" placeholder="请输入注册密码" maxlength="16">
					<u-icon slot="prefix" name="lock" size="35px"></u-icon>
				</u-input>
			</view>
			<!-- 注册密码 -->
			<view class="register-form-item">
				<u-input v-model="newPassword" type="password" placeholder="请确认注册密码" maxlength="16">
					<u-icon slot="prefix" name="lock" size="35px"></u-icon>
				</u-input>
			</view>
			<!-- 图形验证码 -->
			<view class="register-form-item t-captcha">
				<u-input v-model="captchaCode" type="number" placeholder="请输入验证码" maxlength="4">
					<u-icon slot="prefix" name="fingerprint" size="35px"></u-icon>
				</u-input>
				<image :src="captcha" @click="getCaptcha" class="t-captcha-img"></image>
			</view>
			<button @tap="register()">注 册</button>
			<view class="login-text" @click="navigateTo('/pages/login/index')"><u--text type="primary" text="点击登录"></u--text></view>
		</form>
	</view>
</template>
<script>
	import * as CaptchaApi from '@/api/captcha'
	import {
		isEmpty
	} from '@/utils/verify.js'

	export default {
		data() {
			return {
				title: '智慧校园安全报警系统',
				subTitle: '欢迎回来，开始工作吧！',
				// 图形验证码信息
				captcha: null,
				// 注册账号
				username: '',
				// 密码
				password: '',
				newPassword: '',
				// 图形验证码
				captchaCode: '',
				uuid: ''
			};
		},
		created() {
			// 获取图形验证码
			this.getCaptcha()
		},
		methods: {
			// 获取图形验证码
			getCaptcha() {
				const app = this
				CaptchaApi.image().then(result => {
					app.captcha = 'data:image/gif;base64,' + result.img
					app.uuid = result.uuid
				})
			},
			// 验证表单内容
			validItem() {
				const app = this
				if (isEmpty(app.username)) {
					uni.$u.toast('请输入注册用户名')
					return false
				}
				if (isEmpty(app.password)) {
					uni.$u.toast('请输入注册密码')
					return false
				}
				if (isEmpty(app.newPassword)) {
					uni.$u.toast('请确认注册密码')
					return false
				}
				if (isEmpty(app.captchaCode)) {
					uni.$u.toast('请输入验证码')
					return false
				}
				return true
			},
			// 确认注册
			register() {
				const app = this
				let valid = app.validItem();
				if (app.password !== app.newPassword) {
					uni.$u.toast('两次密码输入不一致')
					return
				}
				if (valid) {
					app.isLoading = true
					app.$store.dispatch('register', {
							username: app.username,
							password: app.password,
							code: app.captchaCode,
							uuid: app.uuid
						}).then(result => {
							uni.switchTab({
								url: '/pages/index/index',
								fail(err) {
									console.log(err)
								}
							})
						})
						.catch(err => {
							app.captchaCode = ''
							app.getCaptcha()
						})
						.finally(() => app.isLoading = false)
				}
			},
			navigateTo(url) {
				uni.navigateTo({
					url: url
				})
			},
		}
	};
</script>
<style lang="scss" scoped>
	@import 'index.scss';
</style>
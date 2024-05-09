<template>
	<view>
		<view class="margin">
			<view class="tm">填写上报信息</view>
			<uni-forms ref="form" :modelValue="form" :rules="rules">
				<view class="margin-top">
					<uni-forms-item label="区域名称" name="areaName" required label-width="80">
						<u-input disabled v-model="form.areaName"></u-input>
					</uni-forms-item>
				</view>
				<view class="margin-top">
					<uni-forms-item label="异常位置" name="areaAddress" required label-width="80">
						<u-input disabled v-model="form.areaAddress"></u-input>
					</uni-forms-item>
				</view>
				<view class="margin-top">
					<uni-forms-item label="具体位置" name="location" required label-width="80">
						<u-input placeholder="请输入具体位置" v-model="form.location"></u-input>
					</uni-forms-item>
				</view>
				<view class="margin-top">
					<uni-forms-item label="标题" name="title" required label-width="80">
						<u-input placeholder="请输入标题" v-model="form.title"></u-input>
					</uni-forms-item>
				</view>
				<view class="margin-top">
					<uni-forms-item label="内容" name="content" required label-width="80">
						<u-textarea placeholder="请输入内容" v-model="form.content" count></u-textarea>
					</uni-forms-item>
				</view>
				<view class="margin-top">
					<uni-forms-item label="图片" name="images" required label-width="80">
						<u-upload :fileList="imageList" @afterRead="afterRead" @delete="deletePic" :multiple="false"
							:maxCount="3"></u-upload>
					</uni-forms-item>
				</view>
			</uni-forms>
			<u-button color="#339d5b" text="发 布" @click="addErrorRecords()" :customStyle="{width:'45%'}"></u-button>
		</view>
	</view>
</template>

<script>
	import * as AppApi from '@/api/app'
	const {
		environment
	} = require('@/config/environment.js')
	import {
		ACCESS_TOKEN
	} from '@/store/mutation-types'
	import storage from '@/utils/storage';

	export default {
		data() {
			return {
				user: {},
				categoryList: [],
				deviceList: [],
				form: {
					areaId: '',
					areaName: '',
					areaAddress: '',
					location: '',
					title: '',
					content: '',
					images: ''
				},
				// 校验规则
				rules: {
					areaId: {
						rules: [{
							required: true,
							errorMessage: '区域不能为空'
						}]
					},
					location: {
						rules: [{
							required: true,
							errorMessage: '具体位置不能为空'
						}]
					},
					title: {
						rules: [{
							required: true,
							errorMessage: '标题不能为空'
						}]
					},
					content: {
						rules: [{
							required: true,
							errorMessage: '内容不能为空'
						}]
					}
				},
				imageList: []
			}
		},
		onLoad(e) {
			if (e.info) {
				let area = JSON.parse(decodeURIComponent(e.info))
				this.form.areaId = area.areaId
				this.form.areaName = area.areaName
				this.form.areaAddress = area.areaAddress
			}
		},
		methods: {
			// 删除图片
			deletePic(event) {
				this[`imageList`].splice(event.index, 1)
			},
			// 新增图片
			async afterRead(event) {
				// 当设置 multiple 为 true 时, file 为数组格式，否则为对象格式
				let lists = [].concat(event.file)
				let imageListLen = this[`imageList`].length
				lists.map((item) => {
					this[`imageList`].push({
						...item,
						status: 'uploading',
						message: '上传中'
					})
				})
				for (let i = 0; i < lists.length; i++) {
					const result = await this.uploadFilePromise(lists[i].url)
					let item = this[`imageList`][imageListLen]
					this[`imageList`].splice(imageListLen, 1, Object.assign(item, {
						status: 'success',
						message: '',
						url: result
					}))
					imageListLen++
				}
			},
			uploadFilePromise(url) {
				return new Promise((resolve, reject) => {
					let a = uni.uploadFile({
						url: environment.baseURL + '/common/upload',
						filePath: url,
						name: 'file',
						header: {
							'Authorization': 'Bearer ' + storage.get(ACCESS_TOKEN)
						},
						success: (res) => {
							setTimeout(() => {
								resolve(JSON.parse(res.data).fileName)
							}, 1000)
						}
					});
				})
			},
			// 发布
			addErrorRecords() {
				if (this.imageList) {
					this.form.images = this.imageList.map(m => m.url).join(",")
				}
				this.$refs['form'].validate().then(res => {
					AppApi.addErrorRecords(this.form).then(res => {
						uni.$u.toast('发布成功')
						setTimeout(() => {
							uni.switchTab({
								url: '/pages/index/index'
							})
						}, 1000)

					})
				}).catch(err => {
					console.log('err', err);
				})
			},
		}
	}
</script>

<style lang="scss" scoped>
	.margin {
		margin: 40rpx;

		.tm {
			text-align: center;
			margin: 40rpx;
		}

		.margin-top {
			margin-top: 20rpx;
		}
	}
</style>
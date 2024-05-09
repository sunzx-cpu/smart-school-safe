<template>
	<view class="container">
		<view class="margin-left margin-right">
			<u-search placeholder="请输入关键字查询" shape="round" v-model="searchVal" :clearabled="true" :showAction="true"
				actionText="搜索" @search="getErrorRecordsList" @custom="getErrorRecordsList"></u-search>
		</view>

		<z-paging ref="paging" v-model="errorRecordsList" use-page-scroll :refresher-enabled="true"
			@query="getErrorRecordsList">
			<uni-card v-for="(item, index) in errorRecordsList" :key="index" padding="0" spacing="0">
				<template v-slot:cover>
					<view class="custom-image">
						<u-swiper :list="item.images" :height="180"></u-swiper>
						<view class="image-content">
							<text class="uni-subtitle uni-white">{{item.title}}</text>
						</view>
					</view>
				</template>
				<view class="uni-body margin">
					<view class="body-title">
						{{item.content}}
					</view>
					<view class="margin">
						<text class="card-actions-item-text">地址：{{item.areaAddress}}</text>
					</view>
					<view class="margin">
						<text class="card-actions-item-text">具体位置：{{item.location}}</text>
					</view>
				</view>
			</uni-card>
		</z-paging>
	</view>
</template>

<script>
	import * as AppApi from '@/api/app'
	const {
		environment
	} = require('@/config/environment.js')

	export default {
		data() {
			return {
				imageUrl: environment.baseURL,
				searchVal: '',
				errorRecordsList: []
			}
		},
		methods: {
			getErrorRecordsList(pageNo, pageSize) {
				AppApi.getErrorRecordsList({
					pageNo,
					pageSize,
					title: this.searchVal
				}).then(res => {
					const list = res.rows
					list.forEach(item => {
						if (item.images) {
							let images = []
							item.images.split(",").forEach(i => {
								images.push(environment.baseURL + i)
							})
							item.images = images
						}
					})
					this.$refs.paging.complete(list);
				}).catch(res => {
					this.$refs.paging.complete(false);
				})
			}
		}
	}
</script>

<style scoped lang="scss">
	page {
		background-color: #f1f1f1 !important;
	}

	.container {
		overflow: hidden;
	}

	.custom-image {
		flex: 1;
		flex-direction: row;
		position: relative;
	}

	.title-icon {
		position: absolute;
		top: 15rpx;
		right: 5%;
		font-size: 30rpx;
		font-weight: 400;
		color: #E93F48;
		border-radius: 6upx;
		padding: 4upx;
		border: .0625rem solid #E93F48;
		transform: rotate(-15deg);
		z-index: 999;
	}

	.title-icon1 {
		position: absolute;
		top: 15rpx;
		right: 5%;
		font-size: 30rpx;
		font-weight: 400;
		color: #00aa00;
		border-radius: 6upx;
		padding: 4upx;
		border: .0625rem solid #00aa00;
		transform: rotate(-15deg);
		z-index: 999;
	}

	.image-content {
		position: absolute;
		bottom: 4px;
		left: 0;
		right: 0;
		height: 40px;
		background-color: rgba($color: #000000, $alpha: 0.4);
		display: flex;
		flex-direction: row;
		align-items: center;
		padding: 0 15px;
		font-size: 15px;
		color: #fff;
		line-height: 40px;
		@include text-ellipsis(1);
	}

	.body-title {
		@include text-ellipsis(3);
	}

	.card-actions {
		display: flex;
		flex-direction: row;
		justify-content: space-around;
		align-items: center;
		height: 45px;
		border-top: 1px #eee solid;
	}

	.card-actions-item {
		display: flex;
		flex-direction: row;
		align-items: center;
	}

	.card-actions-item-text {
		font-size: 12px;
		color: #666;
		margin-left: 5px;
	}

	.margin {
		margin: 20rpx;

		.tm {
			text-align: center;
			margin: 40rpx;
		}
	}

	.margin-top .margin-left .margin-right {
		margin-top: 20rpx;
	}
</style>
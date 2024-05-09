<template>
	<view>
		<view class="margin">
			<view style="font-weight: bold;">{{notice.noticeTitle}}</view>
			<view class="subtitle">
				<view style="font-size: 14px;color: gray;">{{notice.createTime}}</view>
			</view>
			<view class="subtitle">
				<view style="font-size: 14px;color: gray;">{{news.noticeDesc}}</view>
			</view>
		</view>
		<view class="margin">
			<u-parse :content="notice.noticeContent"></u-parse>
		</view>
		<view style="height: 80rpx;"></view>
	</view>
</template>

<script>
	import * as AppApi from '@/api/app'
	
	export default {
		data() {
			return {
				notice: {},
			}
		},
		onLoad(option) {
			this.getNoticeInfo(option.noticeId)
		},
		methods: {
			// 查询公告信息
			getNoticeInfo(noticeId) {
				AppApi.getNoticeInfo(noticeId).then(res => {
					this.notice = res.data
				})
			},
		}
	}
</script>

<style scoped lang="scss">
	page {
		background-color: #FFF;
	}
	
	.margin {
		margin: 20rpx;
	}
	
	.subtitle {
		display: flex;
		justify-content: space-between;
		align-items: center;
		margin-top: 20rpx;
	}
</style>
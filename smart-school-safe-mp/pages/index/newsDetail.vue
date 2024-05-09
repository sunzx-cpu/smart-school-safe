<template>
	<view>
		<view class="margin">
			<view style="font-weight: bold;">{{news.noticeTitle}}</view>
			<view class="subtitle">
				<view style="font-size: 14px;color: gray;">{{news.createTime}}</view>
			</view>
			<view class="subtitle">
				<view style="font-size: 14px;color: gray;">{{news.noticeDesc}}</view>
			</view>
		</view>
		<view class="margin">
			<u-parse :content="news.noticeContent"></u-parse>
		</view>
		<view style="height: 80rpx;"></view>
	</view>
</template>

<script>
	import * as AppApi from '@/api/app'
	
	export default {
		data() {
			return {
				news: {},
			}
		},
		onLoad(option) {
			this.getNewsInfo(option.newsId)
		},
		methods: {
			// 查询公告信息
			getNewsInfo(newsId) {
				AppApi.getNoticeInfo(newsId).then(res => {
					this.news = res.data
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
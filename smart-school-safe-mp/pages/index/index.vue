<template>
	<view>
		<Navbar :hideBtn="true" title="首页" bgColor="#fff" :h5Show="false" :fixed="false"></Navbar>

		<!-- banner图 -->
		<view class="uni-padding-wrap">
			<view class="page-section swiper">
				<view class="page-section-spacing">
					<u-swiper :list="bannerList" keyName="bannerImg" indicator circular height="200"></u-swiper>
				</view>
			</view>
		</view>

		<u-notice-bar :text="noticeTitle" direction="column" @click="toNoticeDetail"></u-notice-bar>

		<view class="menu" style="background-color: #FFF;border-radius: 12px;height: 200rpx;">
			<view class="menu-info" style="width: 50%;" @click="toScan()">
				<view style="font-weight: bold;font-size: 14px;">SCAN</view>
				<view style="font-weight: bold;font-size: 22px;">扫码上报</view>
				<view style="font-size: 12px; color: gray;">点我扫描地图二维码</view>
			</view>
			<view style="transform: rotate(90deg);">
				<u-icon name="minus" color="#dadada" size="28"></u-icon>
			</view>
			<view class="menu-info" style="width: 50%;" @click="toRecords()">
				<view style="font-weight: bold;font-size: 14px;">RECORDS</view>
				<view style="font-weight: bold;font-size: 22px;">上报记录</view>
				<view style="font-size: 12px; color: gray;">点我查询上报记录</view>
			</view>
		</view>

		<uni-section class="mb-10" title="文章列表" type="line"></uni-section>
		<view class="zone">
			<z-paging ref="paging" v-model="newsList" :refresher-enabled="true" use-page-scroll @query="getNewsList()">
				<view class="item" v-for="(item, index) in newsList" :key="index" @click="toNewsDetail(item.noticeId)">
					<view class="cover">
						<u-image class="img" height="100px" width="150px" :src="item.cover" mode="aspectFill"></u-image>
					</view>
					<view class="content">
						<view class="info">
							<view class="title">{{ item.noticeTitle }}</view>
							<view class="flex-row">
								<text class="summary">{{ item.noticeDesc }}</text>
							</view>
						</view>
					</view>
				</view>
			</z-paging>
		</view>

		<u-notify ref="message"></u-notify>
	</view>
</template>

<script>
	import Navbar from '@/components/navbar/Navbar'
	import * as AppApi from '@/api/app'
	const {
		environment
	} = require('@/config/environment.js')

	export default {
		components: {
			Navbar,
		},
		data() {
			return {
				socketTask: null,
				bannerList: [],
				baseList: [],
				categoryList: [],
				noticeList: [],
				noticeTitle: [],
				newsList: [],
				userInfo: {}
			}
		},
		onLoad() {
			// 初始化websocket
			this.initWebSocket()
			this.getBannerList()
			this.getNoticeList()
		},
		methods: {
			initWebSocket() {
				const app = this
				app.$store.dispatch('Info').then(res => {
					let url = environment.webSocketURL + '/' + res.user.userId
					this.socketTask = uni.connectSocket({
						url: url,
						success: (resData) => {
							console.log("websocket链接成功")
						},
						fail: (err) => {
							console.log("错误信息")
						},
						complete: (res) => {
							console.log("都要执行")
						}
					});

					uni.onSocketMessage(function(res) {
						let data = JSON.parse(res.data)
						console.log(data)
						if (data.type === 'sendMessage') {
							app.$refs.message.show({
								top: 90,
								type: 'success',
								message: data.data
							})
						}
					});
				})
			},
			getBannerList() {
				AppApi.getBannerList().then(res => {
					if (res) {
						this.bannerList = res.data
						this.bannerList.forEach(item => {
							item.bannerImg = environment.baseURL + item.image
						})
					}
				})
			},
			// 查询公告列表
			getNoticeList() {
				this.noticeTitle = []
				AppApi.getNoticeList({
					pageNo: 0,
					pageSize: 100,
					noticeType: '2'
				}).then(res => {
					this.noticeList = res.rows
					res.rows.forEach(item => {
						this.noticeTitle.push(item.noticeTitle)
					})
				})
			},
			// 查询文章列表
			getNewsList(pageNo, pageSize) {
				AppApi.getNoticeList({
					pageNo,
					pageSize,
					noticeType: '3'
				}).then(res => {
					const list = res.rows
					list.forEach(item => {
						item.cover = environment.baseURL + item.cover
					})
					this.$refs.paging.complete(list);
				})
			},
			toNoticeDetail(index) {
				uni.navigateTo({
					url: "/pages/index/noticeDetail?noticeId=" + this.noticeList[index].noticeId
				})
			},
			toNewsDetail(newsId) {
				uni.navigateTo({
					url: "/pages/index/newsDetail?newsId=" + newsId
				})
			},
			toScan() {
				uni.scanCode({
					success: (res) => {
						console.log(res)
						// 扫描成功回调
						if (res.result) {
							// 通常二维码含有跳转的页面路径或其他信息
							// 这里以跳转到某个页面为例
							let pagePath = '/pages/records/add'; // 需要跳转的页面路径
							// 解析二维码内容，可以根据实际内容进行调整
							// 例如二维码含有页面路径
							if (res.result.indexOf('http') === 0) {
								// 这里可以处理网络链接，或者直接跳转
								// uni.navigateTo({
								//   url: '/path/to/webview?url=' + encodeURIComponent(res.result)
								// });
								// 使用uni.navigateTo跳转到网络链接对应的页面
								uni.navigateTo({
									url: pagePath + '?qrcode=' + encodeURIComponent(res.result)
								});
							} else {
								// 如果二维码含有其他信息，可以在这里处理
								uni.navigateTo({
									url: pagePath + '?info=' + encodeURIComponent(res.result)
								});
							}
						}
					},
					fail: () => {
						// 扫描失败处理
						uni.showToast({
							title: '扫描失败',
							icon: 'none'
						});
					}
				});
			},
			toRecords() {
				uni.switchTab({
					url: '/pages/records/index'
				})
			},
		}
	}
</script>

<style lang="scss">
	page {
		background-color: #f6f6f6;
	}

	.menu {
		margin: 20rpx;
		display: flex;
		justify-content: space-between;
		align-items: center;

		.menu-info {
			align-items: center;
			text-align: center;
			margin-left: 20rpx;
		}
	}

	.zone {
		.item {
			padding: 10rpx;
			margin-bottom: 10rpx;
			background-color: #FFF;
			display: flex;
			justify-content: space-between;
			align-items: center;

			.title {
				font-weight: bold;
				margin-bottom: 30rpx;
				height: 80rpx;
				line-height: 1.4;
				font-size: 15px;
				@include text-ellipsis(2);
			}

			.content {
				align-items: flex-start;
				flex-direction: row;
				padding-left: 20rpx;

				.info {
					.summary {
						color: #777;
						height: 120rpx;
						font-size: 24rpx;
						line-height: 1.6;
						margin-bottom: 10rpx;
						@include text-ellipsis(3);
					}

					.date {
						font-size: 24rpx;
						color: gray;
						opacity: 0.6;
					}

					.views {
						color: #999;
						font-size: 24rpx;
					}
				}

				.cover {
					width: 140rpx;
					height: 120rpx;

					.img {
						width: 100%;
						height: 100%;
						border-radius: 4rpx;
					}
				}
			}
		}
	}
</style>
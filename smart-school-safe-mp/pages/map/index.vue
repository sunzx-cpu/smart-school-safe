<template>
	<view class="container">
		<map id="map" ref="map" :style="'width: ' + width + '; height: ' + height + ';'" :scale="map.scale"
			@regionchange="regionchange" @updated="updated" :latitude="map.latitude" :longitude="map.longitude"
			:markers="covers" @markertap="markertap">
		</map>
		<view v-if="showAreaInfo">
			<view style="position: fixed;top: 65%;width: 90%;margin-left: 5%;margin-right: 5%;">
				<uni-card :is-shadow="true" is-full :padding="0">
					<scroll-view scroll-y="true" class="scroll-Y">
						<view class="map-left">
							<view>
								<u-image :src="imageUrl + area.image" width="100px" height="100px"></u-image>
							</view>
							<view class="map-right">
								<view>名称：{{area.name}}</view>
								<view>位置：{{area.address}}</view>
								<view>
									<canvas id="qrcode" canvas-id="qrcode" style="width: 100px;height: 100px;"></canvas>
								</view>
							</view>
						</view>
					</scroll-view>
				</uni-card>
			</view>
		</view>
	</view>
</template>

<script>
	import * as AppApi from '@/api/app'
	const {
		environment
	} = require('@/config/environment.js')
	import UQRCode from '../../uni_modules/Sansnn-uQRCode/js_sdk/uqrcode/uqrcode.js';

	var map;

	export default {
		data() {
			return {
				imageUrl: environment.baseURL,
				showAreaInfo: false,
				height: '500px',
				width: '500px',
				map: {
					scale: 13,
					latitude: 39.909,
					longitude: 116.39742
				},
				covers: [{
					latitude: 39.909,
					longitude: 116.39742
				}],
				list: [],
				area: {}
			};
		},
		onLoad() {
			// 创建地图上下文
			map = uni.createMapContext('map', this);
			uni.getSystemInfo({
				success: res => {
					this.height = res.windowHeight + 'px';
					this.width = res.windowWidth + 'px';
				}
			});

			// this.location();
			var arr = [];
			AppApi.getAreaList().then(res => {
				this.list = res.data
				for (var i = 0; i < this.list.length; i++) {
					arr.push({
						id: parseInt(this.list[i].id),
						callout: {
							content: this.list[i].name,
							color: '#FFF',
							borderRadius: 12,
							bgColor: '#339d5b',
							textAlign: 'center',
							padding: 5,
							display: 'ALWAYS'
						},
						latitude: this.list[i].latitude,
						longitude: this.list[i].longitude,
						iconPath: this.imageUrl + this.list[i].image,
						width: 40,
						height: 40,
					});
				}
			})
			this.covers = arr;
		},
		methods: {
			updated() {
				console.log('渲染完成');
			},
			// 当视野发生改变
			regionchange() {
				console.log('当视野发生改变');
				// this.test();
			},
			//定位当前
			location() {
				console.log('开始获取地址');
				uni.getLocation({
					type: 'gcj02',
					success: res => {
						// console.log('地址获取成功,切换到目标点nvue', res);
						map.moveToLocation({
							latitude: res.latitude,
							longitude: res.longitude
						})
					},
					fail: () => {
						console.log('地理位置获取失败');
					}
				});
			},
			markertap(i) {
				this.showAreaInfo = true
				console.log('i', i);
				this.area = this.list.find(f => parseInt(f.id) === i.markerId);
				// 加载二维码
				// 获取uQRCode实例
				var qr = new UQRCode();
				// 设置二维码内容
				let data = {
					areaId: this.area.id,
					areaName: this.area.name,
					areaAddress: this.area.address
				}
				qr.data = JSON.stringify(data);
				// 设置二维码大小，必须与canvas设置的宽高一致
				qr.size = 100;
				// 调用制作二维码方法
				qr.make();
				// 获取canvas上下文
				var canvasContext = uni.createCanvasContext('qrcode', this); // 如果是组件，this必须传入
				// 设置uQRCode实例的canvas上下文
				qr.canvasContext = canvasContext;
				// 调用绘制方法将二维码图案绘制到canvas上
				qr.drawCanvas();
			}
		}
	};
</script>

<style scoped lang="scss">
	page {
		background-color: #f1f1f1 !important;
	}

	.container {
		overflow: hidden;
	}

	/deep/.uni-card--full {
		border-radius: 12px !important;
	}

	.map-left {
		height: 200px;
		display: flex;
		justify-content: start;
		text-align: center;
		align-items: center;
	}

	.map-right {
		display: flex;
		flex-direction: column;
		justify-content: center;
		margin-left: 20rpx;
		align-items: center;
	}
</style>
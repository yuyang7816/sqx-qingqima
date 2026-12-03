<template>
	<view class="padding" v-if="detailInfo.title">
		<view class="ym_title">{{detailInfo.title}}</view>
		<view class="flex margin-top align-center">
			<view class="time_text" v-if="detailInfo.createAt">{{detailInfo.createAt}}</view>
		</view>


		<swiper class="screen-swiper" :circular="true" :autoplay="true" interval="2500" duration="800">
			<swiper-item v-for="(item,index) in swiperList" :key="index" @tap="goNav(item.url)">
				<image :src="item" class="bannerImg" mode="aspectFill"></image>
			</swiper-item>
		</swiper>

		<u-parse class="margin-top" :content="detailInfo.content"></u-parse>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				detailInfo: {
					title: ''
				},
				swiperList: [],
				id: ''
			}
		},
		onLoad(d) {
			if (d.id) {
				this.id = d.id;
				this.getDetail();
			}
		},
		methods: {
			getDetail() {
				this.$queue.showLoading('加载中...')
				this.$Request.getT('/app/message/selectMessageById?id=' + this.id).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						this.detailInfo = res.data
						this.title = res.data.title;
						this.createAt = res.data.createAt
						this.swiperList = res.data.image ? res.data.image.split(',') : [];
					}
				});
			}
		}
	}
</script>

<style lang="less">
	page {
		background: #FFFFFF;
	}

	.bm_ppview {
		width: 750rpx;
		height: 485rpx;
		background: linear-gradient(135deg, #FFFCEF 0%, #FFFFFF 81%);
		border-radius: 24px 24px 0px 0px;
		padding: 40rpx 30rpx;

		.bm_ppTitle {
			font-family: PingFang SC;
			font-weight: bold;
			font-size: 30rpx;
			color: #333333;
		}

		.search_view {
			width: 686rpx;
			height: 90rpx;
			background: #F2F2F2;
			border-radius: 12rpx;
			margin-top: 20rpx;
			padding: 0 30rpx;
		}
	}

	.screen-swiper {
		width: 686rpx;
		height: 270rpx;
		border-radius: 32rpx;
		margin: 0 auto;
		margin-top: 30rpx;

		.bannerImg {
			width: 686rpx;
			height: 270rpx;
			border-radius: 32rpx;
		}
	}

	.saves_btn {
		width: 686rpx;
		height: 89rpx;
		background: linear-gradient(27deg, #FF6224, #FE9E62);
		border-radius: 45rpx;
		text-align: center;
		line-height: 89rpx;
		z-index: 999;
		font-family: PingFang SC;
		font-weight: 500;
		font-size: 28rpx;
		color: #FFFFFF;
		margin-top: 50rpx;
	}

	.save_btn {
		width: 686rpx;
		height: 89rpx;
		background: linear-gradient(27deg, #FF6224, #FE9E62);
		border-radius: 45rpx;
		text-align: center;
		line-height: 89rpx;
		position: fixed;
		bottom: 100rpx;
		margin-left: 4rpx;
		z-index: 999;
		font-family: PingFang SC;
		font-weight: 500;
		font-size: 28rpx;
		color: #FFFFFF;
	}

	.bm_img {
		display: flex;
		width: 50rpx;
		height: 50rpx;
		position: relative;

		image {
			border-radius: 50rpx;
			width: 50rpx;
			height: 50rpx;
			position: absolute;
		}
	}

	.bm_view {
		width: 686rpx;
		height: 90rpx;
		background: #F5F5F5;
		border-radius: 24rpx;
		padding: 20rpx 40rpx 20rpx 20rpx;
		margin-top: 30rpx;
		display: flex;
	}

	.time_text {
		font-family: PingFang SC;
		font-weight: 500;
		font-size: 24rpx;
		color: #999999;
	}

	.ym_title {
		font-weight: 500;
		font-size: 36rpx;
		color: #333333;
	}
</style>
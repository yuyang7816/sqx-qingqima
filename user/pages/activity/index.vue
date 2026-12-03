<template>
	<view>
		<view class="top_view">
			<image src="/static/dtbjt.png"></image>

			<view class="top_fgView">
				<view class="search_view flex align-center">
					<!-- <u-input v-model="keyWord" placeholder="搜索活动" prefixIcon="search" border="none"
						style="height: 78rpx;" @confirm="setSearch" /> -->
					
					<u--input placeholder="搜索活动" prefixIcon="search" border="none"
						prefixIconStyle="font-size: 22px;color: #909399;" v-model="keyWord"
						@confirm="setSearch"></u--input>
					
				</view>

				<swiper class="screen-swiper" :circular="true" :autoplay="true" interval="2500" duration="800">
					<swiper-item v-for="(item,index) in swiperList" :key="index" @tap="goNav(item.url)">
						<image :src="item.imageUrl" class="bannerImg" mode="aspectFill"></image>
					</swiper-item>
				</swiper>
			</view>
		</view>

		<view class="list_item" v-for="(item,index) in list" @tap="goDetail(item)">
			<image :src="item.titleImg ? item.titleImg : '/static/logo.png'" mode="aspectFill"></image>
			<view class="margin-left-sm">
				<view class="item_name">{{item.name}}</view>
				<view class="item_text">{{item.createTime}}</view>
			</view>
		</view>
		<empty v-if="list.length == 0"></empty>
	</view>
</template>

<script>
	import empty from '@/components/empty.vue'
	export default {
		components: {
			empty
		},
		data() {
			return {
				page: 1,
				keyWord: '',
				current: 1,
				swiperList: [],
				list: [],
			}
		},
		onLoad() {
			this.getList();
			this.getBannerList();
		},
		methods: {
			getBannerList() {
				this.$Request.getT('/app/banner/selectBannerList?classify=11').then(res => {
					if (res.code == 0) {
						this.swiperList = res.data;
					}
				})
			},
			setSearch() {
				this.page = 1;
				this.getList();
			},
			getList() {
				this.$queue.showLoading('加载中...')
				this.$Request.getT('/app/information/selectInformationList?page=' + this.page +
					'&limit=10&status=1&search=' + this.keyWord).then(res => {
					if (res.code == 0) {
						if (this.page == 1) {
							this.list = [];
						}
						res.data.records.forEach(d => {
							this.list.push(d);
						});
					}
					uni.hideLoading()
					uni.stopPullDownRefresh();
				});
			},
			checkType(index) {
				this.current = index;
			},
			goDetail(item) {
				let token = this.$queue.getData('token');
				if (token) {
					uni.navigateTo({
						url: '/pages/activity/detail?id=' + item.id
					});
				} else {
					uni.navigateTo({
						url: '/pages/public/login'
					});
				}
			},
		},
		onPullDownRefresh() {
			this.page = 1
			this.getList();
		},
		onReachBottom() {
			this.page = this.page + 1
			this.getList();
		}
	}
</script>

<style lang="less">
	page {
		background: #F6F7FB;
	}

	.list_item {
		width: 686rpx;
		height: 216rpx;
		background: #FFFFFF;
		border-radius: 24rpx;
		padding: 20rpx;
		display: flex;
		margin: 0 auto;
		margin-top: 20rpx;
		align-items: center;

		image {
			width: 229rpx;
			height: 164rpx;
			border-radius: 12rpx;
		}

		.item_name {
			font-family: Microsoft YaHei;
			font-weight: bold;
			font-size: 32rpx;
			color: #232323;
			width: 396rpx;
			overflow: hidden;
			text-overflow: ellipsis;
			display: -webkit-box;
			-webkit-line-clamp: 2;
			-webkit-box-orient: vertical;
			height: 86rpx;
		}

		.item_text {
			font-family: PingFang SC;
			font-weight: 500;
			font-size: 24rpx;
			color: #999999;
			margin-top: 30rpx;
		}
	}

	.type_view {
		width: 320rpx;
		height: 80rpx;
		background: #EDEDED;
		border-radius: 40rpx;
		text-align: center;
		line-height: 80rpx;
		font-family: PingFang SC;
		font-weight: 500;
		font-size: 28rpx;
		color: #666666;
	}

	.typeSel_view {
		width: 320rpx;
		height: 80rpx;
		background: #FFF4F0;
		border-radius: 40rpx;
		border: 2rpx solid #FF793C;
		text-align: center;
		line-height: 76rpx;
		font-family: PingFang SC;
		font-weight: bold;
		font-size: 30rpx;
		color: #FF793C;
	}

	.screen-swiper {
		width: 686rpx;
		height: 260rpx;
		border-radius: 32rpx;
		margin: 0 auto;
		margin-top: 30rpx;

		.bannerImg {
			width: 686rpx;
			height: 260rpx;
			border-radius: 32rpx;
		}
	}

	.top_view {
		width: 750rpx;
		position: relative;

		.top_fgView {
			width: 750rpx;
			height: 408rpx;
			position: absolute;
			padding: 30rpx;
			top: 0rpx;

			.search_view {
				width: 686rpx;
				height: 78rpx;
				background: #FFFFFF;
				border-radius: 39rpx;
				padding: 0 30rpx;

			}
		}

		image {
			width: 750rpx;
			height: 408rpx;
		}
	}
</style>
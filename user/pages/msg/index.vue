<template>
	<view>
		<view class="top_view">
			<image src="/static/dtbjt.png"></image>

			<view class="top_fgView">
				<view class="search_view flex align-center">
					<u-input v-model="keyWord" placeholder="搜索资讯" prefixIcon="search" border="none"
						style="height: 78rpx;" @confirm="setSearch" />
				</view>

				<swiper class="screen-swiper" :circular="true" :autoplay="true" interval="2500" duration="800">
					<swiper-item v-for="(item,index) in swiperList" :key="index" @tap="goNav(item.url)">
						<image :src="item.imageUrl" class="bannerImg" mode="aspectFill"></image>
					</swiper-item>
				</swiper>
			</view>
		</view>

		<!-- <scroll-view id="tab-bar" scroll-with-animation class="tui-scroll-h" :scroll-x="true"
			:show-scrollbar="false" style="border-bottom: 3upx solid #F8F8F8;width: 100%;">
			<view style="display: flex;">
				<view v-for="(tab, index) in tabBars" :id="tab.id" :data-current="index" @tap='tabSlect(tab)'>
					<view style="min-width: 180rpx;text-align: center;height: 80upx;line-height: 60rpx;">
						<view :style="tab.id==tabIndex?'font-weight: bold;':'color: #333333;'">
							{{ tab.name }}{{tab.count != 0 ? '('+tab.count+')' : ''}}
						</view>
						<image v-if="tab.id==tabIndex" src="https://ncp.xianmaxiong.com/file/uploadPath/2025/06/04/3101d5962e41e7e5d9c06beb3cf46695.png"
							style="width: 32upx;height: 12upx;top: -30rpx;"></image>
					</view>
				</view>
			</view>
		</scroll-view> -->





		<view class="flex justify-between padding-lr margin-top">

			<scroll-view :scroll-x="true" style="width: 700rpx;">
				<view style="width: 700rpx;white-space: nowrap;">
					<view class="type_view" v-for="(item,index) in typeList" @tap="checkType(item.id)" :class="current == item.id ? 'typeSel_view' : ''">
						<view>{{item.title}}</view>
					</view>
					<!-- <view class="type_view" @tap="checkType(3)" :class="current == 3 ? 'typeSel_view' : ''">会员动态
					</view>
					<view class="type_view" @tap="checkType(4)" :class="current == 4 ? 'typeSel_view' : ''">协会动态
					</view>
					<view class="type_view" @tap="checkType(4)" :class="current == 4 ? 'typeSel_view' : ''">协会动态
					</view>
					<view class="type_view" @tap="checkType(4)" :class="current == 4 ? 'typeSel_view' : ''">协会动态
					</view>
					<view class="type_view" @tap="checkType(4)" :class="current == 4 ? 'typeSel_view' : ''">协会动态
					</view> -->
				</view>
			</scroll-view>
		</view>

		<view class="list_item" v-for="(item,index) in list" @tap="goDetail(item.id)">
			<image :src="item.image ? item.image : '/static/logo.png'" mode="aspectFill"></image>
			<view class="margin-left-sm">
				<view class="item_name">{{item.title}}</view>
				<view class="item_text">{{item.createAt}}</view>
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
				typeList: [],
				page: 1,
				keyWord: '',
				current: 0,
				swiperList: [],
				list: [],
			}
		},
		onLoad() {
			this.getTypeList();
			this.getBannerList();
		},
		methods: {
			getTypeList() {
				this.$Request.getT('/app/message/selectMessageByType?page=1&limit=20&state=3').then(res => {
					if (res.code == 0) {
						this.typeList = res.data.list;
						if (res.data.list && res.data.list.length > 0) {
							this.current = res.data.list[0].id
							this.page = 1
							this.getList();
						}

					}
				});
			},
			getBannerList() {
				this.$Request.getT('/app/banner/selectBannerList?classify=10').then(res => {
					if (res.code == 0) {
						this.swiperList = res.data;
					}
				})
			},
			getList() {
				this.$Request.getT('/app/message/selectMessageByType?page=' + this.page +
					'&limit=10&title=' + this.keyWord + '&state=4&platform=' + this.current).then(res => {
					if (res.code == 0) {
						if (this.page == 1) {
							this.list = [];
						}
						res.data.list.forEach(d => {
							this.list.push(d);
						});
					}

					uni.stopPullDownRefresh();
				});
			},
			setSearch() {
				this.page = 1;
				this.getList();
			},
			checkType(index) {
				this.current = index;
				this.page = 1;
				this.getList();
			},
			goDetail(id) {
				let token = this.$queue.getData('token');
				if (token) {
					uni.navigateTo({
						url: '/pages/msg/detail?id=' + id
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
		display: inline-block;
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
		margin-right: 20rpx;
	}

	.typeSel_view {
		display: inline-block;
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
		margin-right: 20rpx;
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
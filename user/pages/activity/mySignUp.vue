<template>
	<view>
		<view class="list_item" v-for="(item,index) in list" @tap="goDetail(item)">
			<image :src="item.titleImg ? item.titleImg : '/static/logo.png'" mode="aspectFill"></image>
			<view class="margin-left-sm">
				<view class="item_name">{{item.name}}</view>
				<view class="item_text">活动时间：{{item.startTime}}</view>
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
				list: []
			}
		},
		onLoad() {
			this.getList();
		},
		methods: {
			goDetail(item) {
				let token = this.$queue.getData('token');
				if (token) {
					uni.navigateTo({
						url: '/pages/activity/detail?id=' + item.informationId
					});
				} else {
					uni.navigateTo({
						url: '/pages/public/login'
					});
				}
			},
			getList() {
				this.$queue.showLoading('加载中...')
				let userId = this.$queue.getData('userId');
				this.$Request.getT('/app/sign/selectSignList?page=' + this.page +
					'&limit=10&status=1&userId=' + userId).then(res => {
					if (res.code == 0) {
						if (this.page == 1) {
							this.list = [];
						}
						res.data.list.forEach(d => {
							this.list.push(d);
						});
					}
					uni.hideLoading()
					uni.stopPullDownRefresh();
				});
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
</style>
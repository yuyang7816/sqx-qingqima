<template>
	<view class="content">
		<view class="top_view">
			<view class="flex align-center padding-lr-xl">
				<image :src="avatar" class="login_icon" @tap="goNav('/pages/my/userinfo')"></image>
				<view class="flex justify-between align-center" style="width: 550rpx;">
					<view class="margin-left-sm">
						<view class="login_name" @tap="goNav('/pages/my/userinfo')">{{userName}}</view>
						<view class="login_type" v-if="companyName">{{companyName}}</view>
					</view>
					<view style="position: relative;" @tap="goNav('/pages/msg/message')">
						<image src="/static/message.png" style="width: 50rpx;height: 50rpx;"></image>
						<view class="weidu" v-if="wdNum && wdNum > 0">{{wdNum}}</view>
					</view>
				</view>
			</view>

			<view class="vip_view" @tap="goRZ">
				<image src="/static/vip.png"></image>
				<view class="vip_text">会员信息管理</view>
			</view>
		</view>

		<view class="item_view">
			<view class="flex align-center justify-between" @tap="goNav('/pages/activity/mySignUp')">
				<view class="flex align-center">
					<image src="/static/baoming.png"></image>
					<view class="item_name">我的报名</view>
				</view>
				<u-icon name="arrow-right" color="#999999" size="16"></u-icon>
			</view>
			<view class="flex align-center justify-between margin-top-xl" @tap="goNav('/pages/my/invitationUser')">
				<view class="flex align-center">
					<image src="/static/fenxiang.png"></image>
					<view class="item_name">邀请好友</view>
				</view>
				<u-icon name="arrow-right" color="#999999" size="16"></u-icon>
			</view>
			<view class="flex align-center justify-between margin-top-xl" @tap="goChat">
				<view class="flex align-center">
					<image src="/static/kefu.png"></image>
					<view class="item_name">联系客服</view>
				</view>
				<u-icon name="arrow-right" color="#999999" size="16"></u-icon>
			</view>
			<view class="flex align-center justify-between margin-top-xl" @tap="goNav('/pages/feedback/index')">
				<view class="flex align-center">
					<image src="/static/yijian.png"></image>
					<view class="item_name">意见反馈</view>
				</view>
				<u-icon name="arrow-right" color="#999999" size="16"></u-icon>
			</view>
			<view class="flex align-center justify-between margin-top-xl" @tap="goNav('/pages/my/set')">
				<view class="flex align-center">
					<image src="/static/shezhi.png"></image>
					<view class="item_name">设置中心</view>
				</view>
				<u-icon name="arrow-right" color="#999999" size="16"></u-icon>
			</view>
		</view>

	</view>
</template>


<script>
	export default {
		data() {
			return {
				wdNum: 0,
				avatar: '/static/logo.png',
				userName: '游客',
				companyName: '',
				timer: null,
				companyInfo: {
					companyId: ''
				}
			}
		},
		onShareAppMessage(res) {
			return {
				path: '/pages/index/index?invitation=' + this.invitationCode, //这是为了传参   onload(data){let id=data.id;} 
				title: this.tuiguang

			}
		},
		/*
		 * uniapp微信小程序分享页面到微信朋友圈
		 */
		onShareTimeline(res) {
			return {
				path: '/pages/index/index?invitation=' + this.invitationCode, //这是为了传参   onload(data){let id=data.id;} 
				title: this.tuiguang

			}
		},
		onShow() {
			let token = this.$queue.getData('token')
			if (token) {
				this.getUserInfo();
				if (!this.timer) {
					this.timer = setInterval(() => {
						this.wdNum = uni.getStorageSync('adminmessageCount') ? uni.getStorageSync(
							'adminmessageCount') : 0
					}, 3000);
				}

			} else {
				this.avatar = '/static/logo.png'
				this.userName = '游客'
				this.companyName = '';
				this.wdNum = 0;
			}
		},
		methods: {
			goChat() {
				let kefu = this.$queue.getData('kefu'); // 用户端联系方式 1 手机号 2企业微信 
				let kefuPhone = this.$queue.getData('kefuPhone');
				let token = this.$queue.getData('token')
				if (token) {
					if (kefu == 1) {
						uni.makePhoneCall({
							phoneNumber: kefuPhone //仅为示例
						});
					} else if (kefu == 2) {
						// #ifdef MP-WEIXIN
						let that = this
						try {
							wx.openCustomerServiceChat({
								extInfo: {
									url: that.$queue.getData('kefuUrl')
								},
								corpId: that.$queue.getData('kefuAppId'),
								success(res) {},
								fail(res) {
									console.error(res)
								}
							})
						} catch (error) {
							console.error("catchcatch" + error)
							uni.showToast({
								title: '请更新至微信最新版本'
							});
						}
						// #endif
						// #ifndef MP-WEIXIN
						let url = this.$queue.getData('kefuUrl');
						if (url.indexOf('/pages/') !== -1 || url.indexOf('/my/') !== -1) {
							uni.navigateTo({
								url
							});
						} else {
							//#ifndef H5
							uni.navigateTo({
								url: '/pages/index/webView?url=' + url
							});
							//#endif
							//#ifdef H5
							window.location.href = url;
							//#endif
						}
						// #endif
					} else if (kefu == 3) {
						uni.navigateTo({
							url: '/pages/my/customer'
						});
					}
				} else {
					uni.showModal({
						title: '提示',
						content: '您还未登录,请先登录',
						success: function(res) {
							if (res.confirm) {
								console.log('用户点击确定');
								uni.navigateTo({
									url: '/pages/public/login'
								})
							} else if (res.cancel) {
								console.log('用户点击取消');
							}
						}
					})
				}
			},
			getUserInfo() {
				let userId = this.$queue.getData('userId');
				if (!userId) {
					uni.navigateTo({
						url: '/pages/public/login'
					});
					return;
				}
				this.$Request.getT('/app/user/selectUserByUserId?userId=' + userId).then(res => {
					if (res.code == 0) {
						this.avatar = res.data.avatar ? res.data.avatar : '/static/logo.png';
						this.userName = res.data.userName ? res.data.userName : '游客';
						this.$queue.setData('avatar', res.data.avatar);
					}
				});

				this.$Request.getT('/app/company/selectCompanyByUserId?userId=' + userId).then(res => {
					if (res.code == 0 && res.data) {
						this.companyInfo = res.data;

						if (res.data.status && res.data.status == 2) {
							this.companyName = res.data.companyName;
						}
					}
				});
			},
			goNav(url) {
				let token = this.$queue.getData('token')
				if (token) {
					uni.navigateTo({
						url
					});
				} else {
					uni.navigateTo({
						url: '/pages/public/login'
					});
				}
			},
			goRZ() {
				let token = this.$queue.getData('token')
				if (token) {

					if (this.companyInfo && this.companyInfo.companyId) {
						uni.navigateTo({
							url: '/pages/renzheng/index'
						})
					} else {
						uni.navigateTo({
							url: '/pages/renzheng/rzType'
						})
					}

				} else {
					uni.navigateTo({
						url: '/pages/public/login'
					});
				}
			},
			goSet() {
				uni.navigateTo({
					url: '/pages/my/set'
				});
			},
			goFeedBack() {
				uni.navigateTo({
					url: '/pages/feedback/index'
				});
			},
			goBM() {
				uni.navigateTo({
					url: '/pages/activity/mySignUp'
				});
			}
		}
	}
</script>


<style lang="scss">
	page {
		background-color: #F7F7F7;
	}

	.weidu {
		background: red;
		display: inline-block;
		color: #FFFFFF;
		// padding: 4rpx 15rpx;
		padding: 0rpx 8rpx;
		border-radius: 48%;
		font-size: 24rpx;
		position: absolute;
		top: -10rpx;
		right: 0rpx;
	}

	.item_view {
		width: 686rpx;
		background: #FFFFFF;
		border-radius: 24rpx;
		margin: 0 auto;
		margin-top: 50rpx;
		padding: 40rpx 30rpx;

		.item_name {
			font-family: PingFang SC;
			font-weight: 500;
			font-size: 28rpx;
			color: #2E2E2E;
			margin-left: 20rpx;
		}

		image {
			width: 45rpx;
			height: 45rpx;
		}
	}

	.top_view {
		width: 750rpx;
		height: 468rpx;
		background: linear-gradient(123deg, #FFDFE1 0%, #FFFBF8 48%, #FFECEA 95%);
		padding-top: 170rpx;

		.vip_view {
			width: 686rpx;
			height: 145rpx;
			margin: 0 auto;
			margin-top: 80rpx;
			position: relative;
			line-height: 145rpx;

			.vip_text {
				position: absolute;
				font-family: Source Han Sans CN;
				font-weight: 500;
				font-size: 32rpx;
				color: #1A1A1A;
				top: 0rpx;
				left: 35rpx;
			}

			image {
				width: 686rpx;
				height: 145rpx;
			}
		}

		.login_type {
			font-family: PingFang SC;
			font-weight: 500;
			font-size: 24rpx;
			color: #FF8D50;
			margin-top: 14rpx;
		}

		.login_name {
			font-family: PingFang SC;
			font-weight: bold;
			font-size: 32rpx;
			color: #000000;
		}

		.login_icon {
			width: 100rpx;
			height: 100rpx;
			border-radius: 50rpx;
		}
	}
</style>
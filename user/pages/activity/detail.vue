<template>
	<view class="padding" v-if="detailInfo.name">
		<view class="ym_title">{{detailInfo.name}}</view>
		<view class="flex margin-top align-center">
			<image src="/static/time.png" class="time_icon"></image>
			<view class="time_text">活动时间：{{detailInfo.startTime}}-{{detailInfo.endTime}}</view>
		</view>


		<view class="bm_view flex justify-between align-center" v-if="bmNum && bmNum > 0">
			<view class="text-cut flex align-center" style="max-width: 300rpx;">
				<view v-for="(ite,ind) in imageList" :key="ind" style="width: 50rpx;height: 50rpx;border-radius: 50rpx;"
					:style="ind!=0?'margin-left: -20rpx;':''">
					<image :src="ite.avatar ? ite.avatar : '/static/logo.png'"
						style="width: 50rpx;height: 50rpx;border-radius: 50rpx;margin-left: 0rpx;">
					</image>
				</view>
			</view>
			<view style="color: #999999;">
				{{bmNum}}人已报名
			</view>
		</view>

		<swiper class="screen-swiper" :circular="true" :autoplay="true" interval="2500" duration="800">
			<swiper-item v-for="(item,index) in swiperList" :key="index">
				<image :src="item" class="bannerImg" mode="aspectFill"></image>
			</swiper-item>
		</swiper>

		<u-parse class="margin-top" :content="detailInfo.details"></u-parse>

		<u-popup :show="bmShow" @close="bmShow = false" mode="bottom" round="24" bgColor="transparent">
			<view class="bm_ppview">
				<view class="flex justify-center bm_ppTitle">报名信息</view>
				<view class="search_view">
					<u-input v-model="userName" placeholder="请输入姓名" border="none" style="height: 90rpx;" />
				</view>
				<view class="search_view">
					<u-input v-model="userPhone" placeholder="请输入联系电话" type="number" border="none"
						style="height: 90rpx;" />
				</view>

				<view class="saves_btn" @tap="saveBM">确定</view>
			</view>
		</u-popup>

		<view class="save_btn" @tap="bmShow = true" v-if="detailInfo.signUpStatus == 1 && detailInfo.activeState == 1">报名活动</view>


	</view>
</template>

<script>
	export default {
		data() {
			return {
				userName: '',
				userPhone: '',
				bmNum: 0,
				detailInfo: {
					name: ''
				},
				id: '',
				bmShow: false,
				swiperList: [{
					imageUrl: '/static/logo.png'
				}],
				imageList: []
			}
		},
		onLoad(d) {
			if (d.id) {
				this.id = d.id
				this.getDetail();
				this.getBMList();
			}
		},
		methods: {
			saveBM() {
				if (this.userName === '') {
					this.$queue.showToast('请输入报名人姓名！');
					return;
				}
				if (this.userPhone === '') {
					this.$queue.showToast('请输入报名人手机号！');
					return;
				}

				if (this.userPhone.length != 11) {
					this.$queue.showToast('请输入报名人正规手机号！');
					return;
				}
				this.$queue.showLoading('提交中...')
				let userId = this.$queue.getData('userId');
				let data = {
					informationId: this.id,
					userName: this.userName,
					userId: userId,
					phone: this.userPhone
				}
			
				this.$Request.postJson('/app/sign/insertSign', data).then(res => {
					uni.hideLoading()
					if (res.code == 0) {
						this.bmShow = false;
						this.$queue.showToast('报名成功！')
						setTimeout(d => {
							this.page = 1;
							this.getDetail();
							this.getBMList();
						}, 1500)
					} else {
						this.$queue.showToast(res.msg);
					}
				});
			},
			getBMList() {
				this.$Request.getT('/app/sign/selectSignList?page=1&limit=4&informationId=' + this.id).then(res => {
					if (res.code == 0) {
						this.imageList = res.data.list;
						this.bmNum = res.data.totalCount ? res.data.totalCount : 0;
					}
				});
			},
			getDetail() {
				let userId = this.$queue.getData('userId');
				this.$Request.getT('/app/information/selectInformationDetailsById?id=' + this.id + '&userId=' + userId)
					.then(res => {
						if (res.code == 0) {
							this.swiperList = res.data.img ? res.data.img.split(',') : [];
							this.detailInfo = res.data;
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
		margin-left: 10rpx;
	}

	.time_icon {
		width: 30rpx;
		height: 30rpx;
	}

	.ym_title {
		font-weight: 500;
		font-size: 36rpx;
		color: #333333;
	}
</style>